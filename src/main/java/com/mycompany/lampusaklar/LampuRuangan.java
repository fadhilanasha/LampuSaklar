/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lampusaklar;

/**
 *
 * @author LENOVO
 */
// LampuRuangan (Concrete Class)
public class LampuRuangan extends Lampu implements Switchable {

    private boolean isOn;

    public LampuRuangan( String brand, int watt ) {
        super( brand, watt );
        isOn = false;
    }

    // implementasi getNamaBrand dari abstract class Lampu
    public String getNamaBrand() {
        return "Lampu Ruangan - Merk: " + getBrand();
    } 

    // implementasi menyala dari abstract class Lampu
    public void menyala() {
        // Cahaya langsung menyala terang tanpa, warna putih
        if ( isOn )
            System.out.println( getNamaBrand() + " menyala dengan daya " + getWatt() + " watt." );
        else
            System.out.println( getNamaBrand() + " sedang mati, tidak bisa menyala." );
    } 

    // implementasi turnOn dari interface Switchable
    public void turnOn() {
        // Suara klik saklarnya keras dan terasa agak kaku saat ditekan
        isOn = true;
        System.out.println( "Klik! Saklar ditekan ke bawah. Lampu ruangan menyala!" );
        menyala();
    } 

    // implementasi turnOff dari interface Switchable
    public void turnOff() {
        // Bunyi klik kedua lebih ringan, lampu langsung padam
        isOn = false;
        System.out.println( "Klik! Saklar ditekan ke atas. Lampu ruangan mati." );
    } 
} 