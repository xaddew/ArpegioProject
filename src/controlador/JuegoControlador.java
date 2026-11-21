
package controlador;

import java.awt.Rectangle;
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 
import java.awt.event.KeyEvent; 
import java.awt.event.KeyListener; 
import java.util.ArrayList;
import javax.swing.Timer; 
import modelo.combate.Proyectil;
import modelo.gestores.GestorNivel;
import modelo.jugadores.Pianista; 
import vista.NivelPanel;


public class JuegoControlador implements KeyListener, ActionListener {
    
    private Pianista pianista;
    private NivelPanel nivelPanel;
    private ArrayList<Proyectil> proyectiles;
    private ArrayList<Rectangle> plataformas;
    private Timer timer;
    
    private boolean teclaIzquierda;      //la implementación de estos booleans me fixean el error de
    private boolean teclaDerecha;        //intercambio de velocidad al anternar entre izq y der
    private boolean disparoPresionado;

    public JuegoControlador(Pianista pianista, NivelPanel nivelPanel) {
        this.pianista = pianista;
        this.nivelPanel = nivelPanel;
        this.plataformas = GestorNivel.cargarNivel("assets/niveles/mundo1/sala1.csv");
        this.proyectiles = new ArrayList<>();
        this.disparoPresionado = false;
        
        this.nivelPanel.setPlataformas(this.plataformas);
        this.nivelPanel.setProyectiles(this.proyectiles);
        this.nivelPanel.addKeyListener(this);
        this.nivelPanel.setFocusable(true);
        this.nivelPanel.requestFocusInWindow();
        
        this.timer = new Timer(16, this);
    }
    
    public void iniciarJuego() {
        this.timer.start();      //timer de 16mil seg
    }
    
    
    @Override
    public void actionPerformed(ActionEvent e) {
        actualizarMovimientoJugador();
        pianista.mover();
        pianista.aplicarGravedad(nivelPanel.getSueloY(), plataformas);
        actualizarProyectiles();
        nivelPanel.repaint();
    }
    
    private void actualizarMovimientoJugador() {
        if(teclaIzquierda && !teclaDerecha) {
            pianista.setVelocidadX(-5);
        }
        else if (teclaDerecha && !teclaIzquierda) {
            pianista.setVelocidadX(5);
        }
        else {
            pianista.setVelocidadX(0);
        }
    }
    
    private void actualizarProyectiles() {
        for (int i = proyectiles.size() - 1; i >= 0; i--) {
            Proyectil p = proyectiles.get(i);
            if (p.isActivo()) {
                p.mover();
            }
            else {
                proyectiles.remove(i);
            }
        }
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        int codigo = e.getKeyCode();
        
        if(codigo == KeyEvent.VK_LEFT || codigo == KeyEvent.VK_A) {     //botones de izquierda
            teclaIzquierda = true;
        }
        
        if(codigo == KeyEvent.VK_RIGHT || codigo == KeyEvent.VK_D) {    //botones de derecha
            teclaDerecha = true;
        }
        
        if(codigo == KeyEvent.VK_Z || codigo == KeyEvent.VK_J) {   //botones de salto
            pianista.saltar();
        }
        
        if((codigo == KeyEvent.VK_X || codigo == KeyEvent.VK_K) && !disparoPresionado) {    //botones de disparo
            disparoPresionado = true;
            Proyectil p = pianista.disparar();
            if(p != null) {
                proyectiles.add(p);
            }
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        int codigo = e.getKeyCode();
        
        if(codigo == KeyEvent.VK_LEFT || codigo == KeyEvent.VK_A) {
            teclaIzquierda = false;
        }
        if(codigo == KeyEvent.VK_RIGHT || codigo == KeyEvent.VK_D) {
            teclaDerecha = false;
        }
        if(codigo == KeyEvent.VK_X || codigo == KeyEvent.VK_K) {
            disparoPresionado = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        
    }    
}

