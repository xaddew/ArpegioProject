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
        super(posX, posY, 30, 37, 3);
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
        //se removieron las restricciones para permitir la transicion entre escenas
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
        
        int origenX = isMirandoDer() ? (getPosX() + getAncho()) : (getPosX() - 12);
        int origenY = getPosY() + (getAlto() / 2) - 6;
        return new Proyectil(origenX, origenY, isMirandoDer());
    }
    
    public int getSaltosRealizados() {
        return saltosRealizados;
    }
    
    public void setSaltosRealizados(int saltosRealizados) {
        this.saltosRealizados = saltosRealizados;
    }
    
    public void reiniciar(){
        setPosX(100);
        setPosY(400);
        
        setVelocidadX(0);
        setVelocidadY(0);
        
        setVida(getVidaMax());
        setEnSuelo(false);
        setMirandoDer(true);
        
        
        setSaltosRealizados(0);
        setUltimoDisparo(0);
        
        
    }
    
    
}
