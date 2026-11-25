package modelo.enemigos;

import java.awt.Rectangle;
import java.util.ArrayList;

public abstract class Enemigo {
 
    private int vida;
    private int vidaMax;
    
    private int posX;
    private int posY;
    
    
    private int ancho;
    private int alto;
    
    private int velocidad;
    private boolean movimientoDerecha;
    
    
    private int limiteIzquierdo;
    private int limiteDerecho;

    public Enemigo(int posX, int posY, int ancho, int alto, int velocidad, 
            boolean movimientoDerecha, int limiteIzquierdo, int limiteDerecho,int vidaMax) {
        this.posX = posX;
        this.posY = posY;
        this.ancho = ancho;
        this.alto = alto;
        this.velocidad = velocidad;
        this.limiteIzquierdo = limiteIzquierdo;
        this.limiteDerecho = limiteDerecho;
        
        this.vidaMax = vidaMax;
        this.vida = vidaMax;
        this.movimientoDerecha = movimientoDerecha;
    }
    
    public void mover(ArrayList<Rectangle> plataformas, ArrayList<Rectangle> bloquesDanio) {
        int avance = movimientoDerecha ? velocidad : -velocidad;
        posX += avance;
        
        Rectangle hitbox = getHitBox();
        boolean choco = false;
        
        //colision lateral con plataformas
        if (plataformas != null) {
            for (Rectangle p : plataformas) {
                if (hitbox.intersects(p)) {
                    choco = true;
                    break;
                }
            }
        }
        
        //colision lateral con bloques de daño
        if (!choco && bloquesDanio != null) {
            for (Rectangle b : bloquesDanio) {
                if (hitbox.intersects(b)) {
                    choco = true;
                    break;
                }
            }
        }
        
        //comprobar límites de patrulla horizontales
        if (posX + ancho >= limiteDerecho || posX <= limiteIzquierdo) {
            choco = true;
        }
        
        //si chocó contra algo o llegó al limite, deshace el paso y cambia la dirección
        if (choco) {
            posX -= avance;
            movimientoDerecha = !movimientoDerecha;
        }
    }
    
    public void recibirDanio(int cantidad) {
        if (cantidad <= 0 || vida <= 0) return;
        vida -= cantidad;
        if (vida < 0) vida = 0;
    }
       
    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public boolean isMovimientoDerecha() {
        return movimientoDerecha;
    }

    public int getLimiteIzquierdo() {
        return limiteIzquierdo;
    }

    public int getLimiteDerecho() {
        return limiteDerecho;
    }
    public boolean estaVivo(){
        return vida > 0;
    }
    public int getVida(){
        return vida;
    }
    public int getVidaMax(){
        return vidaMax;
        
    }
    public Rectangle getHitBox(){
        return new Rectangle(posX,posY,ancho,alto);
        
    }
    
    
    
}
