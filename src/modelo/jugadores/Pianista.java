package modelo.jugadores;


public class Pianista extends IntegranteBanda {

    public Pianista(int posX, int posY) {
        super("Pianista", 3, posX, posY, true);
    }

    @Override
    public void mover() {
        this.setPosX(this.getPosX() + this.getPosY());
        
        if(this.getPosX() < 0) {
            this.setPosX(0);
        }
        
        if(this.getPosX() > 800 - this.getAncho()) {
            this.setPosX(800 - this.getAncho());
        }
    }
    

    
    
}
