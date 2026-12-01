package hilos;

import javax.swing.SwingUtilities;
import gui.VentanaPrincipal;

public class HiloInactividad extends Thread {

    private VentanaPrincipal ventana;
    private long tiempoMaximoInactividad;
    private volatile long ultimaActividad;
    private volatile boolean activo = true; 

    public HiloInactividad(VentanaPrincipal ventana, long tiempoMaximoInactividad) {
        this.ventana = ventana;
        this.tiempoMaximoInactividad = tiempoMaximoInactividad;
        this.ultimaActividad = System.currentTimeMillis();
        setDaemon(true); // Evita que el hilo impida cerrar el programa si se cierra la ventana
    }

    public void registrarActividad() {
        this.ultimaActividad = System.currentTimeMillis();
    }

    // Método detener() completo
    public void detener() {
        this.activo = false; // Rompe la condición del bucle while
        this.interrupt();    // Interrumpe el Thread.sleep() inmediatamente
    }

    @Override
    public void run() {
        while (activo) {
            try {
                Thread.sleep(1000); // Comprueba cada segundo

                long tiempoTranscurrido = System.currentTimeMillis() - ultimaActividad;
                if (activo && tiempoTranscurrido >= tiempoMaximoInactividad) {
                    SwingUtilities.invokeLater(() -> ventana.bloquear());
                    break;
                }
            } catch (InterruptedException e) {
                // Al llamar a detener(), interrupt() lanza esta excepción y sale del bucle limpiamente
                break;
            }
        }
    }
}