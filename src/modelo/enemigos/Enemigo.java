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
            boolean movimientoDerecha, int limiteIzquierdo, int limiteDerecho, int vidaMax) {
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
    
    //mueve al enemigo comprobando colisiones y bordes
    public void mover(ArrayList<Rectangle> plataformas, ArrayList<Rectangle> bloquesDanio) {
        int avance = movimientoDerecha ? velocidad : -velocidad;
        posX += avance;

        Rectangle hitbox = getHitBox();
        boolean choco = false;

        //colision lateral con paredes
        if (plataformas != null) {
            for (Rectangle p : plataformas) {
                if (hitbox.intersects(p)) {
                    choco = true;
                    break;
                }
            }
        }

        //limites de patrulla
        if (posX + ancho >= limiteDerecho || posX <= limiteIzquierdo) {
            choco = true;
        }

        //sensor para no caer al vacio
        if (!choco) {
            int sensorX = movimientoDerecha ? (posX + ancho - 5) : posX;
            Rectangle sensorSuelo = new Rectangle(sensorX, posY + alto - 2, 5, 5);

            boolean haySuelo = false;

            if (plataformas != null) {
                for (Rectangle p : plataformas) {
                    if (sensorSuelo.intersects(p)) {
                        haySuelo = true;
                        break;
                    }
                }
            }

            if (!haySuelo && bloquesDanio != null) {
                for (Rectangle b : bloquesDanio) {
                    if (sensorSuelo.intersects(b)) {
                        haySuelo = true;
                        break;
                    }
                }
            }

            if (!haySuelo) {
                choco = true;
            }
        }

        //si choca o no hay suelo cambia de direccion
        if (choco) {
            posX -= avance;
            movimientoDerecha = !movimientoDerecha;
        }
    }
    
    //descuenta vida al enemigo
    public void recibirDanio(int cantidad) {
        if (cantidad <= 0 || vida <= 0) {
            return;
        }
        vida -= cantidad;
        if (vida < 0) {
            vida = 0;
        }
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

    public boolean estaVivo() { 
        return vida > 0; 
    }

    public int getVida() { 
        return vida; 
    }

    public int getVidaMax() { 
        return vidaMax; 
    }

    public Rectangle getHitBox() { 
        return new Rectangle(posX, posY, ancho, alto); 
    }
}