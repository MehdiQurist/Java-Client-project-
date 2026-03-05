package com.mycompany.DAO;

import static com.mycompany.DAO.ConnectionDatabase.connectDB;
import com.mycompany.DAOInter.CustomerBDServiceInter;
import com.mycompany.beans.Customer;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CustomerDBService implements CustomerBDServiceInter {

    @Override
    public List<Customer> getCustomers() {
        List<Customer> customers = new ArrayList();
        try ( Connection c = connectDB()) {
            Statement st = c.createStatement();
            st.execute("select * from customers");
            ResultSet rs = st.getResultSet();

            while (rs.next()) {
                Customer customer = new Customer();
                int id = rs.getInt("customerNumber");
                String name = rs.getString("customerName");
                String country = rs.getString("country");
                String city = rs.getString("city");
                double creditLimit = rs.getDouble("creditLimit");

                customer.setCustomerNo(id);
                customer.setCustomerName(name);
                customer.setCountry(country);
                customer.setCity(city);
                customer.setCreditLimit(creditLimit);

                customers.add(customer);
            }
        } catch (Exception ex) {
            System.out.println("Cann't fint information!");
        }
        return customers;
    }

    @Override
    public void addCustomer(Customer customer) {
        try ( Connection c = connectDB()) {
            PreparedStatement st = c.prepareStatement("insert into customers (customerName, country, city) values(?, ?, ?);");
            st.setString(1, customer.getCustomerName());
            st.setString(2, customer.getCountry());
            st.setString(3, customer.getCity());
            st.execute();
        } catch (Exception ex) {
            System.out.println("Information incorrect");
        }
    }

    @Override
    public void updateCustomer(Customer customer) {
        try ( Connection c = connectDB()) {
            PreparedStatement st = c.prepareStatement("update customers set customerName = ?, country = ?, city = ? where customerNumber = ?;");
            st.setString(1, customer.getCustomerName());
            st.setString(2, customer.getCountry());
            st.setString(3, customer.getCity());
            st.setInt(4, customer.getCustomerNo());
            st.execute();
        } catch (Exception ex) {
            System.out.println("Information incorrect");
        }
    }

    @Override
    public void deleteCustomer(int index) {
        try ( Connection c = connectDB()) {
            Statement st = c.createStatement();
            st.execute("delete from customers where customerNumber = " + index);
        } catch (Exception e) {
            System.out.println("Information incorrect");
        }
    }
    
}
