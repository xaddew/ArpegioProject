package arpegioproject;

import controlador.JuegoControlador;
import controlador.MenuControlador;
import javax.swing.SwingUtilities;
import vista.VentanaJuego;
import persistencia.GestionArchivo;
import vista.VentanaPrincipal;
import java.io.IOException;

public class ArpegioProject {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                //crea objeto de la ventana principal
                VentanaPrincipal menu = new VentanaPrincipal();

                //inicia el controlador del menu conectando vista y persistencia
                new MenuControlador(menu, new GestionArchivo(), new MenuControlador.Iniciador() {
                    @Override
                    public void iniciar(String nombre, boolean continuar) throws IOException {
                        new VentanaJuego(nombre, continuar); //crea la ventana de juego
                    }
                });

                menu.setVisible(true); //muestra el menu
            }
        });
    }
}