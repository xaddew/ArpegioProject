
package vista;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import modelo.jugadores.Pianista;
import controlador.JuegoControlador;
import modelo.Partida;
import vista.NivelPanel;
import persistencia.GestionArchivo;

    
public class VentanaJuego extends JFrame {
    
    private Pianista pianista;
    private NivelPanel nivelPanel;
    private JuegoControlador controlador;
        
    public VentanaJuego() {
        this.setTitle("Arpegio");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        Partida partida = new Partida(520);
        Pianista pianista = new Pianista(100, 400);
        nivelPanel = new NivelPanel(pianista, null, null);
        controlador = new JuegoControlador(pianista, nivelPanel);
        GestionArchivo gestionArchivo = new GestionArchivo();
        try{
            gestionArchivo.guardarPartida(partida);
           
        }catch (java.io.IOException e){
            e.printStackTrace();
        }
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
