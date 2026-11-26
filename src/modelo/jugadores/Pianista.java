package modelo.jugadores;

import java.awt.Rectangle;
import java.util.ArrayList;
import modelo.jugadores.IntegranteBanda;
import modelo.combate.Proyectil;

public class Pianista extends IntegranteBanda {
    
    private final int fuerzaSalto = -14;
    private int saltosRealizados;
    private final int maxSaltos = 2;
    
    private int modoInstrumento = 0;    // 0 = piano - 1 = saxo - 2 = bateria
    private final String[] nombresInstrumento = {"Pianista", "Saxofonista", "Baterista"};

    // Banderas de desbloqueo (se activan al interactuar con el bloque 10)
    private boolean saxofonDesbloqueado = false;
    private boolean bateriaDesbloqueada = false;

    public Pianista(int posX, int posY) {
        super(posX, posY, 30, 37, 3);
        this.saltosRealizados = 0;
    }
    
    @Override
    public void mover() {
        setPosX(getPosX() + getVelocidadX());
        
        if (getVelocidadX() > 0) {
            setMirandoDer(true);
        } else if (getVelocidadX() < 0) {
            setMirandoDer(false);
        }
    }

    public void saltar() {
        if (saltosRealizados < maxSaltos) {
            setVelocidadY(fuerzaSalto);      // aplicar el impulso
            setEnSuelo(false);
            saltosRealizados++;
        }
    }    
    
    @Override
    public void aterrizar() {
        this.saltosRealizados = 0;
    }

    public void desbloquearSaxofon() {
        this.saxofonDesbloqueado = true;
    }

    public void desbloquearBateria() {
        this.bateriaDesbloqueada = true;
    }

    public boolean isSaxofonDesbloqueado() {
        return saxofonDesbloqueado;
    }

    public boolean isBateriaDesbloqueada() {
        return bateriaDesbloqueada;
    }

    public boolean cambiarInstrumento() {
        int maxModos = 0; // 0 = Solo Piano por defecto

        if (bateriaDesbloqueada) {
            maxModos = 2; // Piano, Saxofón y Batería
        } else if (saxofonDesbloqueado) {
            maxModos = 1; // Piano y Saxofón
        }

        // Si solo tiene el Piano disponible, no cambia
        if (maxModos == 0) {
            return false;
        }

        // Alterna entre los modos disponibles
        this.modoInstrumento = (this.modoInstrumento + 1) % (maxModos + 1);
        return true;
    }
    
    public String getNombreIntrumentoActual() {
        return nombresInstrumento[modoInstrumento];
    }
    
    public Proyectil disparar() {
        if (!puedoDisparar()) {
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
        // Mantiene saxofonDesbloqueado y bateriaDesbloqueada para no perder las armas al morir en la misma sesión
    }
}