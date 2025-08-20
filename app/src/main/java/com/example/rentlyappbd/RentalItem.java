package com.example.rentlyappbd;

public class RentalItem {
    private final String title;
    private final String location;
    private final String price;
    private final int imageResource;
    private final String badge; // e.g., "Popular", "New", or null

    public RentalItem(String title, String location, String price, int imageResource, String badge) {
        this.title = title;
        this.location = location;
        this.price = price;
        this.imageResource = imageResource;
        this.badge = badge;
    }

    // --- Getters ---
    public String getTitle() {
        return title;
    }

    public String getLocation() {
        return location;
    }

    public String getPrice() {
        return price;
    }

    public int getImageResource() {
        return imageResource;
    }

    public String getBadge() {
        return badge;
    }
}