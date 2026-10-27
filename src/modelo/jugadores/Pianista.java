package modelo.jugadores;


public class Pianista extends IntegranteBanda {

    public Pianista(int posX, int posY) {
        super("Pianista", 3, posX, posY, true);
    }

    @Override
    public void mover() {
        this.setPosX(this.getPosX() + this.getVelocidadX());  //el set modifica la pos horizontal, se obtiene la pos y la vel las cuales si suman va a la der y si es negativa a la izq
        
        if(this.getPosX() < 0) {    //este if sirve para frenar al jugador si trata de caminar más del borde limitado de la pantalla
            this.setPosX(0);        //dado que lo frena
        }
        
        if(this.getPosX() > 800 - this.getAncho()) {    //el juego se hará en una ventana de 800px, y como el jugador es 40px
            this.setPosX(800 - this.getAncho());        //se trata de que el jugador no salga de esos limites de 800px
        }
    }
}
