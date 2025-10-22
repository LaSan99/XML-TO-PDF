package com.example.XML_TO_PDF.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO for transformation request
 */
public class TransformationRequest {
    
    @NotBlank(message = "XML content is required")
    private String xmlContent;
    
    @NotBlank(message = "XSLT content is required")
    private String xsltContent;
    
    public TransformationRequest() {
    }
    
    public TransformationRequest(String xmlContent, String xsltContent) {
        this.xmlContent = xmlContent;
        this.xsltContent = xsltContent;
    }
    
    public String getXmlContent() {
        return xmlContent;
    }
    
    public void setXmlContent(String xmlContent) {
        this.xmlContent = xmlContent;
    }
    
    public String getXsltContent() {
        return xsltContent;
    }
    
    public void setXsltContent(String xsltContent) {
        this.xsltContent = xsltContent;
    }
}
