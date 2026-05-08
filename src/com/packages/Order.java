package com.packages;



import java.util.List;

public class Order {
    private int id;
    private int customerId;
    private List<CartItem> items;
    private double total;
    private String paymentMode;

    public Order(int id, int customerId, List<CartItem> items, double total, String paymentMode) {
        this.id = id;
        this.customerId = customerId;
        this.items = items;
        this.total = total;
        this.paymentMode = paymentMode;
    }

    public int getCustomerId()
    { return customerId;
    }
    public List<CartItem> getItems()
    { return items;
    }
    public double getTotal()
    { return total;
    }
    public String getPaymentMode()
    { return paymentMode; 
    }
}
