package modelo.combate;

import java.awt.Color;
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
    private int alcanceMax;
    
    private int tipoInstrumento; //0 = piano - 1 = saxofon - 2 = bateria
    private Color color;

    public Proyectil(int posX, int posY, boolean direccionD, int tipoInstrumento) {
        this.posX = posX;
        this.posY = posY;
        this.direccionD = direccionD;
        this.activo = true;
        this.distanciaRec = 0;
        this.tipoInstrumento = tipoInstrumento;
        
        //asigna valores segun el instrumento
        switch (tipoInstrumento) {
            case 1: // saxofon (rapido)
                this.ancho = 7;
                this.alto = 7;
                this.velocidad = 55;
                this.danio = 3;
                this.alcanceMax = 200;
                this.color = Color.CYAN;
                break;
            case 2: //bateria (rompe escudos)
                this.ancho = 27;
                this.alto = 27;
                this.velocidad = 3;
                this.danio = 4;
                this.alcanceMax = 550;
                this.color = Color.MAGENTA;
                break;
            case 0: //piano (default)
                this.ancho = 12;
                this.alto = 12;
                this.velocidad = 12;
                this.danio = 2;
                this.alcanceMax = 500;
                this.color = Color.GREEN;
                break;
        }
    }
    
    //mueve el proyectil en la direccion correspondiente
    public void mover() {
        if (!activo) {
            return;
        }
        if (direccionD) {
            this.posX += velocidad;
        } else {
            this.posX -= velocidad;
        }
        
        this.distanciaRec += velocidad;
        
        //desactiva si supera el limite o sale del mapa
        if (this.distanciaRec >= alcanceMax || this.posX < -50 || this.posY > 850) {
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

    public Color getColor() {
        return color;
    }
    
    public int getTipoInstrumento() {
        return tipoInstrumento;
    }
}