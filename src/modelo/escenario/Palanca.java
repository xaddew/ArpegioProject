package modelo.escenario;

import java.awt.Rectangle;

public class Palanca {
    private int posX;
    private int posY;
    private int ancho;
    private int alto;
    private boolean activada;

    public Palanca(int posX, int posY, int ancho, int alto) {
        this.posX = posX;
        this.posY = posY;
        this.ancho = ancho;
        this.alto = alto;
        this.activada = false; //nace desactivada por defecto
    }

    public boolean estaActivada() {
        return activada;
    }

    public void setActivada(boolean activada) {
        this.activada = activada;
    }

    // cambia el estado de la palanca
    public void alternarEstado() {
        this.activada = !this.activada;
    }

    public Rectangle getHitbox() {
        return new Rectangle(posX, posY, ancho, alto);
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
}