
package vista;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import modelo.jugadores.Pianista;
import controlador.JuegoControlador;
import java.io.IOException;
import modelo.Partida;
import vista.NivelPanel;

    
public class VentanaJuego extends JFrame {
    
    private Pianista pianista;
    private NivelPanel nivelPanel;
    private JuegoControlador controlador;
        
    public VentanaJuego(String nombre,boolean continuar) throws IOException {
        this.setTitle("Arpegio");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        
        Partida partida = new Partida(520);
        Pianista pianista = new Pianista(100, 400);
        
        nivelPanel = new NivelPanel(pianista, null, null);
        controlador = new JuegoControlador(pianista, nivelPanel);
        //Se valida antes de mostrar la ventana, si falla , no abre y el menu muestra error
          if (continuar) {
            controlador.cargarPartidaGuardada();// restaura nombre, puntaje y pianista
        } else {
            controlador.setNombreJugador(nombre);  // valida el nombre (lanza error si es inválido)
        }
        
        
        add(nivelPanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        
        controlador.iniciarJuego();
        
        this.add(nivelPanel);
        nivelPanel.requestFocusInWindow();
        
        controlador.iniciarJuego();
        this.setVisible(true);
        }
    }
