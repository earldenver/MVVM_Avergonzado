package com.example.mvvmakoa;

public class Product {
    private String name;
    private String minePrice;
    private String grabPrice;
    private String stealPrice;
    private int imageResource;

    public Product(String name, String minePrice, String grabPrice, String stealPrice, int imageResource) {
        this.name = name;
        this.minePrice = minePrice;
        this.grabPrice = grabPrice;
        this.stealPrice = stealPrice;
        this.imageResource = imageResource;
    }

    public String getName() { return name; }
    public String getMinePrice() { return minePrice; }
    public String getGrabPrice() { return grabPrice; }
    public String getStealPrice() { return stealPrice; }
    public int getImageResource() { return imageResource; }
}
