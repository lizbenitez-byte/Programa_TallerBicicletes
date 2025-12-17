/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_bicicletes;

import java.util.ArrayList;

/**
 *
 * @author Liz Dayana
 */
public class Reparacions {

    private ArrayList<Reparacio> llista = new ArrayList<>();

    public void afegirReparacio(Reparacio reparacio) {
        llista.add(reparacio);
    }

    public Reparacio buscarBicicleta(Bicicleta b) {
        for (Reparacio rep : llista) {
            if (rep.getBicicleta() == b) {
                return rep;
            }
        }
        return null;
    }
}
