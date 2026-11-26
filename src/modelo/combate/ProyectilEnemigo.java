package modelo.combate;

import java.awt.Rectangle;

public class ProyectilEnemigo {
    private int posX;
    private int posY;
    private int ancho = 14;
    private int alto = 14;
    private int velocidad = 6;
    private boolean direccionDerecha;
    private boolean activo = true;

    public ProyectilEnemigo(int posX, int posY, boolean direccionDerecha) {
        this.posX = posX;
        this.posY = posY;
        this.direccionDerecha = direccionDerecha;
    }

    //mueve el proyectil enemigo
    public void mover() {
        if (!activo) {
            return;
        }
        
        if (direccionDerecha) {
            posX += velocidad;
        } else {
            posX -= velocidad;
        }

        //se desactiva si sale de la pantalla
        if (posX < -40 || posX > 840) {
            activo = false;
        }
    }

    public Rectangle getHitbox() {
        return new Rectangle(posX, posY, ancho, alto);
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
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