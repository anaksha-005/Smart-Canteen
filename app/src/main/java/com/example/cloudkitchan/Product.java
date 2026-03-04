package com.example.cloudkitchan;


public class Product {

    int id;
    String name,  txtcate;
    double price;

    byte[] image;

    public Product(int id, String name, double price, byte[] image, String categ) {
        this.id = id;
        this.name = name;

        this.price = price;

        this.image = image;
        this.txtcate = categ;
    }
}

