package Ejercicios;
//sincronizacion

//tipoAeronave, Temporizadore iniciar en el enunciado

public class Control {
	private boolean puedeDespegar=true;
	private TipoAeronave ultimo;
	
	private final int ESPERA_AVION=2*60;
	private final int ESPERA_AVIONETA=1*60;
	
	private Temporizador temporizador= new Temporizador(this);
	
	public synchronized void esperaDespegue(TipoAeronave t) {
		while(!puedeDespegar) 
			try(wait);
			} catch (InterrumptedException e) {}
			puedeDespegar=false;
			ultimo=t;
			}
	public synchronized void despega() {
		switch(ultimo) {
		case AVION: temporizador.iniciar(ESPERA_AVION); break;
		case AVIONETA: temporizador.iniciar(ESPERA_AVIONETA); break;
	}
		
	public synchronized void autorizaDespegue() {
		puedeDespegar=true;
		notifyAll;
	}
}

