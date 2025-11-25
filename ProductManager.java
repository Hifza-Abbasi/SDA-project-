/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bakerymanagementsystem;

import java.util.ArrayList;
import java.util.List;

public class ProductManager implements IProductService {
    private final List<Product> products = new ArrayList<>();

    @Override
    public void addProduct(String name, double price) {
        products.add(new Product(name, price));
    }

    @Override
    public void showProducts() {
        System.out.println("\n------- PRODUCT LIST -------");
        int i = 1;
        for (Product p : products) System.out.println(i++ + ". " + p);
    }

    public Product getProduct(int index) {
        if (index < 0 || index >= products.size()) return null;
        return products.get(index);
    }
}
