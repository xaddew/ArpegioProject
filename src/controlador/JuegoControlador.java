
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
    private boolean izquierda = false;      //la implementación de estos booleans me fixean el error de intercambio de
    private boolean derecha = false;        //intercambio de velocidad al anternar entre izq y der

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
        if(izquierda & !derecha) {
            pianista.setVelocidadX(-5);
        } else if(derecha && !izquierda) {
            pianista.setVelocidadX(5);
        } else {
            pianista.setVelocidadX(0);
        }
        
        pianista.mover();
        pianista.aplicarGravedad(nivelPanel.getAltoSuelo());
        nivelPanel.repaint();
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        int codigo = e.getKeyCode();
        if(codigo == KeyEvent.VK_LEFT || codigo == KeyEvent.VK_A) {     //botones de izquierda
            izquierda = true;
        }
        
        if(codigo == KeyEvent.VK_RIGHT || codigo == KeyEvent.VK_D) {    //botones de derecha
            derecha = true;
        }
        
        if(codigo == KeyEvent.VK_W || codigo == KeyEvent.VK_UP) {   //botones de salto
            pianista.saltar();
        }
        
        if(codigo == KeyEvent.VK_Z || codigo == KeyEvent.VK_J) {
            pianista.disparar();
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        int codigo = e.getKeyCode();
        
        if(codigo == KeyEvent.VK_LEFT || codigo == KeyEvent.VK_A) {
            izquierda = false;
        }
        if(codigo == KeyEvent.VK_RIGHT || codigo == KeyEvent.VK_D) {
            derecha = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        
    }
    



    
    
    
    
}
