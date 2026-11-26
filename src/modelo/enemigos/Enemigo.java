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
    
    public void mover(ArrayList<Rectangle> plataformas, ArrayList<Rectangle> bloquesDanio) {
        int avance = movimientoDerecha ? velocidad : -velocidad;
        posX += avance;

        Rectangle hitbox = getHitBox();
        boolean choco = false;

        // 1. Colisión lateral con plataformas sólidas (paredes)
        if (plataformas != null) {
            for (Rectangle p : plataformas) {
                if (hitbox.intersects(p)) {
                    choco = true;
                    break;
                }
            }
        }

        // 2. Comprobar límites de patrulla horizontales de la sala
        if (posX + ancho >= limiteDerecho || posX <= limiteIzquierdo) {
            choco = true;
        }

        // 3. Sensor de suelo (Comprueba si hay plataforma o bloque de daño debajo)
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

            // Si el pie está en el aire (precipicio), gira
            if (!haySuelo) {
                choco = true;
            }
        }

        // Retrocede el paso y cambia de sentido al encontrar obstáculo/precipicio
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
        return ancho; }
    public int getAlto() { return alto; 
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