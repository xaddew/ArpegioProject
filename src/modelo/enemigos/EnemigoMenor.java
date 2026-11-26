package modelo.enemigos;

public class EnemigoMenor extends Enemigo {

    public EnemigoMenor(int posX, int posY) {
        //asigna margen de patrulla relativo a su posicion inicial
        super(posX, posY, 40, 40, 1, true, Math.max(0, posX - 150), Math.min(800, posX + 40 + 150), 10);
    }
}