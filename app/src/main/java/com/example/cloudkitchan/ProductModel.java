package com.example.cloudkitchan;


public class ProductModel {
    public int id;
    public String name;
    public double price;
    public byte[] image;
    public String cate;
    public ProductModel(int id, String name, double price,
                         byte[] image, String cate) {
        this.id = id;
        this.name = name;

        this.price = price;


        this.image = image;
        this.cate= cate;
    }
}
