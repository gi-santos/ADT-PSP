package AppTiempo;

import java.awt.EventQueue;

import AppTiempo.vista.VentanaPrincipal;


public class Main {
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					 VentanaPrincipal vista = new VentanaPrincipal();
					 vista.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

}
