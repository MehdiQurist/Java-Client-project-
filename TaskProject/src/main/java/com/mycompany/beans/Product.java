package com.mycompany.beans;

import java.util.LinkedList;

public class Product {

    public int code;
    public String name;
    public double description;
    public double buyPrice;
    public double qtyInStock;
    public double totalPriceByStock;
    public LinkedList<OrderDetail> orders;
}
