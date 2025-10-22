package com.example.XML_TO_PDF.controller;

import com.example.XML_TO_PDF.dto.TransformationRequest;
import com.example.XML_TO_PDF.service.PdfGenerationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * REST Controller for PDF generation
 */
@RestController
@RequestMapping("/api/pdf")
@CrossOrigin(origins = "*")
public class PdfGenerationController {

    @Autowired
    private PdfGenerationService pdfGenerationService;

    /**
     * Generate PDF from XML and XSLT (JSON request body)
     * 
     * POST /api/pdf/generate
     * Body: { "xmlContent": "...", "xsltContent": "..." }
     */
    @PostMapping(value = "/generate", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<byte[]> generatePdfJson(
            @Valid @RequestBody TransformationRequest request) {
        try {
            byte[] pdfBytes = pdfGenerationService.generatePdf(
                    request.getXmlContent(), 
                    request.getXsltContent()
            );

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", generateFileName());
            headers.setContentLength(pdfBytes.length);

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage().getBytes(StandardCharsets.UTF_8));
        }
    }

    /**
     * Generate PDF from XML and XSLT (file upload)
     * 
     * POST /api/pdf/generate/files
     * Form-data: xmlFile, xsltFile
     */
    @PostMapping(value = "/generate/files", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<byte[]> generatePdfFiles(
            @RequestParam("xmlFile") MultipartFile xmlFile,
            @RequestParam("xsltFile") MultipartFile xsltFile) {
        try {
            // Validate files
            if (xmlFile.isEmpty() || xsltFile.isEmpty()) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("Both XML and XSLT files are required".getBytes(StandardCharsets.UTF_8));
            }

            // Read file contents
            String xmlContent = new String(xmlFile.getBytes(), StandardCharsets.UTF_8);
            String xsltContent = new String(xsltFile.getBytes(), StandardCharsets.UTF_8);

            // Generate PDF
            byte[] pdfBytes = pdfGenerationService.generatePdf(xmlContent, xsltContent);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", generateFileName());
            headers.setContentLength(pdfBytes.length);

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage().getBytes(StandardCharsets.UTF_8));
        }
    }

    /**
     * Generate PDF from XSL-FO content
     * 
     * POST /api/pdf/generate/fo
     * Body: XSL-FO content as plain text
     */
    @PostMapping(value = "/generate/fo", consumes = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<byte[]> generatePdfFromFo(@RequestBody String xslFoContent) {
        try {
            byte[] pdfBytes = pdfGenerationService.generatePdfFromFo(xslFoContent);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", generateFileName());
            headers.setContentLength(pdfBytes.length);

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage().getBytes(StandardCharsets.UTF_8));
        }
    }

    /**
     * Preview PDF in browser (inline disposition)
     * 
     * POST /api/pdf/preview
     */
    @PostMapping(value = "/preview", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<byte[]> previewPdf(
            @Valid @RequestBody TransformationRequest request) {
        try {
            byte[] pdfBytes = pdfGenerationService.generatePdf(
                    request.getXmlContent(), 
                    request.getXsltContent()
            );

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("inline", generateFileName());
            headers.setContentLength(pdfBytes.length);

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage().getBytes(StandardCharsets.UTF_8));
        }
    }

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("PDF Generation Service is running");
    }

    /**
     * Generate a unique filename with timestamp
     */
    private String generateFileName() {
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        return "invoice_" + timestamp + ".pdf";
    }
}
