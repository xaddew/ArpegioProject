package modelo.escenario;

import java.awt.Rectangle;
import java.util.ArrayList;

public class PlataformaMovil {
    private int posX;
    private int posY;
    private int ancho;
    private int alto;
    
    private int tipo; //7 = horizontal, 8 = vertical
    private int velocidad = 2;
    private int direccion = 1; // 1 o -1
    
    private int limiteMin;
    private int limiteMax;
    
    private int deltaX = 0;
    private int deltaY = 0;

    public PlataformaMovil(int posX, int posY, int ancho, int alto, int tipo, int rangoPixeles) {
        this.posX = posX;
        this.posY = posY;
        this.ancho = ancho;
        this.alto = alto;
        this.tipo = tipo;
        
        //calcula limites de movimiento segun el tipo
        if (tipo == 7) { // horizontal
            this.limiteMin = posX - rangoPixeles;
            this.limiteMax = posX + rangoPixeles;
        } else if (tipo == 8) { // vertical
            this.limiteMin = posY - rangoPixeles;
            this.limiteMax = posY + rangoPixeles;
        }
    }

    //actualiza la posicion de la plataforma segun su tipo
    public void actualizar(ArrayList<Rectangle> plataformasFijas) {
        deltaX = 0;
        deltaY = 0;
        
        //movimiento horizontal
        if (tipo == 7) { 
            int siguienteX = posX + (velocidad * direccion);
            Rectangle hitboxSiguiente = new Rectangle(siguienteX, posY, ancho, alto);
            
            boolean choco = false;
            if (plataformasFijas != null) {
                for (Rectangle p : plataformasFijas) {
                    if (hitboxSiguiente.intersects(p)) {
                        choco = true;
                        break;
                    }
                }
            }
            
            //si choca o llega al limite cambia de sentido
            if (choco || siguienteX >= limiteMax || siguienteX <= limiteMin) {
                direccion *= -1;
            } else {
                deltaX = velocidad * direccion;
                posX = siguienteX;
            }
            
        //movimiento vertical
        } else if (tipo == 8) { 
            int siguienteY = posY + (velocidad * direccion);
            Rectangle hitboxSiguiente = new Rectangle(posX, siguienteY, ancho, alto);
            
            boolean choco = false;
            if (plataformasFijas != null) {
                for (Rectangle p : plataformasFijas) {
                    if (hitboxSiguiente.intersects(p)) {
                        choco = true;
                        break;
                    }
                }
            }
            
            //si choca o llega al limite cambia de sentido
            if (choco || siguienteY >= limiteMax || siguienteY <= limiteMin) {
                direccion *= -1;
            } else {
                deltaY = velocidad * direccion;
                posY = siguienteY;
            }
        }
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

    public int getTipo() { 
        return tipo; 
    }

    public int getDeltaX() { 
        return deltaX; 
    }

    public int getDeltaY() { 
        return deltaY; 
    }
}