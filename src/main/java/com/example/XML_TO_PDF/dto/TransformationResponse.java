package com.example.XML_TO_PDF.dto;

/**
 * DTO for transformation response
 */
public class TransformationResponse {
    
    private String result;
    private String message;
    private boolean success;
    
    public TransformationResponse() {
    }
    
    public TransformationResponse(String result, String message, boolean success) {
        this.result = result;
        this.message = message;
        this.success = success;
    }
    
    public String getResult() {
        return result;
    }
    
    public void setResult(String result) {
        this.result = result;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public boolean isSuccess() {
        return success;
    }
    
    public void setSuccess(boolean success) {
        this.success = success;
    }
    
    public static TransformationResponse success(String result) {
        return new TransformationResponse(result, "Transformation successful", true);
    }
    
    public static TransformationResponse error(String message) {
        return new TransformationResponse(null, message, false);
    }
}
