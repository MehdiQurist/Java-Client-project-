package com.mycompany.DAOInter;

import com.mycompany.beans.Customer;
import java.util.List;

public interface CustomerBDServiceInter {
    
       List<Customer> getCustomers();
       void addCustomer(Customer customer);
       void updateCustomer(Customer customer);
       void deleteCustomer(int index);

}
