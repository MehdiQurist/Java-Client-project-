package com.mycompany.service.menu;

import com.mycompany.DAO.CustomerDBService;
import com.mycompany.beans.Customer;
import com.mycompany.service.menuinter.MenuRegisterCustomerServiceInter;
import java.util.Scanner;

public class MenuRegisterCustomerService implements MenuRegisterCustomerServiceInter {
    
    @Override
    public void process() {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Type name:");
        String name = sc.nextLine();
        
        Scanner sc2 = new Scanner(System.in);
        System.out.println("Type surname:");
        String surname = sc2.nextLine();
        
        Scanner sc3 = new Scanner(System.in);
        System.out.println("Type country:");
        String country = sc3.nextLine();
        
        Scanner sc4 = new Scanner(System.in);
        System.out.println("Type city:");
        String city = sc3.nextLine();
        
        Customer customer = new Customer();
        customer.setCustomerName(name + " " + surname);
        customer.setCountry(country);
        customer.setCity(city);
        
        CustomerDBService customerService = new CustomerDBService();
        customerService.addCustomer(customer);
        
        System.out.println("Customer succesfully registered!");
        
    }
    
}
