package logica;

import excepciones.NoEsSegundoOrdenException;
import excepciones.NoHayRaicesRealesException;
import excepciones.ParcialException;
import java.util.ArrayList;



public class Parcial {
	private double  num_a;
	private double num_b;
	private double num_c;

	
	public double getNum_a() {
		return num_a;
	}

	public void setNum_a(double num_a) {
		this.num_a = num_a;
	}

	public double getNum_b() {
		return num_b;
	}

	public void setNum_b(double num_b) {
		this.num_b = num_b;
	}

	public double getNum_c() {
		return num_c;
	}

	public void setNum_c(double num_c) {
		this.num_c = num_c;
	}

	public  ArrayList<Double> raices (double num_a, double num_b, double num_c) throws ParcialException {
		double discriminante = Math.pow(num_b, 2) - 4*num_a*num_c;
		if (num_a == 0.0) {
			throw new NoEsSegundoOrdenException(num_a);
		}
		else if (discriminante < 0) {
			throw new NoHayRaicesRealesException ();
		}
		else if (discriminante > 0) {
			double primeraraiz = ((-1*num_b + Math.sqrt(discriminante))/(2*num_a));
			double segundaraiz = ((-1*num_b -  Math.sqrt(discriminante))/(2*num_a));
			ArrayList<Double> raices = new ArrayList<>();
			raices.add(primeraraiz);
			raices.add(segundaraiz);
			return raices;			
		}
		else {
			double unica_solucion = (-1)*num_b/(2*num_a); 
			ArrayList<Double> raiz = new ArrayList<>();
			raiz.add(unica_solucion);
			raiz.add(unica_solucion);
			return raiz;
		}
		
	}
	

}
