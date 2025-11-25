/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bakerymanagementsystem;

public class Bakery {
    private final ProductManager productManager = new ProductManager();
    private final CustomerManager customerManager = new CustomerManager();
    private final OrderManager orderManager = new OrderManager();

    // Product
    public void addProduct(String name, double price) { productManager.addProduct(name, price); }
    public void showProducts() { productManager.showProducts(); }
    public Product getProduct(int index) { return productManager.getProduct(index); }

    // Customer
    public Customer addCustomer(String name, String email) { return customerManager.addCustomer(name, email); }
    public Customer searchCustomer(int id) { return customerManager.searchCustomer(id); }
    public void showCustomers() { customerManager.showCustomers(); }

    // Order
    public void placeOrder(Order order) { orderManager.placeOrder(order); }
    public void showOrders() { orderManager.showOrders(); }
}