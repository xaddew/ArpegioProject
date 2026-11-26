
package modelo.enemigos;

public class EnemigoMenor extends Enemigo {

    public EnemigoMenor(int posX, int posY) {
        // Velocidad reducida a 1 (antes era 2)
        super(posX, posY, 40, 40, 1, true, 50, 750, 10);
    }
      
}
