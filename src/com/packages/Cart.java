package com.packages;



import java.util.*;

public class Cart {
    private List<CartItem> items = new ArrayList<>();

    public void addItem(CartItem item) {
        items.add(item);
    }

    public void showCart() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        System.out.println("---- CART ----");
        for (CartItem item : items) {
            System.out.println(
                item.getProductName() + " | Qty: " +
                item.getQuantity() + " | Total: " +
                item.getTotal()
            );
        }
        System.out.println("Grand Total: " + getGrandTotal());
    }

    public double getGrandTotal() {
        return items.stream()
                .mapToDouble(CartItem::getTotal)
                .sum();
    }

    public List<CartItem> getItems() {
        return items;
    }

    public void clearCart() {
        items.clear();
    }
}