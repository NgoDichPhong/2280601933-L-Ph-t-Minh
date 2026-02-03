package com.hutech.demo.model;

public class Product {

    private int id;             // mã sản phẩm
    private String name;        // tên sản phẩm
    private double price;       // giá sản phẩm
    private int quantity;       // số lượng tồn kho
    private String category;    // danh mục
    private boolean isAvailable;// trạng thái bán

    // Constructor
    public Product(int id, String name, double price, int quantity, String category, boolean isAvailable) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
        this.isAvailable = isAvailable;
    }

    // Getter
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCategory() {
        return category;
    }

    public boolean isAvailable() {
        return isAvailable;
    }
}
