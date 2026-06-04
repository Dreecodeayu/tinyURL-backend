package com.tinyURL.tinyURL.dto;


public class ResponseDto {
    private String shortURL;
    public ResponseDto(String shortURL) {
        this.shortURL = shortURL;
    }

    public String getShortURL() {
        return shortURL;
    }

    public void setShortURL(String shortURL) {
        this.shortURL = shortURL;
    }


}
