/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bakerymanagementsystem;

import java.util.ArrayList;
import java.util.List;

public class OrderManager implements IOrderService {
    private final List<Order> orders = new ArrayList<>();

    @Override
    public void placeOrder(Order order) {
        orders.add(order);
        System.out.println("Order placed successfully!");
    }

    @Override
    public void showOrders() {
        System.out.println("\n------- ORDER LIST -------");
        orders.forEach(System.out::println);
    }
}