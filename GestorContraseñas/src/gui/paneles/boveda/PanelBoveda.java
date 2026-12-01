package gui.paneles.boveda;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

import domain.Contrasena;
import domain.SeguridadContrasena;
import gui.modelos.GestorContrasenaTableModel;

// Bóveda de contraseñas: buscador, tabla y acciones sobre la fila seleccionada
public class PanelBoveda extends JPanel {
	// Declaramos serialVersionUID para evitar el aviso de interfaz Serializable
	private static final long serialVersionUID = 1L;

	private JTextField txtBuscar;
	private JButton btnBuscar;
	private GestorContrasenaTableModel modeloTabla;
	private JTable tablaBoveda;
	private JButton btnCopiarUser;
	private JButton btnCopiarPass;
	private JButton btnVerPass;

	public PanelBoveda() {
		super(new BorderLayout(10, 10));
		setBorder(BorderFactory.createTitledBorder("Bóveda de Contraseñas"));

		// Barra superior de la bóveda (Buscador)
		JPanel panelAccionesBovedaTop = new JPanel(new BorderLayout(5, 0));
		txtBuscar = new JTextField(" Buscar en la bóveda...");
		btnBuscar = new JButton("Buscar");
		panelAccionesBovedaTop.add(txtBuscar, BorderLayout.CENTER);
		panelAccionesBovedaTop.add(btnBuscar, BorderLayout.EAST);
		add(panelAccionesBovedaTop, BorderLayout.NORTH);

		// Tabla con el modelo propio dentro de un JScrollPane
		modeloTabla = new GestorContrasenaTableModel();
		tablaBoveda = new JTable(modeloTabla);
		add(new JScrollPane(tablaBoveda), BorderLayout.CENTER);
		
		//Renderer
		configurarRenderersTabla(tablaBoveda);
		

		// Barra inferior de la bóveda (Acciones sobre la fila seleccionada)
		JPanel panelAccionesBovedaBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		btnCopiarUser = new JButton("📋 Copiar Usuario");
		btnCopiarPass = new JButton("🔑 Copiar Contraseña");
		btnVerPass = new JButton("👁 Mostrar Contraseña");
		panelAccionesBovedaBottom.add(btnCopiarUser);
		panelAccionesBovedaBottom.add(btnCopiarPass);
		panelAccionesBovedaBottom.add(btnVerPass);
		add(panelAccionesBovedaBottom, BorderLayout.SOUTH);
	}
	//Renderer aun no funcional
	private void configurarRenderersTabla(JTable tablaBoveda) {
	    DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
	        private static final long serialVersionUID = 1L;

	        @Override
	        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
	                boolean hasFocus, int row, int column) {
	            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

	            setIcon(null);
	            setHorizontalAlignment(SwingConstants.LEFT);

	            if (!isSelected) {
	                int modelRow = table.convertRowIndexToModel(row);
	                Object valorColumna = table.getModel().getValueAt(modelRow, 2); 

	                if (valorColumna instanceof Contrasena) {
	                    Contrasena contrasena = (Contrasena) valorColumna;

	                   /*  if (contrasena.getSeguridadContrasena() != null) {
	                        switch (contrasena.getSeguridadContrasena()) {
	                            case SeguridadContrasena.DEBIL:setForeground(Color.RED);break;
	                            case SeguridadContrasena.MEDIA:setForeground(Color.YELLOW); break;
	                            case SeguridadContrasena.FUERTE:setForeground(new Color(0, 153, 0)); break;
	                            default: setForeground(table.getForeground()); break;
	                        }
	                    } else {
	                        setForeground(table.getForeground());
	                    }*/
	                } else {
	                    setForeground(table.getForeground());
	                }
	            }
	            return this;
	        }
	    };
	    tablaBoveda.setDefaultRenderer(Object.class, renderer);
	}
}
