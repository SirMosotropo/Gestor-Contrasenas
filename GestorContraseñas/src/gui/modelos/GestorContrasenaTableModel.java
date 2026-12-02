package gui.modelos;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import domain.Contrasena;

// Modelo de datos de la JTable de la bóveda. Ahora guarda objetos Contrasena
// que vienen de la base de datos.
public class GestorContrasenaTableModel extends AbstractTableModel {

	private static final long serialVersionUID = 1L;

	private final String[] columnas = {"Servicio / Sitio", "Usuario / Email", "Contraseña"};

	private List<Contrasena> datos = new ArrayList<>();

	// Si es true, la columna de contraseña se muestra en claro
	private boolean mostrarPasswords = false;

	// Sustituye el contenido de la tabla (por ejemplo, con lo leído de la BD)
	public void setDatos(List<Contrasena> nuevosDatos) {
		this.datos = new ArrayList<>(nuevosDatos);
		fireTableDataChanged(); // avisa a la JTable de que se repinte
	}

	// Devuelve el objeto completo de una fila (útil para copiar, borrar, el renderer...)
	public Contrasena getContrasenaEn(int fila) {
		return datos.get(fila);
	}

	public void setMostrarPasswords(boolean mostrar) {
		this.mostrarPasswords = mostrar;
		fireTableDataChanged();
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
		Contrasena c = datos.get(rowIndex);
		switch (columnIndex) {
		case 0: return c.getServicio();
		case 1: return c.getUsuario();
		case 2: return mostrarPasswords ? c.getPassword() : "••••••••";
		default: return null;
		}
	}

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
