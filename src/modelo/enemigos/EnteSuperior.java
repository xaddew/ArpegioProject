package modelo.enemigos;

public class EnteSuperior extends Enemigo {

    private long ultimoDisparo = 0;
    private int cooldownDisparo = 2000;
    
    //0 = piano, 1 = saxofon, 2 = bateria, -1 = sin escudo
    private int escudoActivo = 0; 
    private int ultimoEscudoSuperado = -1;

    public EnteSuperior(int posX, int posY) {
        super(posX, posY, 80, 80, 1, true, Math.max(0, posX - 200), Math.min(800, posX + 80 + 200), 80);
    }

    //comprueba si transcurrio el cooldown de disparo
    public boolean puedoDisparar() {
        long actual = System.currentTimeMillis();
        if (actual - ultimoDisparo >= cooldownDisparo) {
            ultimoDisparo = actual;
            return true;
        }
        return false;
    }

    public boolean tieneEscudo() {
        return escudoActivo != -1;
    }

    public int getEscudoActivo() {
        return escudoActivo;
    }

    //rompe el escudo activo del jefe
    public void romperEscudo() {
        this.ultimoEscudoSuperado = this.escudoActivo;
        this.escudoActivo = -1;
    }

    //activa nuevos escudos segun la vida restante
    public void verificarNuevosEscudos() {
        if (escudoActivo != -1) {
            return;
        }

        double porcentajeVida = (double) getVida() / getVidaMax();

        if (porcentajeVida <= 0.75 && ultimoEscudoSuperado < 1) {
            escudoActivo = 1; //activa escudo de saxofon al 75% de vida
        } else if (porcentajeVida <= 0.50 && ultimoEscudoSuperado < 2) {
            escudoActivo = 2; //activa escudo de bateria al 50% de vida
        }
    }

    //retorna el nombre del escudo equipado
    public String getNombreEscudoActual() {
        switch (escudoActivo) {
            case 0: return "Piano";
            case 1: return "Saxofón";
            case 2: return "Batería";
            default: return "Ninguno";
        }
    }
}