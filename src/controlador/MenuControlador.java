package controlador;

import java.io.IOException;
import persistencia.GestionArchivo;
import vista.VentanaPrincipal;

public class MenuControlador {
    
    public interface Iniciador {
        void iniciar(String nombre, boolean continuar) throws IOException;
    }
    
    private final VentanaPrincipal vista;
    private final Iniciador iniciador;

    public MenuControlador(VentanaPrincipal vista, GestionArchivo gestion, Iniciador iniciador) {
        this.vista = vista;
        this.iniciador = iniciador;

        //habilita continuar solo si existe partida guardada
        vista.setContinuarHabilitado(gestion.existePartida());
        
        //asigna eventos a los botones del menu
        vista.onNueva(l -> nuevaPartida());
        vista.onContinuar(l -> continuarPartida());
        vista.onSalir(l -> System.exit(0));
    }
    
    private void nuevaPartida() {
        String nombre = vista.pedirNombre("");
        while (nombre != null) { //si es null el usuario cancelo
            try {
                iniciador.iniciar(nombre, false);
                vista.dispose();
                return;
            } catch (IOException ex) {
                vista.mostrarError("No se pudo iniciar la partida: " + ex.getMessage());
                return;
            }
        }
    }
    
    private void continuarPartida() {
        try {
            iniciador.iniciar("", true);
            vista.dispose();
        } catch (IllegalArgumentException | IOException ex) {
            vista.mostrarError("No se pudo cargar la partida: " + ex.getMessage());
        }
    }
}