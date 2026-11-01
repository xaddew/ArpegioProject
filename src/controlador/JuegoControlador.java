
package controlador;

import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 
import java.awt.event.KeyEvent; 
import java.awt.event.KeyListener; 
import java.util.ArrayList;
import javax.swing.Timer; 
import modelo.combate.Proyectil;
import modelo.jugadores.Pianista; 
import vista.NivelPanel;


public class JuegoControlador implements KeyListener, ActionListener {
    
    private Pianista pianista;
    private NivelPanel nivelPanel;
    private Timer gameLoop;
    
    private ArrayList<Proyectil> proyectiles = new ArrayList<>();   //usamos el arraylist para gestionar los proyectiles activos en pantalla
    
    private boolean izquierda = false;      //la implementación de estos booleans me fixean el error de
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
        if(izquierda && !derecha) {
            pianista.setVelocidadX(-5);
        } else if(derecha && !izquierda) {
            pianista.setVelocidadX(5);
        } else {
            pianista.setVelocidadX(0);
        }
        
        pianista.mover();
        pianista.aplicarGravedad(nivelPanel.getAltoSuelo());
        //este for me permite recorrer el arraylist para mover cada proyectil y borrar los inactivos
        for(int i = 0; i < proyectiles.size(); i++) {
            Proyectil p = proyectiles.get(i);
            p.mover();
            
            if(!p.isActivo()) {
                proyectiles.remove(i);  //se saca del arraylist si salio de la pantalla
                i--;                    //y se resta el indice para no saltarse la sgte pos al borrar
            }
        }
        nivelPanel.actualizarProyectiles(proyectiles);  //se manda la lista actualizada al panel
        nivelPanel.repaint();                           //y lo redibuja en pantalla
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
        
        if(codigo == KeyEvent.VK_UP || codigo == KeyEvent.VK_W) {   //botones de salto
            pianista.saltar();
        }
        
        if(codigo == KeyEvent.VK_Z || codigo == KeyEvent.VK_J) {    //botones de disparo
            Proyectil nuevoProyectil = pianista.disparar();
            proyectiles.add(nuevoProyectil);         //se agrega el nuevo proyectil retornado al arraylist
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
