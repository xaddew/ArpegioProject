
package modelo.combate;

import java.awt.Rectangle;

public class Proyectil {
    private int posX;
    private int posY;
    private int ancho;
    private int alto;
    
    private int velocidad;
    private boolean direccionD;
    
    private boolean activo;
    private int danio;
    
    private int distanciaRec;
    private final int alcanceMax = 450;

    public Proyectil(int posX, int posY, boolean direccionD) {
        this.posX = posX;
        this.posY = posY;
        this.ancho = 12;
        this.alto = 12;
        this.velocidad = 10;
        this.direccionD = direccionD;
        this.activo = true;
        this.danio = 1;
        this.distanciaRec = 0;
    }
    
    public void mover() {
        if(!activo) {
            return;
        }
        if(direccionD) {
            this.posX += velocidad;
        }
        else {
            this.posX -= velocidad;
        }
        
        this.distanciaRec += velocidad;
        
        if(this.distanciaRec >= alcanceMax || this.posX < -50 || this.posY > 850) {
            this.activo = false;
        }
    }
    
    public Rectangle getHitbox() {
        return new Rectangle(posX, posY, ancho, alto);
    }

    public int getPosX() {
        return posX;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public int getPosY() {
        return posY;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public int getDanio() {
        return danio;
    }

    public void setDanio(int danio) {
        this.danio = danio;
    }   
}
