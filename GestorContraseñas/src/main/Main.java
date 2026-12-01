package main;

import javax.swing.SwingUtilities;

import bd.GestorBD;
import gui.VentanaLogin;

public class Main {

	public static void main(String[] args) {
		//Se crean la bases de datos y las tablas si no existen
		GestorBD.inicializarBD();
		// Arrancamos la aplicación en el Event Dispatch Thread mediante invokeLater (OBLIGATORIO)
		// La primera ventana que se muestra es la de inicio de sesión
		SwingUtilities.invokeLater(() -> {
			VentanaLogin login = new VentanaLogin();
			login.setVisible(true);
		});
	}
}
