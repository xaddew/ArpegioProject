
package vista;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import modelo.jugadores.Pianista;
import controlador.JuegoControlador;
import vista.NivelPanel;

    
public class VentanaJuego extends JFrame {
    
    private Pianista pianista;
    private NivelPanel nivelPanel;
    private JuegoControlador controlador;
        
    public VentanaJuego() {
        this.setTitle("Arpegio");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        
        Pianista pianista = new Pianista(100, 400);
        nivelPanel = new NivelPanel(pianista, null, null);
        controlador = new JuegoControlador(pianista, nivelPanel);
        
        add(nivelPanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        
        controlador.iniciarJuego();
        
        this.add(nivelPanel);
        controlador.iniciarJuego();
        this.setVisible(true);
        }
    }
