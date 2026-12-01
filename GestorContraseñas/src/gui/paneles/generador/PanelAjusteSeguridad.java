package gui.paneles.generador;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;

// Panel inferior con el ajuste de seguridad global (solo visible en el Generador)
public class PanelAjusteSeguridad extends JPanel {
	// Declaramos serialVersionUID para evitar el aviso de interfaz Serializable
	private static final long serialVersionUID = 1L;

	private JSlider gestorDificultad;

	public PanelAjusteSeguridad() {
		setBorder(BorderFactory.createTitledBorder("Ajuste de Seguridad Global"));

		// Selector numérico en escala con JSlider
		gestorDificultad = new JSlider(0, 100, 75);
		gestorDificultad.setMajorTickSpacing(25);
		gestorDificultad.setPaintTicks(true);
		gestorDificultad.setPaintLabels(true);

		add(new JLabel("Complejidad Mínima Exigida"));
		add(gestorDificultad);
	}

	public int getComplejidadMinima() {
		return gestorDificultad.getValue();
	}
}