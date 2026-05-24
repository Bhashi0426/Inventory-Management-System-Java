/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Bhashadi Rathnayaka
 */
public class Supplier {
    
    private int id;
    private String name;
    private String company;
    private String contact;

    public Supplier(int id,
            String name,
            String company,
            String contact) {

        this.id = id;
        this.name = name;
        this.company = company;
        this.contact = contact;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCompany() {
        return company;
    }

    public String getContact() {
        return contact;
    }
}

