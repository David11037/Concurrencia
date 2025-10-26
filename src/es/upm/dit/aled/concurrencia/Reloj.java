package es.upm.dit.aled.concurrencia;

import java.time.LocalDateTime;

//Nuestra clase ha de extender la clase Thread 
public class Reloj extends Thread {
	
	//Debemos reescribir la clase run()
	@Override
	public void run() {
		try {
			while(true) {
				//Hacemos que espere 1000 ms
				sleep(1000);
				System.out.println(LocalDateTime.now().toString());
			}
		}catch(InterruptedException e) {
			return;
		}
	}
	
}
