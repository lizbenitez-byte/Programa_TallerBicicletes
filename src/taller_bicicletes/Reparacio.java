/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller_bicicletes;

import java.time.LocalDate;

/**
 *
 * @author Liz dayana
 */
public class Reparacio {

    private Bicicleta bicicleta;
    private String estat;
    private double hores;
    private double preuHora;

    public Reparacio(Bicicleta bicicleta, double preuHora) {
        this.bicicleta = bicicleta;
        this.preuHora = preuHora;
        this.estat = "inici";
        bicicleta.setDisponible(false);
    }

    public String getEstat() {
        return estat;
    }

    public void avançarEstat() {
        if (estat.equals("inici")) {
            estat = "en proces";
        } else if (estat.equals("en proces")) {
            estat = "finalitzada";
        }
    }

    public boolean estaFinalitzada() {
        return estat.equals("finalitzada");
    }

    public double calcularFactura(double horesTreball) {
        this.hores = horesTreball;
        double hp = (hores * preuHora);
        return hp + (hp * 1.16);
    }

    public Bicicleta getBicicleta() {
        return bicicleta;
    }

    public void tornar() {
        bicicleta.setDisponible(true);
    }

    @Override
    public String toString() {
        return "Reparacio{" + "bicicleta=" + bicicleta + ", estat=" + estat + ", hores=" + hores + ", preuHora=" + preuHora + '}';
    }
    
}
