package modelo.jugadores;

import modelo.combate.Proyectil;


public class Pianista extends IntegranteBanda {
    
    private int direccion = 1;

    public Pianista(int posX, int posY) {
        super("Pianista", 3, posX, posY, true);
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
        int origenX;
        int origenY = this.getPosY() + (this.getAncho() / 2) - 4;   //esto calcula la mitad de la altura para que la bala salga del centro del personaje
        int velocidadProyectilX;
        
        if(this.direccion >= 0) {   //si mira a la derecha, la bala sale a la der del jugador
            origenX = this.getPosX() + this.getAlto();
            velocidadProyectilX = 12;
        }
        else {                      
            origenX = this.getPosX() - 20;
            velocidadProyectilX = -12;
        }
        return new Proyectil(origenX, origenY, 20, 8, velocidadProyectilX, 0, 1, "NotaMusical"); //aqui retornamos el proyectil recien creado
       
    }
}
