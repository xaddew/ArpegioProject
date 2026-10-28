
package vista;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import modelo.jugadores.Pianista;
import controlador.JuegoControlador;

    
public class VentanaJuego extends JFrame {
        
    public VentanaJuego() {
        this.setTitle("ARPEGIO");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        
        
        Pianista pianista = new Pianista(100, 390);
        NivelPanel nivelPanel = new NivelPanel(pianista);
        JuegoControlador controlador = new JuegoControlador(pianista, nivelPanel);
        
        this.add(nivelPanel);
        controlador.iniciar();
        this.setVisible(true);
        }
    }
