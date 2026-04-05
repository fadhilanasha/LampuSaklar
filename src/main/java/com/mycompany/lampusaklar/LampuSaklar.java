/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lampusaklar;

/**
 *
 * @author LENOVO
 */

// ===== FILE 4: Main =====
public class LampuSaklar {
    public static void main( String[] argv ) {

        LampuRuangan lampu = new LampuRuangan( "Philips", 18 );

        System.out.println( "=== Testing LampuRuangan ===" );
        System.out.println( lampu.getNamaBrand() );
        System.out.println( "Daya: " + lampu.getWatt() + " watt" );

        lampu.menyala();   // lampu belum dinyalakan
        lampu.turnOn();    // nyalakan lampu via saklar
        lampu.turnOff();   // matikan lampu via saklar

    }
}
