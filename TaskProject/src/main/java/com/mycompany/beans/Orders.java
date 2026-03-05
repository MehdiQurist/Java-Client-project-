package com.mycompany.beans;

import java.time.LocalDate;
import java.util.LinkedList;

public class Orders {

    public static LinkedList<OrderDetail> orderDetails;

    public int orderNo;
    protected LocalDate orderDate;
    protected String status;
    private String comments;
    public Customer customerNo;

    public int printId() {
        return orderNo;
    }

    Customer customer = new Customer();

}
