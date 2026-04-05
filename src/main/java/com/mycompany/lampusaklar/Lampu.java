/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lampusaklar;

/**
 *
 * @author LENOVO
 */
// Lampu (Abstract Class)
public abstract class Lampu {

    private String brand;
    private int watt;

    public Lampu( String brand, int watt ) {
        this.brand = brand;
        this.watt  = watt;
    }

    // abstract method - setiap jenis lampu implementasi sendiri
    public abstract String getNamaBrand();
    public abstract void menyala();

    public int getWatt() {
        return watt;
    }

    public String getBrand() {
        return brand;
    }

}
