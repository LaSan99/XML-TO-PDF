package com.example.XML_TO_PDF.controller;

import com.example.XML_TO_PDF.dto.TransformationRequest;
import com.example.XML_TO_PDF.dto.TransformationResponse;
import com.example.XML_TO_PDF.service.XsltTransformationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;

/**
 * REST Controller for XSLT transformation
 */
@RestController
@RequestMapping("/api/transform")
@CrossOrigin(origins = "*")
public class XsltTransformationController {

    @Autowired
    private XsltTransformationService xsltTransformationService;

    /**
     * Transform XML using XSLT (JSON request body)
     * 
     * POST /api/transform
     * Body: { "xmlContent": "...", "xsltContent": "..." }
     */
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<TransformationResponse> transformJson(
            @Valid @RequestBody TransformationRequest request) {
        try {
            String result = xsltTransformationService.transform(
                    request.getXmlContent(), 
                    request.getXsltContent()
            );
            return ResponseEntity.ok(TransformationResponse.success(result));
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(TransformationResponse.error(e.getMessage()));
        }
    }

    /**
     * Transform XML using XSLT (file upload)
     * 
     * POST /api/transform/files
     * Form-data: xmlFile, xsltFile
     */
    @PostMapping(value = "/files", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<TransformationResponse> transformFiles(
            @RequestParam("xmlFile") MultipartFile xmlFile,
            @RequestParam("xsltFile") MultipartFile xsltFile) {
        try {
            // Validate files
            if (xmlFile.isEmpty() || xsltFile.isEmpty()) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body(TransformationResponse.error("Both XML and XSLT files are required"));
            }

            // Read file contents
            String xmlContent = new String(xmlFile.getBytes(), StandardCharsets.UTF_8);
            String xsltContent = new String(xsltFile.getBytes(), StandardCharsets.UTF_8);

            // Perform transformation
            String result = xsltTransformationService.transform(xmlContent, xsltContent);
            
            return ResponseEntity.ok(TransformationResponse.success(result));
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(TransformationResponse.error(e.getMessage()));
        }
    }

    /**
     * Validate XML and XSLT
     * 
     * POST /api/transform/validate
     */
    @PostMapping(value = "/validate", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<TransformationResponse> validate(
            @Valid @RequestBody TransformationRequest request) {
        boolean isValid = xsltTransformationService.validate(
                request.getXmlContent(), 
                request.getXsltContent()
        );
        
        if (isValid) {
            return ResponseEntity.ok(
                    new TransformationResponse(null, "XML and XSLT are valid", true)
            );
        } else {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(new TransformationResponse(null, "Invalid XML or XSLT", false));
        }
    }

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("XSLT Transformation Service is running");
    }
}
