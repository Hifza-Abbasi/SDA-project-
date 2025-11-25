/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bakerymanagementsystem;

import java.util.Scanner;

public class BakeryController {
    private final Bakery bakery;
    private final Scanner sc;

    public BakeryController(Bakery bakery) {
        this.bakery = bakery;
        this.sc = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println("\n===== BAKERY SYSTEM =====");
            System.out.println("1. Show Products");
            System.out.println("2. Show Customers");
            System.out.println("3. Place In-Store Order");
            System.out.println("4. Place Online Order");
            System.out.println("5. Register New Customer & Place Order");
            System.out.println("6. Show Orders");
            System.out.println("7. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> bakery.showProducts();
                case 2 -> bakery.showCustomers();
                case 3 -> placeOrder("instore");
                case 4 -> placeOrder("online");
                case 5 -> registerAndOrder();
                case 6 -> bakery.showOrders();
                case 7 -> { System.out.println("Exiting..."); return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void placeOrder(String type) {
        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();
        Customer cust = bakery.searchCustomer(id);
        if (cust == null) { System.out.println("Customer not found."); return; }

        bakery.showProducts();
        System.out.print("Select product number: ");
        int pIndex = sc.nextInt() - 1;
        Product prod = bakery.getProduct(pIndex);
        if (prod == null) { System.out.println("Invalid product."); return; }

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        Order order = type.equals("instore") ? new InStoreOrder(cust, prod, qty)
                                             : new OnlineOrder(cust, prod, qty);
        bakery.placeOrder(order);
    }

    private void registerAndOrder() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        Customer cust = bakery.addCustomer(name, email);
        System.out.println("Registration Successful!");

        bakery.showProducts();
        System.out.print("Select product number: ");
        int pIndex = sc.nextInt() - 1;
        Product prod = bakery.getProduct(pIndex);
        if (prod == null) { System.out.println("Invalid product."); return; }

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        System.out.print("Order type (1 = In-Store, 2 = Online): ");
        int type = sc.nextInt();
        Order order = (type == 1) ? new InStoreOrder(cust, prod, qty) : new OnlineOrder(cust, prod, qty);
        bakery.placeOrder(order);
    }
}