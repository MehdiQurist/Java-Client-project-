package com.mycompany.beans;

public class OrderDetail {

    private int orderLineNo;
    private int productCode;
    private int qtyOrdered;
    private double priceEach;
    Product product = new Product();

    public int printId() {
        return orderLineNo;
    }

}
