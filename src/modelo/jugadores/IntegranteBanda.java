package modelo.jugadores;

import java.awt.Rectangle;
import java.util.ArrayList;

public abstract class IntegranteBanda {

    private int posX;
    private int posY;
    private int ancho;
    private int alto;
    
    private int vida;
    private int vidaMax;
    
    private int velocidadX;
    private int velocidadY;
    
    private boolean enSuelo;
    private boolean mirandoDer;
    
    private long ultimoDisparo;
    private int cooldownDisparo;
    
    private final int gravedad = 1;

    public IntegranteBanda(int posX, int posY, int ancho, int alto, int vidaMax) {
        this.posX = posX;
        this.posY = posY;
        this.ancho = ancho;
        this.alto = alto;
        this.vidaMax = vidaMax;
        this.vida = vidaMax;
        
        this.velocidadX = 0;
        this.velocidadY = 0;
        this.enSuelo = false;
        this.mirandoDer = true;
        
        this.ultimoDisparo = 0;
        this.cooldownDisparo = 350;
    }

    // ancho, alto y enSuelo no agregué setters pq no hace falta modificar el valor de ninguno de esos.
    
    public abstract void mover();       //el asbtract de mover que debe heredarse en todos los personajes jugables
    
    public boolean puedoDisparar() {
        long tiempoActual = System.currentTimeMillis();
        return (tiempoActual - ultimoDisparo) >= cooldownDisparo;
    }
    
    public void registrarDisparo() {
        this.ultimoDisparo = System.currentTimeMillis();
    }
    
    public void aplicarGravedad(int limiteSueloY, ArrayList<Rectangle> plataformas) {
        this.velocidadY += gravedad;
        this.posY += velocidadY;
        
        boolean pisandoPlataforma = false;
    
        //fix para que el jugador no pueda subir por debajo de las plataformas
        if(plataformas != null) {
            for (Rectangle p : plataformas) {
                Rectangle hitbox = getHitbox();
                if(hitbox.intersects(p)) {
                    int posXPrevio = this.posX - this.velocidadX;
                    int piesPrevios = (this.posY + this.alto) - this.velocidadY;
                    int cabezaPrevia = this.posY - this.velocidadY;
                    
                    //aterrizaje /caminar en plataforma (se agregar una evaluación primero)
                    if(this.velocidadY >= 0 && piesPrevios <= p.y + 10) {
                        this.posY = p.y - this.alto;
                        this.velocidadY = 0;
                        this.enSuelo = true;
                        pisandoPlataforma = true;
                        aterrizar();
                        break;
                    }
                    
                    //choque cabeza techo
                    else if (this.velocidadY < 0 && cabezaPrevia >= (p.y + p.height - 10)) {
                        this.posY = p.y + p.height;
                        this.velocidadY = 0;
                        break;
                    }
                    
                    //colision izq
                    else if(this.velocidadX > 0 && (posXPrevio + this.ancho) <= p.x + 5) {
                        this.posX = p.x - this.ancho;
                    } 
                    
                    //colision der
                    else if(this.velocidadX < 0 && posXPrevio >= (p.x + p.width - 5)) {
                        this.posX = p.x + p.width;
                    }
                }
            }
        }
    
        if(plataformas != null && velocidadY >= 0) {
            for (Rectangle p : plataformas) {
                if(p.intersects(this.getHitbox())) {
                    this.posY = p.y - this.alto;
                    this.velocidadY = 0;
                    this.enSuelo = true;
                    pisandoPlataforma = true;
                    aterrizar();
                    break;
                }
            }
        }
    
        if(!pisandoPlataforma) {
            int posicionPiso = limiteSueloY - esteAlto();
            if(this.posY >= posicionPiso) {
                this.posY = posicionPiso;
                this.velocidadY = 0;
                this.enSuelo = true;
                aterrizar();
            }
            else {
                this.enSuelo = false;
            }
        }
    }
    
    public void aterrizar() {
        
    }
    
    private int esteAlto() {
        return this.alto;
    }
    
    public void recibirDanio(int cantidad) {
        this.vida -= cantidad;
        if(this.vida < 0) {
            this.vida = 0;
        }
    }
    
    public boolean estaVivo() {
        return this.vida > 0;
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

    public void setAncho(int ancho) {
        this.ancho = ancho;
    }

    public int getAlto() {
        return alto;
    }

    public void setAlto(int alto) {
        this.alto = alto;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        if(vida > vidaMax) {
            this.alto = vidaMax;
        } else if (this.vida < 0) {
            this.vida = vida;
        }
    }

    public int getVidaMax() {
        return vidaMax;
    }

    public void setVidaMax(int vidaMax) {
        this.vidaMax = vidaMax;
    }

    public int getVelocidadX() {
        return velocidadX;
    }

    public void setVelocidadX(int velocidadX) {
        this.velocidadX = velocidadX;
    }

    public int getVelocidadY() {
        return velocidadY;
    }

    public void setVelocidadY(int velocidadY) {
        this.velocidadY = velocidadY;
    }

    public boolean isEnSuelo() {
        return enSuelo;
    }

    public void setEnSuelo(boolean enSuelo) {
        this.enSuelo = enSuelo; 
    }

    public boolean isMirandoDer() {
        return mirandoDer;
    }

    public void setMirandoDer(boolean mirandoDer) {
        this.mirandoDer = mirandoDer;
    }

    public long getUltimoDisparo() {
        return ultimoDisparo;
    }

    public void setUltimoDisparo(long ultimoDisparo) {
        this.ultimoDisparo = ultimoDisparo;
    }

    public int getCooldownDisparo() {
        return cooldownDisparo;
    }

    public void setCooldownDisparo(int cooldownDisparo) {
        this.cooldownDisparo = cooldownDisparo;
    }
    
    
}
