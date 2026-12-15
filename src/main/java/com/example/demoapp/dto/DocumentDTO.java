package com.example.demoapp.dto;

public class DocumentDTO {
    private String name;
    private String type;
    private int sizeInKB;
    private String uploadedBy;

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

    public DocumentDTO( String name, String type, int sizeInKB, String uploadedBy) {

        this.name = name;
        this.sizeInKB = sizeInKB;
        this.type = type;
        this.uploadedBy = uploadedBy;
    }

    public DocumentDTO() {
    }
}
