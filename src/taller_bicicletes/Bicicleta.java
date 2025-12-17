/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_bicicletes;

/**
 *
 * @author Liz Dayana
 */
public class Bicicleta {

    private int id;
    private String model;
    private boolean disponible;

    public Bicicleta(int id, String model) {
        this.id = id;
        this.model = model;
        this.disponible = true;
    }

    public int getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "Bicicleta "+ id + " --> model: " + model + ", disponible: " + disponible + ".";
    }
}
