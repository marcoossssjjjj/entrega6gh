package Ejercicios;

//Clase Clave implementada en el enunciado

public class Datos {
	private boolean guardando=false;
	private int consultando =0;
	
	public synchronized void guardar(Clave clave) {
		try {
			while(guardando||consultando>0)
				wait();
			guardando=true;
		} catch (InterrumptedException e) {
			e.printStackTrace();
		}
	}
	
	public synchronized void consultar(Clave clave) {
		try {
			while(guardando)
				wait();
			consultando++;
		} catch (InterrumptedException e) {
			e.printStackTrace();
		}
	}
	
	public synchronized void terminar(Clave clave) {
		if(guardando) {
			guardando=false;
		} else if (consultando>0) {
			consultando--;
		}
		notifyAll();
	}
}
