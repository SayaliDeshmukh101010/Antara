package com.project.model;

import java.util.List;

public class Gemstone {
    private String stoneId;         // New field for unique stone identifier
    private String title;
    private List<String> imagePaths;
    private String formattedPrice;  // Formatted price like "₹9500"
    private String numericPrice;    // Numeric price like "9500"
    private String description;
    
    // Updated constructor with stoneId
    public Gemstone(String stoneId, String title, List<String> imagePaths, 
                   String formattedPrice, String description, String numericPrice) {
        this.stoneId = stoneId;
        this.title = title;
        this.imagePaths = imagePaths;
        this.formattedPrice = formattedPrice;
        this.description = description;
        this.numericPrice = numericPrice;
    }
    
    // Getters (all existing getters plus new one for stoneId)
    public String getStoneId() { return stoneId; }
    public String getTitle() { return title; }
    public List<String> getImagePaths() { return imagePaths; }
    public String getMainImagePath() { return imagePaths.get(0); }
    public String getPrice() { return formattedPrice; }
    public String getNumericPrice() { return numericPrice; }
    public String getDescription() { return description; }
    public String getName() { return this.title; }
    public List<String> getImages() { return this.imagePaths; }

    // Optional: Add a builder pattern for backward compatibility
    public static class Builder {
        private String stoneId;
        private String title;
        private List<String> imagePaths;
        private String formattedPrice;
        private String description;
        private String numericPrice;

        public Builder stoneId(String stoneId) {
            this.stoneId = stoneId;
            return this;
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        // ... other builder methods ...

        public Gemstone build() {
            return new Gemstone(stoneId, title, imagePaths, formattedPrice, description, numericPrice);
        }
    }

    public void setTitle(String title2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setTitle'");
    }

    public void setImagePaths(List<String> singletonList) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setImagePaths'");
    }

    public void setPrice(String price) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setPrice'");
    }

    public void setStoneId(String stoneId2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setStoneId'");
    }
}