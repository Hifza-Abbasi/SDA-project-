/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bakerymanagementsystem;

/**
 *
 * @author HP
 */
public class InStoreOrder extends Order {
    public InStoreOrder(Customer customer, Product product, int quantity) {
        super(customer, product, quantity);
    }

    @Override
    public double calculateTotal() {
        return product.getPrice() * quantity;
    }

    @Override
    public String orderType() {
        return "In-Store";
    }
}