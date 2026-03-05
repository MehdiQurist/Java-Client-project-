package com.mycompany.service.menu;

import com.mycompany.DAO.CustomerDBService;
import com.mycompany.beans.Customer;
import com.mycompany.service.menuinter.MenuDeleteCustomerServiceInter;
import java.util.List;
import java.util.Scanner;

public class MenuDeleteCustomerService implements MenuDeleteCustomerServiceInter {

    @Override
    public void process() {
        CustomerDBService customerService = new CustomerDBService();
        List<Customer> customers = customerService.getCustomers();
        for (Customer customer : customers) {
            System.out.println(customer.toString());
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("Which customer do you want delete? Select customer's number:");
        int index = sc.nextInt();
        customerService.deleteCustomer(index);
        System.out.println("Customer succesfully deleted!");
    }

}
