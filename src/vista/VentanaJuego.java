
package vista;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import modelo.jugadores.Pianista;
import controlador.JuegoControlador;
import java.awt.Dimension;
import java.io.IOException;
import modelo.Partida;
import vista.NivelPanel;
import javax.swing.JLayeredPane;
import vista.PausaMenu;


    
public class VentanaJuego extends JFrame {
    
    private Pianista pianista;
    private NivelPanel nivelPanel;
    private JuegoControlador controlador;
    private JLayeredPane capas; //Pasamos los atributos para el Jframe y la ventana
    private PausaMenu pausa;
    
        
    public VentanaJuego(String nombre,boolean continuar) throws IOException {
        this.setTitle("Arpegio");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        
        Partida partida = new Partida(520);
        Pianista pianista = new Pianista(100, 400);
        
        nivelPanel = new NivelPanel(pianista, null, null);
        
        //Creamos el contenedor de capas;
        capas = new JLayeredPane();
        capas.setPreferredSize(new Dimension(800,600));
        capas.setLayout(null);
        
        //Agregamos el escenario del juego
        
        nivelPanel.setBounds(0,0,800,600);
        capas.add(nivelPanel,JLayeredPane.DEFAULT_LAYER);
        
        //Creamos el menu de pausa
        
        pausa = new PausaMenu();
        pausa.setBounds(0,0,800,600);
        pausa.setVisible(false);
        
        
        //AGREGAMOS EL MENU POR ENCIMA DEL ESCENARIO
        capas.add(pausa,JLayeredPane.PALETTE_LAYER);
        
        
        
        
        
        controlador = new JuegoControlador(pianista, nivelPanel,capas,pausa);
        
        pausa.onContinuar(e -> controlador.continuarJuego());
        pausa.onReiniciar(e -> controlador.reiniciarJuego());
        pausa.onSalir(e -> controlador.salirJuego());


        
        
        //Se valida antes de mostrar la ventana, si falla , no abre y el menu muestra error
          if (continuar) {
            controlador.cargarPartidaGuardada();// restaura nombre, puntaje y pianista
        } else {
            controlador.setNombreJugador(nombre);  // valida el nombre (lanza error si es inválido)
        }
        
        
        add(capas);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        nivelPanel.requestFocusInWindow();
        controlador.iniciarJuego();
        }
    }
