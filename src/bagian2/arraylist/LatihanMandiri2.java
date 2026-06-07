/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bagian2.arraylist;

/**
 *
 * @author HP
 */

import java.util.ArrayList;

public class LatihanMandiri2 {
        public static void main(String[] args) {
        ArrayList<Integer> angka = new ArrayList<>();

        angka.add(10);
        angka.add(25);
        angka.add(8);
        angka.add(40);
        angka.add(17);

        int terbesar = angka.get(0);

        for (int i = 0; i < angka.size(); i++) {
            if (angka.get(i) > terbesar) {
                terbesar = angka.get(i);
            }
        }

        System.out.println("Nilai terbesar: " + terbesar);
    }
}
