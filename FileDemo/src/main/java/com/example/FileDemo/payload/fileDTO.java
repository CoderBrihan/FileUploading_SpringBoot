package com.example.FileDemo.payload;


public class fileDTO {
    public fileDTO(String fileName,String message) {
        this.fileName = fileName;
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    private String fileName;

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    private String message;
}
