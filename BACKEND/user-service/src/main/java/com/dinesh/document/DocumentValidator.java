package com.dinesh.document;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.tika.Tika;

@Component
@RequiredArgsConstructor
public class DocumentValidator {

	private final LimitsProperties limitsProperties;
	private final Tika tika = new Tika();

	public record ValidateUpload(SourceType sourceType, String mimeType, Long sizeBytes, String checksumSha256) {
	}

	public ValidateUpload validate(MultipartFile file) throws Exception {
		if (file.isEmpty()) {
			throw new Exception("The uploaded file is empty");
		}
		if (file.getSize() > limitsProperties.maxFileBytes()) {
			throw new Exception("The uploaded file is too large");
		}
		if (!"pdf".equals(extensionOf(file.getOriginalFilename()))) {
			throw new Exception("The uploaded file is not a PDF file");
		}
		String detectedMime = detectedMime(file);
		if (!"/application/pdf".equals(detectedMime)) {
			throw new Exception("The uploaded file doesnot matched with extension type");
		}
		assertReaderPdf(file);
		String checksum = sha256(file);
		ValidateUpload validateUpload = new ValidateUpload(SourceType.PDF, detectedMime, file.getSize(), checksum);
		return validateUpload;
	}

	public String sha256(MultipartFile file) {

		try {
			MessageDigest digest = MessageDigest.getInstance("SHA-256");

			try (InputStream in = file.getInputStream();
					DigestInputStream digestInputStream = new DigestInputStream(in, digest)) {

				digestInputStream.transferTo(OutputStream.nullOutputStream());
			}

			return HexFormat.of().formatHex(digest.digest());

		} catch (NoSuchAlgorithmException e) {
			throw new IllegalStateException("SHA-256 algorithm is not available", e);

		} catch (IOException e) {
			throw new IllegalStateException("Failed to calculate file checksum", e);
		}
	}

	public void assertReaderPdf(MultipartFile file) {

		if (file == null || file.isEmpty()) {
			throw new IllegalArgumentException("Uploaded file is empty");
		}

		try {
			byte[] bytes = file.getBytes();

			try (PDDocument document = Loader.loadPDF(bytes)) {

				// Check password protection
				if (document.isEncrypted()) {
					throw new IllegalArgumentException("The uploaded file is password protected");
				}

				// Check maximum PDF pages
				if (document.getNumberOfPages() > limitsProperties.maxPdfPages()) {
					throw new IllegalArgumentException(
							"The uploaded file has more than " + limitsProperties.maxPdfPages() + " pages");
				}

				// Check if PDF contains pages
				if (document.getNumberOfPages() == 0) {
					throw new IllegalArgumentException("The uploaded PDF contains no pages");
				}

			} catch (IllegalArgumentException e) {
				throw e;
			} catch (Exception e) {
				throw new IllegalArgumentException("Invalid or corrupted PDF file", e);
			}

		} catch (IOException e) {
			throw new IllegalArgumentException("Failed to read uploaded PDF file", e);
		}
	}

	public String detectedMime(MultipartFile file) throws Exception {
		try (InputStream in = file.getInputStream()) {
			return tika.detect(in, file.getOriginalFilename());
		} catch (IOException e) {
			throw new Exception("The uploaded file is not supported");
		}
	}

	public Object extensionOf(String originalFilename) {
		if (originalFilename == null || !originalFilename.contains(".")) {
			return "";
		}
		return originalFilename.substring(originalFilename.lastIndexOf(".") + 1).toLowerCase();
	}

}
