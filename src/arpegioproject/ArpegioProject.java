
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
                //Crea el objeto de la clase VentanaPrincipal
                VentanaPrincipal menu = new VentanaPrincipal();
                //Creamos el objeto menu con tres parametros 
               new MenuControlador(menu, new GestionArchivo(), //Le entrega al controlador la vista ventana
                       //Pasamos el parametro Gestion para conectarla con las funcionalidades de persistencia
                    new MenuControlador.Iniciador() { //Creamos la interfaz iniciador que pertenece al menuControlador
                        @Override
                        public void iniciar(String nombre, boolean continuar) throws IOException {
                            new VentanaJuego(nombre, continuar); //Creamos la ventana
                        }
                    });
               
               menu.setVisible(true);
                //Mostramos el menu
           
                
            }
        });
    }
}
