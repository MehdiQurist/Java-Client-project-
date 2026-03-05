package com.mycompany.service.menu;

import com.mycompany.DAO.CustomerDBService;
import com.mycompany.beans.Customer;
import com.mycompany.service.menuinter.MenuShowAllCustomersServiceInter;
import java.util.List;

public class MenuShowAllCustomersService implements MenuShowAllCustomersServiceInter {

    @Override
    public void process() {
        CustomerDBService customerService = new CustomerDBService();
        List<Customer> customers = customerService.getCustomers();       
        for (Customer customer : customers) {
            System.out.println(customer.toString());
        }
    }

}
