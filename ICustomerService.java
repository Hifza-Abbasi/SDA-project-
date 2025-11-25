/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bakerymanagementsystem;

/**
 *
 * @author HP
 */
public interface ICustomerService {
    Customer addCustomer(String name, String email);
    Customer searchCustomer(int id);
    void showCustomers();
}