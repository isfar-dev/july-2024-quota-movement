package com.isfar.shaheedapp;

public class DataClass {

    private String dataTitle;
    private String dataImage;
    private String dataDesc;

    public String getDataTitle() {
        return dataTitle;
    }


    public String getDataDesc() {
        return dataDesc;
    }

    public String getDataImage() {
        return dataImage;
    }

    public DataClass(String dataTitle, String dataImage, String dataDesc) {
        this.dataTitle = dataTitle;
        this.dataImage = dataImage;
        this.dataDesc = dataDesc;
    }
}