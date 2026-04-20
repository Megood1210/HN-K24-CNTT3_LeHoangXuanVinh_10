package com.laptop.laptopmanagement.model;

public class Laptop {
    private Long id;
    private String modelName;
    private String brand;
    private double price;
    private Integer quantity;
    private String image;

    public Laptop(){
    }

    public Laptop(Long id, String modelName, String brand, double price, int quantity, String image) {
        this.modelName = modelName;
        this.brand = brand;
        this.quantity = quantity;
        this.image = image;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getBand() {
        return brand;
    }

    public void setBrand(String band) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}