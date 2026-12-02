package gui.paneles.boveda;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

import bd.GestorBD;
import domain.Contrasena;
import domain.SeguridadContrasena;
import gui.modelos.GestorContrasenaTableModel;

// Bóveda de contraseñas: buscador, tabla y acciones sobre la fila seleccionada
public class PanelBoveda extends JPanel {
	private static final long serialVersionUID = 1L;

	private JTextField txtBuscar;
	private JButton btnBuscar;
	private GestorContrasenaTableModel modeloTabla;
	private JTable tablaBoveda;
	private JButton btnCopiarUser;
	private JButton btnCopiarPass;
	private JButton btnVerPass;
	private JButton btnEliminar;

	public PanelBoveda() {
		super(new BorderLayout(10, 10));
		setBorder(BorderFactory.createTitledBorder("Bóveda de Contraseñas"));

		// Barra superior de la bóveda (Buscador)
		JPanel panelAccionesBovedaTop = new JPanel(new BorderLayout(5, 0));
		txtBuscar = new JTextField();
		txtBuscar.setToolTipText("Buscar por servicio o usuario");
		btnBuscar = new JButton("Buscar");
		panelAccionesBovedaTop.add(txtBuscar, BorderLayout.CENTER);
		panelAccionesBovedaTop.add(btnBuscar, BorderLayout.EAST);
		add(panelAccionesBovedaTop, BorderLayout.NORTH);

		// Tabla con el modelo propio dentro de un JScrollPane
		modeloTabla = new GestorContrasenaTableModel();
		tablaBoveda = new JTable(modeloTabla);
		add(new JScrollPane(tablaBoveda), BorderLayout.CENTER);
		configurarRenderersTabla(tablaBoveda);

		// Barra inferior de la bóveda (Acciones sobre la fila seleccionada)
		JPanel panelAccionesBovedaBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		btnCopiarUser = new JButton("📋 Copiar Usuario");
		btnCopiarPass = new JButton("🔑 Copiar Contraseña");
		btnVerPass = new JButton("👁 Mostrar Contraseña");
		btnEliminar = new JButton("🗑 Eliminar");
		panelAccionesBovedaBottom.add(btnEliminar);
		panelAccionesBovedaBottom.add(btnCopiarUser);
		panelAccionesBovedaBottom.add(btnCopiarPass);
		panelAccionesBovedaBottom.add(btnVerPass);
		add(panelAccionesBovedaBottom, BorderLayout.SOUTH);

		// ---- Listeners ----
		btnBuscar.addActionListener(e -> buscar());
		txtBuscar.addActionListener(e -> buscar()); // también al pulsar Enter

		btnCopiarUser.addActionListener(e -> {
			Contrasena c = getSeleccionada();
			if (c != null) copiarAlPortapapeles(c.getUsuario());
		});

		btnCopiarPass.addActionListener(e -> {
			Contrasena c = getSeleccionada();
			if (c != null) copiarAlPortapapeles(c.getPassword());
		});

		btnVerPass.addActionListener(e -> {
			boolean mostrar = btnVerPass.getText().contains("Mostrar");
			modeloTabla.setMostrarPasswords(mostrar);
			btnVerPass.setText(mostrar ? "👁 Ocultar Contraseña" : "👁 Mostrar Contraseña");
		});

		btnEliminar.addActionListener(e -> eliminarSeleccionada());

		// Cargamos los datos guardados al crear el panel
		recargarDatos();
	}

	// Vuelve a leer todas las contraseñas de la BD (llámalo tras insertar/borrar)
	public void recargarDatos() {
		modeloTabla.setDatos(GestorBD.obtenerContrasenas());
	}

	private void buscar() {
		String texto = txtBuscar.getText().trim();
		if (texto.isEmpty()) {
			recargarDatos();
		} else {
			modeloTabla.setDatos(GestorBD.buscarContrasenas(texto));
		}
	}

	// Borra de la BD la contraseña seleccionada, pidiendo confirmación antes
	private void eliminarSeleccionada() {
		Contrasena c = getSeleccionada();
		if (c == null) return; // no hay fila seleccionada (ya se ha avisado)

		int respuesta = JOptionPane.showConfirmDialog(this,
				"¿Seguro que quieres eliminar la contraseña de\n" + c.getServicio() + " (" + c.getUsuario() + ")?\n"
						+ "Esta acción no se puede deshacer.",
				"Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

		if (respuesta != JOptionPane.YES_OPTION) return;

		if (GestorBD.eliminarContrasena(c.getId())) {
			buscar(); // recarga la tabla respetando el texto del buscador (si lo hay)
		} else {
			JOptionPane.showMessageDialog(this, "No se ha podido eliminar la contraseña.",
					"Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	// Devuelve la Contrasena de la fila seleccionada, o null si no hay ninguna
	private Contrasena getSeleccionada() {
		int fila = tablaBoveda.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Selecciona primero una fila de la tabla.");
			return null;
		}
		return modeloTabla.getContrasenaEn(tablaBoveda.convertRowIndexToModel(fila));
	}

	private void copiarAlPortapapeles(String texto) {
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(texto), null);
	}

	// Colorea la columna de contraseña según su nivel de seguridad
	private void configurarRenderersTabla(JTable tablaBoveda) {
		DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
			private static final long serialVersionUID = 1L;

			@Override
			public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
					boolean hasFocus, int row, int column) {
				super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
				setHorizontalAlignment(SwingConstants.LEFT);

				if (!isSelected) {
					setForeground(table.getForeground());
					if (column == 2) {
						int modelRow = table.convertRowIndexToModel(row);
						Contrasena c = modeloTabla.getContrasenaEn(modelRow);
						SeguridadContrasena seg = c.getSeguridad();
						if (seg != null) {
							switch (seg) {
							case DEBIL:  setForeground(Color.RED); break;
							case MEDIA:  setForeground(new Color(204, 153, 0)); break; // amarillo oscuro, se lee mejor
							case FUERTE: setForeground(new Color(0, 153, 0)); break;
							}
						}
					}
				}
				return this;
			}
		};
		tablaBoveda.setDefaultRenderer(Object.class, renderer);
		tablaBoveda.setDefaultRenderer(String.class, renderer); // el modelo devuelve String.class
	}
}
