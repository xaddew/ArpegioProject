package modelo.jugadores;

import java.awt.Rectangle;
import java.util.ArrayList;
import modelo.jugadores.IntegranteBanda;
import modelo.combate.Proyectil;


public class Pianista extends IntegranteBanda {
    

    private final int fuerzaSalto = -14;
    private int saltosRealizados;
    private final int maxSaltos = 2;
    
    private int modoInstrumento = 0;    //0 = piano - 1 = saxo - 2 = bateria
    private final String[] nombresInstrumento = {"Pianista","Saxofonista","Baterista"};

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
    
    public boolean cambiarInstrumento(int numeroSala) {
       int maxModoDisponible = 0; // Por defecto solo Piano (Sala 1 a 11)

       if (numeroSala >= 23) {
           maxModoDisponible = 2; // Piano, Saxofón y Batería (Sala 23 en adelante)
       } else if (numeroSala >= 12) {
           maxModoDisponible = 1; // Piano y Saxofón (Sala 12 a 22)
       }

       // Si no ha desbloqueado más armas, se queda en Piano
       if (maxModoDisponible == 0) {
           return false;
       }

       // Alternar solo entre los instrumentos desbloqueados hasta el momento
       this.modoInstrumento = (this.modoInstrumento + 1) % (maxModoDisponible + 1);
       return true;
   }
    
    public String getNombreIntrumentoActual() {
        return nombresInstrumento[modoInstrumento];
    }
    
    public Proyectil disparar() {
        if(!puedoDisparar()) {
            return null;
        }
        registrarDisparo();
        
        int origenX = isMirandoDer() ? (getPosX() + getAncho()) : (getPosX() - 12);
        int origenY = getPosY() + (getAlto() / 2) - 6;
        return new Proyectil(origenX, origenY, isMirandoDer(), modoInstrumento);
    }
    
    public int getSaltosRealizados() {
        return saltosRealizados;
    }
    
    public void setSaltosRealizados(int saltosRealizados) {
        this.saltosRealizados = saltosRealizados;
    }
    
    public void reiniciar() {
        setPosX(100);
        setPosY(400);
        
        setVelocidadX(0);
        setVelocidadY(0);
        
        setVida(getVidaMax());
        setEnSuelo(false);
        setMirandoDer(true);
        
        
        setSaltosRealizados(0);
        setUltimoDisparo(0);
        
        this.modoInstrumento = 0;
    }
    
    
}
