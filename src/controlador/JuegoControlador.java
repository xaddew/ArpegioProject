
package controlador;
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 
import java.awt.event.KeyEvent; 
import java.awt.event.KeyListener; 
import javax.swing.Timer; 
import modelo.jugadores.Pianista; 
import vista.NivelPanel;


public class JuegoControlador implements KeyListener, ActionListener {
    
    private Pianista pianista;
    private NivelPanel nivelPanel;
    private Timer gameLoop;

    public JuegoControlador(Pianista pianista, NivelPanel nivelPanel) {
        this.pianista = pianista;
        this.nivelPanel = nivelPanel;
        this.nivelPanel.addKeyListener(this);
        this.gameLoop = new Timer(16, this);
    }
    
    public void iniciar() {
        this.gameLoop.start();      //timer de 16mil seg
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        pianista.mover();
        pianista.aplicarGravedad(nivelPanel.getAltoSuelo());
        nivelPanel.repaint();
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        int codigo = e.getKeyCode();
        if(codigo == KeyEvent.VK_LEFT || codigo == KeyEvent.VK_A) {
            pianista.setVelocidadX(-5);
        }
        
        if(codigo == KeyEvent.VK_RIGHT || codigo == KeyEvent.VK_D) {
            pianista.setVelocidadX(5);
        }
        
        if(codigo == KeyEvent.VK_W || codigo == KeyEvent.VK_UP) {
            pianista.saltar();
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        int codigo = e.getKeyCode();
        
        if(codigo == KeyEvent.VK_LEFT || codigo == KeyEvent.VK_RIGHT) {
            pianista.setVelocidadX(0);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        
    }
    



    
    
    
    
}
