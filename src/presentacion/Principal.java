package presentacion;

import java.util.ArrayList;

import excepciones.ParcialException;
import logica.Parcial;

public class Principal {
	public static void main(String[] args) {
        Parcial parcial = new Parcial();

        try {
            ArrayList<Double> raices = parcial.raices(1.0, -3.0, 2.0);
            System.out.println("Raíz 1: " + raices.get(0));
            System.out.println("Raíz 2: " + raices.get(1));
        } 
        catch (ParcialException e) {
            System.err.println("Error: " + e.getMessage());
        }
        try {
            ArrayList<Double> raices = parcial.raices(0.0, -3.0, 2.0);
            System.out.println("Raíz 1: " + raices.get(0));
            System.out.println("Raíz 2: " + raices.get(1));
        } 
        catch (ParcialException e) {
            System.err.println("Error: " + e.getMessage());
        }
        try {
            ArrayList<Double> raices = parcial.raices(1.0, 2.0, 3.0);
            System.out.println("Raíz 1: " + raices.get(0));
            System.out.println("Raíz 2: " + raices.get(1));
        } 
        catch (ParcialException e) {
            System.err.println("Error: " + e.getMessage());
        }
        
        
    }
	}

