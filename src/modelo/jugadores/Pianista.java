package modelo.jugadores;

import java.awt.Rectangle;
import java.util.ArrayList;
import modelo.jugadores.IntegranteBanda;
import modelo.combate.Proyectil;


public class Pianista extends IntegranteBanda {
    

    private final int fuerzaSalto = -14;
    private int saltosRealizados;
    private final int maxSaltos = 2;

    public Pianista(int posX, int posY) {
        super(posX, posY, 30, 50, 3);
        this.saltosRealizados = 0;
    }
    
    @Override
    public void mover() {
        setPosX(getPosX() + getVelocidadX());
        
        if(getVelocidadX() > 0) {
            setMirandoDer(true);
        }
        else if (getVelocidadX() < 0) {
            setMirandoDer(false);
        }
        
        if(getPosX() < 0) {
            setPosX(0);
        }
        if(getPosX() > 800 - getAncho()) {
            setPosX(800 - getAncho());
        }
    }

    public void saltar() {
        if(saltosRealizados < maxSaltos) {
            setVelocidadY(fuerzaSalto);      //aplicar el impulso
            setEnSuelo(false);
            saltosRealizados++;
        }
    }    
    
    @Override
    public void aterrizar() {
        this.saltosRealizados = 0;
    }
    
    public Proyectil disparar() {
        if(!puedoDisparar()) {
            return null;
        }
        registrarDisparo();
        
        int origenX = isMirandoDer() ? (getPosX() + getAlto()) : (getPosX() -12);
        int origenY = getPosY() + (getAncho() / 2) - 6;
        return new Proyectil(origenX, origenY, isMirandoDer());
    }
    
    public int getSaltosRealizados() {
        return saltosRealizados;
    }
    
    public void setSaltosRealizados(int saltosRealizados) {
        this.saltosRealizados = saltosRealizados;
    }
    
}
