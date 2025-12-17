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

public class Bicicletes {
    private ArrayList<Bicicleta> llista = new ArrayList<>();

    public void afegirBici(Bicicleta bicicleta) {
        llista.add(bicicleta);
    }

    public Bicicleta buscarPerId(int id) {
        for (Bicicleta b : llista) {
            if (b.getId() == id) return b;
        }
        return null;
    }
    
    public void mostrarBicicletas() {
        System.out.println("Bicicletas per reparar:");
        for (Bicicleta bici : llista) {
            System.out.println(bici);
        }
    }    
    
}
