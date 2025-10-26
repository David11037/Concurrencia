package es.upm.dit.aled.concurrencia;

public class Concurrencia {

	public static void main(String[] args) {
		
		Reloj r = new Reloj();
		r.start();
		Pitiditos p = new Pitiditos();
		p.start();

	}

}
