package com.example.cloudkitchan;
public class CartModel {
    public int id, qty;
    public String name;
    public double price;
    public byte[] image;

    public CartModel(int id, String name, double price, int qty, byte[] image) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.qty = qty;
        this.image = image;
    }
}
