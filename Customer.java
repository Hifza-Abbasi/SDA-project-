/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bakerymanagementsystem;

/**
 *
 * @author HP
 */
public class Customer extends Person {
    public Customer(int id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public void showDetails() {
        System.out.println("ID: " + getId() + " | Name: " + getName() + " | Email: " + getEmail());
    }
}
