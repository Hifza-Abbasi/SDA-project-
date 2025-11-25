/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bakerymanagementsystem;

import java.util.Scanner;

public class Bakerymanagementsystem {

    public static void main(String[] args) {
        Bakery bakery = new Bakery();

        // Sample Products
        bakery.addProduct("Cake", 500);
        bakery.addProduct("Brownie", 150);
        bakery.addProduct("Pastry", 120);

        // Sample Customers
        bakery.addCustomer("Hafsa", "hafsa@gmail.com");
        bakery.addCustomer("Areej", "areej@gmail.com");

        BakeryController controller = new BakeryController(bakery);
        controller.start();
    }
}