package com.mycompany.service.menu;

import com.mycompany.DAO.CustomerDBService;
import com.mycompany.beans.Customer;
import com.mycompany.service.menuinter.MenuUpdateCustomerServiceInter;
import java.util.List;
import java.util.Scanner;

public class MenuUpdateCustomerService implements MenuUpdateCustomerServiceInter {

    @Override
    public void process() {

        CustomerDBService customerService = new CustomerDBService();
        List<Customer> customers = customerService.getCustomers();
        for (Customer customer : customers) {
            System.out.println(customer.toString());
        }

        Scanner sc = new Scanner(System.in);
        System.out.println("Which customer do you want update? Select customer's number:");
        int index = sc.nextInt();

        System.out.println("Add new information");

        Scanner sc2 = new Scanner(System.in);
        System.out.println("Enter customer name:");
        String name = sc2.nextLine();

        Scanner sc3 = new Scanner(System.in);
        System.out.println("Enter customer surname:");
        String surname = sc3.nextLine();

        Scanner sc4 = new Scanner(System.in);
        System.out.println("Enter customer country:");
        String country = sc4.nextLine();

        Scanner sc5 = new Scanner(System.in);
        System.out.println("Enter customer city:");
        String city = sc5.nextLine();

        Customer customer = new Customer();
        customer.setCustomerNo(index);
        customer.setCustomerName(name + " " + surname);
        customer.setCountry(country);
        customer.setCity(city);

        customerService.updateCustomer(customer);

        System.out.println("Customer succesfully updated!");

    }

}
