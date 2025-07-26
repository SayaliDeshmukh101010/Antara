package com.project.model;

import java.util.List;

public class Gemstone {
    private String title;
    private List<String> imagePaths;  // Changed from single path to list
    private String price;
    private String description;
    
    // Constructor
    public Gemstone(String title, List<String> imagePaths, String price, String description) {
        this.title = title;
        this.imagePaths = imagePaths;
        this.price = price;
        this.description = description;
    }
    
    // Getters
    public String getTitle() { return title; }
    public List<String> getImagePaths() { return imagePaths; }
    public String getMainImagePath() { return imagePaths.get(0); } // First image as main
    public String getPrice() { return price; }
    public String getDescription() { return description; }

    public String getName() {
    return this.title;
}

public List<String> getImages() {
    return this.imagePaths;
}
}