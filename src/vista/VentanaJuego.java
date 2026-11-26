package vista;

import controlador.JuegoControlador;
import java.awt.Dimension;
import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.JLayeredPane;
import modelo.Partida;
import modelo.jugadores.Pianista;

public class VentanaJuego extends JFrame {
    
    private Pianista pianista;
    private NivelPanel nivelPanel;
    private JuegoControlador controlador;
    private JLayeredPane capas;
    private PausaMenu pausa;
        
    public VentanaJuego(String nombre, boolean continuar) throws IOException {
        this.setTitle("Arpegio");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        
        Partida partida = new Partida(520);
        this.pianista = new Pianista(100, 400);
        
        this.nivelPanel = new NivelPanel(pianista, null, null);
        
        //contenedor de capas
        capas = new JLayeredPane();
        capas.setPreferredSize(new Dimension(800, 600));
        capas.setLayout(null);
        
        //agrega el escenario del juego
        nivelPanel.setBounds(0, 0, 800, 600);
        capas.add(nivelPanel, JLayeredPane.DEFAULT_LAYER);
        
        //crea el menu de pausa
        pausa = new PausaMenu();
        pausa.setBounds(0, 0, 800, 600);
        pausa.setVisible(false);
        
        //agrega el menu por encima del escenario
        capas.add(pausa, JLayeredPane.PALETTE_LAYER);
        controlador = new JuegoControlador(pianista, nivelPanel, capas, pausa);
        
        pausa.onContinuar(e -> controlador.continuarJuego());
        pausa.onReiniciar(e -> controlador.reiniciarJuego());
        pausa.onSalir(e -> controlador.salirJuego());

        //valida la partida antes de mostrar la ventana
        if (continuar) {
            controlador.cargarPartidaGuardada(); // restaura nombre, puntaje y pianista
        } else {
            controlador.setNombreJugador(nombre); // valida el nombre
        }

        add(capas);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        nivelPanel.requestFocusInWindow();
        controlador.iniciarJuego();
    }
}