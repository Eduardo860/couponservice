package com.microservices.couponservice.model;

public class Coupon {
    private Long id;
    private String code;
    private Double discount;
    private String description;

    public Coupon() {
    }

    public Coupon(Long id, String code, Double discount, String description) {
        this.id = id;
        this.code = code;
        this.discount = discount;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Double getDiscount() {
        return discount;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
