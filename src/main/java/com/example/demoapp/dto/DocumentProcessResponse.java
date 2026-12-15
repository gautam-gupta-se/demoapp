package com.example.demoapp.dto;

public class DocumentProcessResponse {
    private String documentId;
    private String status;
    private String message;
    public DocumentProcessResponse(String documentId, String status) {
        this.documentId = documentId;
        this.status = status;
    }

    public DocumentProcessResponse(String documentId, String status, String message) {
        this.documentId = documentId;
        this.status = status;
        this.message = message;
    }

    public String getDocumentId() {
        return documentId;
    }

    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public DocumentProcessResponse() {
    }
}