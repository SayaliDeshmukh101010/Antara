package com.project.model;

import java.util.ArrayList;
import java.util.List;

public class WishlistManager {
    private static List<WishlistItem> wishlistItems = new ArrayList<>();
    
    public static class WishlistItem {
        private String name;
        private String imageUrl;
        
        public WishlistItem(String name, String imageUrl) {
            this.name = name;
            this.imageUrl = imageUrl;
        }
        
        // Getters
        public String getName() { return name; }
        public String getImageUrl() { return imageUrl; }
    }
    
    public static void addToWishlist(String name, String imageUrl) {
        wishlistItems.add(new WishlistItem(name, imageUrl));
    }
    
    public static List<WishlistItem> getWishlistItems() {
        return new ArrayList<>(wishlistItems); // Return copy
    }
    
    public static void removeFromWishlist(String name) {
        wishlistItems.removeIf(item -> item.getName().equals(name));
    }
}