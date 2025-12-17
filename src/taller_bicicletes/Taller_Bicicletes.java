/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller_bicicletes;

import java.util.Scanner;

/**
 *
 * @author Liz Dayana
 */
public class Taller_Bicicletes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Bicicletes bicicletes = new Bicicletes();
        Reparacions reparacions = new Reparacions();
        Scanner sc = new Scanner(System.in);

        bicicletes.afegirBici(new Bicicleta(1, "Muntanya"));
        bicicletes.afegirBici(new Bicicleta(2, "Carretera"));
        bicicletes.afegirBici(new Bicicleta(3, "Pista"));
        bicicletes.afegirBici(new Bicicleta(4, "Urbana"));

        boolean finalitzat = false;

        while (!finalitzat) {

            System.out.println("\n  Menu d'opcions  ");
            System.out.println("-----------------------");
            System.out.println("1. Reparar bicicleta");
            System.out.println("2. Estat reparacio");
            System.out.println("3. Sortir");
             System.out.println("-----------------------");
            System.out.println("Escull opcio: ");
            int opcio = sc.nextInt();

            switch (opcio) {
                case 1:
                    System.out.println("");
                    bicicletes.mostrarBicicletas();

                    System.out.print("ID bicicleta a reparar: ");
                    int idBici = sc.nextInt();
                    Bicicleta b = bicicletes.buscarPerId(idBici);

                    if (b == null) {
                        System.out.println("No existeix la bicicleta");
                    }
                    if (!b.isDisponible()) {
                        System.out.println("Ja s'esta reparan");
                    }

                    Reparacio rep = new Reparacio(b, 20);
                    reparacions.afegirReparacio(rep);
                    System.out.println("Comenzem la reparacio de la bicicleta " + b.getModel() + ".\n Estat: " + rep.getEstat());
                    break;

                case 2:
                    System.out.print("Insereix ID de la bicicleta per veure l'estat : ");
                    int idEstat = sc.nextInt();
                    Bicicleta bci = bicicletes.buscarPerId(idEstat);

                    if (bci == null) {
                        System.out.println("No existeix la bicicleta");
                        break;
                    }

                    Reparacio r = reparacions.buscarBicicleta(bci);
                    if (r == null) {
                        System.out.println("No s'esta reparat aquesta bicicleta");
                        break;
                    }

                    if (!r.estaFinalitzada()) {
                        r.avançarEstat();
                        System.out.println("Estat actual de la reparacio: " + r.getEstat());

                        if (r.estaFinalitzada()) {
                            System.out.print("Cuantes hores s'han fet de reparacio? ");
                            double hores = sc.nextDouble();
                            double total = r.calcularFactura(hores);
                            System.out.println("La factura(horestreballades x preu la hora + IVA incluit) total es de: " + total + " euros");

                            r.tornar();
                        }

                    } else {
                        System.out.println("Ja esta finalitzada");
                    }
                    break;

                case 3:
                    System.out.println("Sortint del programa...");
                    finalitzat = true;
                    break;

                default:
                    System.out.println("Opcio incorrecte");
            }
        }
    }
}
