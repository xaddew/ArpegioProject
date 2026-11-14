package modelo.jugadores;

import modelo.combate.Proyectil;


public class Pianista extends IntegranteBanda {
    
    private int direccion = 1;
    private int cooldownDisparo = 0;
    
    //doble salto
    private int velocidadY = 0;
    private final int gravedad = 1;     //fuerza de caida
    private final int fuerzaSalto = -13; //impulso vertical por salto
    private boolean enSuelo = false;
    
    private int saltosRelizados = 0;    //contador de saltos acumulados
    private final int maxSaltos = 2;    //dobles saltos

    public Pianista(int posX, int posY) {
        super("Pianista", 3, posX, posY, true);
    }

    public boolean isEnSuelo() {
        return enSuelo;
    }
    
    public int getVelocidadY() {
        return velocidadY;
    }

    public void setVelocidadY(int velocidadY) {
        this.velocidadY = velocidadY;
    }

    public int getSaltosRelizados() {
        return saltosRelizados;
    }
    
    public void aplicarGravedad(int limiteSueloY) {
        this.velocidadY += gravedad;
        this.setPosY(this.getPosY() + this.velocidadY);
        
        int posicionPiso = limiteSueloY - this.getAlto();
        
        if(this.getPosY() >= posicionPiso) {
            this.setPosY(posicionPiso);
            this.velocidadY = 0;
            this.enSuelo = true;
            this.saltosRelizados = 0;
        }
        else {
            this.enSuelo = false;
        }
    }
    
    public void saltar() {
        if(this.saltosRelizados < maxSaltos) {
            this.velocidadY = fuerzaSalto;      //aplicar el impulso
            this.saltosRelizados++;
            this.enSuelo = false;
        }
    }
    
    public void cooldownDisparo () {
        if(this.cooldownDisparo > 0) {
            this.cooldownDisparo--;
        }
    }

    @Override
    public void mover() {
        
        if(this.getVelocidadX() > 0) {  //if solamente para determinar el cambio de dirección
            this.direccion = 1;
        } else if (this.getVelocidadX() < 0) {
            this.direccion = -1;
        }
        
        this.setPosX(this.getPosX() + this.getVelocidadX());  //el set modifica la pos horizontal, se obtiene la pos y la vel las cuales si suman va a la der y si es negativa a la izq
        
        if(this.getPosX() < 0) {    //este if sirve para frenar al jugador si trata de caminar más del borde limitado de la pantalla
            this.setPosX(0);        //dado que lo frena
        }
        
        if(this.getPosX() > 800 - this.getAncho()) {    //el juego se hará en una ventana de 800px, y como el jugador es 40px
            this.setPosX(800 - this.getAncho());        //se trata de que el jugador no salga de esos limites de 800px
        }
    }
    
    public Proyectil disparar() {
        
        if(this.cooldownDisparo > 0) {
            return null;
        }
        
        int origenX;
        int origenY = this.getPosY() + (this.getAncho() / 2) - 4;   //esto calcula la mitad de la altura para que la bala salga del centro del personaje
        int velocidadProyectilX;

        if(this.direccion >= 0) {   //si mira a la derecha, la bala sale a la der del jugador
            origenX = this.getPosX() + this.getAlto();
            velocidadProyectilX = 10;
        }
        else {                      
            origenX = this.getPosX() - 16;
            velocidadProyectilX = -10;
        }
        
        this.cooldownDisparo = 10;
        return new Proyectil(origenX, origenY, 16, 8, velocidadProyectilX, 0, 1, "NotaMusical"); //aqui retornamos el proyectil recien creado
    }
    
    
}
