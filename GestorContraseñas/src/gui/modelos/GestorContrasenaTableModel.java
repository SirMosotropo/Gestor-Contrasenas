package gui.modelos;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

// Modelo de datos de la JTable de la bóveda
public class GestorContrasenaTableModel extends AbstractTableModel {

	private static final long serialVersionUID = 1L;

	private final String[] columnas = {"Servicio / Sitio", "Usuario / Email", "Contraseña"};

	// Cada fila es un Object[] {servicio, usuario, contraseña}
	// (mismo formato que devuelve GestorBD.obtenerContrasenas())
	private final List<Object[]> datos = new ArrayList<>();

	public GestorContrasenaTableModel() {
		// Datos de ejemplo mientras no se carguen desde la base de datos
		datos.add(new Object[] {"Google", "usuario@gmail.com", "••••••••"});
		datos.add(new Object[] {"GitHub", "dev_user", "••••••••"});
		datos.add(new Object[] {"Universidad", "estudiante@edu.es", "••••••••"});
	}

	@Override
	public int getRowCount() {
		return datos.size();
	}

	@Override
	public int getColumnCount() {
		return columnas.length;
	}

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		Object[] fila = datos.get(rowIndex);
		switch (columnIndex) {
		case 0: return fila[0]; // Servicio
		case 1: return fila[1]; // Usuario
		case 2: return fila[2]; // Contraseña
		default: return null;
		}
	}

	// Cambia las cabeceras de las columnas de A,B,C por sus nombres correctos.
	@Override
	public String getColumnName(int column) {
		return columnas[column];
	}

	@Override
	public Class<?> getColumnClass(int columnIndex) {
		return String.class;
	}

	@Override
	public boolean isCellEditable(int rowIndex, int columnIndex) {
		return false;
	}
}