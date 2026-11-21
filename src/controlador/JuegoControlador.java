
package controlador;

import java.awt.Rectangle;
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 
import java.awt.event.KeyEvent; 
import java.awt.event.KeyListener; 
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.Timer; 
import modelo.combate.Proyectil;
import modelo.gestores.GestorNivel;
import modelo.jugadores.Pianista; 
import vista.NivelPanel;
import persistencia.GestionArchivo;
import modelo.Partida;
import javax.swing.JOptionPane;

public class JuegoControlador implements KeyListener, ActionListener {
    
    private Pianista pianista;
    private NivelPanel nivelPanel;
    private ArrayList<Proyectil> proyectiles;
    private ArrayList<Rectangle> plataformas;
    private Timer timer;
    //Declaramos los atributos para el guardado y carga de la partida
    private Partida partida;
    private GestionArchivo gestion;
    
    
    
    private boolean teclaIzquierda;      //la implementación de estos booleans me fixean el error de
    private boolean teclaDerecha;        //intercambio de velocidad al anternar entre izq y der
    private boolean disparoPresionado;

    public JuegoControlador(Pianista pianista, NivelPanel nivelPanel) {
        this.pianista = pianista;
        this.nivelPanel = nivelPanel;
        this.plataformas = GestorNivel.cargarNivel("assets/niveles/mundo1/sala1.csv");
        this.proyectiles = new ArrayList<>();
        this.disparoPresionado = false;
        
        this.partida = new Partida(nivelPanel.getSueloY());
        this.partida.agregarIntegrante(pianista);
        this.gestion = new GestionArchivo();
        
        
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
    public void guardarPartida(){
        try{
            gestion.guardarPartida(partida);
            mostrarMensaje("Partida guardada");
            
        }catch(IOException ex){
            mostrarMensaje("No se pudo guardar la partida: " + ex.getMessage());
            
        }
    }
    
    public void cargarPartida(){
        if(!gestion.existePartida()){
            mostrarMensaje("No hay una partida guardada");
            return;
        }
        try{
            gestion.cargarPartida(partida);
            proyectiles.clear();
            mostrarMensaje("Partida cargada");
            
        }catch(IOException ex){
            mostrarMensaje("No se pudo cargar la partida: " + ex.getMessage());
        }
    }
    //Asigna el nombre al jugador (lanza IllegalA si no es valido
    public void setNombreJugador(String nombre){
        partida.setJugadorNombre(nombre);
    }
    //Carga la partida guardada sin mostrar aviso (solo se usa desde la pantalla de inicio)
    public void cargarPartidaGuardada() throws IOException{
        gestion.cargarPartida(partida);
        proyectiles.clear();
        
    }
    
    
    
    
    public void mostrarMensaje(String mensaje){
        timer.stop(); //Pausa mientras se ve el mensaje
        JOptionPane.showMessageDialog(nivelPanel, mensaje);
        teclaIzquierda = false; //Se pudo soltar la tecla mientras estaba el dialogo
        
        teclaDerecha = false;
        disparoPresionado = false;
        timer.start();
        nivelPanel.requestFocusInWindow();
        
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
        //Implementamos los botones para guardar y cargar partida
        if (codigo == KeyEvent.VK_G){
            guardarPartida();
        }
        if (codigo == KeyEvent.VK_C){
            cargarPartida();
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

