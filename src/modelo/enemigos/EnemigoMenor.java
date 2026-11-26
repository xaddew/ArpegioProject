package modelo.enemigos;

public class EnemigoMenor extends Enemigo {

    public EnemigoMenor(int posX, int posY) {
        // Asigna un margen de patrulla relativo (150px a la izq y der de su posición inicial)
        super(posX, posY, 40, 40, 1, true, Math.max(0, posX - 150), Math.min(800, posX + 40 + 150), 10);
    }
}