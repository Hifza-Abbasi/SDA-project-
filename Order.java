/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bakerymanagementsystem;

/**
 *
 * @author HP
 */
public abstract class Order {
    protected final Customer customer;
    protected final Product product;
    protected final int quantity;

    public Order(Customer customer, Product product, int quantity) {
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
    }

    public abstract double calculateTotal();
    public abstract String orderType();

    @Override
    public String toString() {
        return "Customer: " + customer.getName() +
                " | Item: " + product.getName() +
                " | Qty: " + quantity +
                " | Type: " + orderType() +
                " | Total: Rs." + calculateTotal();
    }
}