package com.example.business;

import java.io.Serializable;

public class Product implements Serializable {
    private String code;
    private String description;

    public Product() {}

    public Product(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}
