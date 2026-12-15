package com.example.demoapp.dto;

public class Document {
    private String id;
    private String name;
    private String type;
    private int sizeInKB;
    private String uploadedBy;
    private String status;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getSizeInKB() {
        return sizeInKB;
    }

    public void setSizeInKB(int sizeInKB) {
        this.sizeInKB = sizeInKB;
    }

    public String getUploadedBy() {
        return uploadedBy;
    }

    public void setUploadedBy(String uploadedBy) {
        this.uploadedBy = uploadedBy;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Document(String id, String name, String type, int sizeInKB, String uploadedBy, String status) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.sizeInKB = sizeInKB;
        this.uploadedBy = uploadedBy;
        this.status = status;
    }
}
