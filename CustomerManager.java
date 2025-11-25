/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bakerymanagementsystem;

import java.util.ArrayList;
import java.util.List;

public class CustomerManager implements ICustomerService {
    private final List<Customer> customers = new ArrayList<>();
    private int nextCustomerId = 1;

    @Override
    public Customer addCustomer(String name, String email) {
        Customer c = new Customer(nextCustomerId++, name, email);
        customers.add(c);
        return c;
    }

    @Override
    public Customer searchCustomer(int id) {
        return customers.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
    }

    @Override
    public void showCustomers() {
        System.out.println("\n------- CUSTOMER LIST -------");
        customers.forEach(Customer::showDetails);
    }
}