package modelo;

import modelo.jugadores.IntegranteBanda;
import java.util.ArrayList;
import java.util.List;

public class Partida {
    
    private List<IntegranteBanda> integrantes;
    
    private String JugadorNombre;
    private int PuntajeActual;
    private int cantidadVidas;
    private double ataquemedidor;
    private int nivelSuelo;
    private int numeroSala = 1;
    
    private int enemigosAsesinados = 0;
    private int monedasRecolectadas = 0;
    
    public Partida(int nivelSuelo) {
        this.nivelSuelo = nivelSuelo;
        this.PuntajeActual = 0;
        this.cantidadVidas = 3;
        this.ataquemedidor = 0;
        this.integrantes = new ArrayList<>();
    }

    // suma puntos y registra enemigo derrotado
    public void registrarEnemigoDerrotado(int puntos) {
        this.enemigosAsesinados++;
        sumarPuntaje(puntos);
    }

    // suma puntos y registra moneda recolectada
    public void registrarMonedaRecolectada(int puntos) {
        this.monedasRecolectadas++;
        sumarPuntaje(puntos);
    }
    
    public int getEnemigosAsesinados() { 
        return enemigosAsesinados; 
    }
    
    public int getMonedasRecolectadas() { 
        return monedasRecolectadas; 
    }

    public List<IntegranteBanda> getIntegrantes() {
        return integrantes;
    }

    public void setIntegrantes(List<IntegranteBanda> integrantes) {
        this.integrantes = integrantes;
    }

    public String getJugadorNombre() {
        return JugadorNombre;
    }
    
    public int getNumeroSala() {
        return numeroSala;
    }

    public void setNumeroSala(int numeroSala) {
        if (numeroSala >= 1) {
            this.numeroSala = numeroSala;
        }
    }
    
    //valida y asigna el nombre del jugador
    public void setJugadorNombre(String JugadorNombre) {
        if (JugadorNombre == null || JugadorNombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (JugadorNombre.contains(";")) { // ';' es el separador del archivo de guardado
            throw new IllegalArgumentException("El nombre no puede contener ';'");
        }
        if (JugadorNombre.trim().length() > 15) {
            throw new IllegalArgumentException("El nombre no puede superar 15 caracteres");
        }
        this.JugadorNombre = JugadorNombre.trim();
    }

    public int getPuntajeActual() {
        return PuntajeActual;
    }

    public void setPuntajeActual(int PuntajeActual) {
        if (PuntajeActual >= 0) {
            this.PuntajeActual = PuntajeActual;
        } else {
            throw new IllegalArgumentException("El puntaje actual no puede ser menor a cero");
        }
    }

    public int getCantidadVidas() {
        return cantidadVidas;
    }

    public void setCantidadVidas(int cantidadVidas) {
        if (cantidadVidas > 0) {
            this.cantidadVidas = cantidadVidas;
        } else {
            throw new IllegalArgumentException("Vidas invalidas");
        }
    }

    public double getAtaquemedidor() {
        return ataquemedidor;
    }

    public void setAtaquemedidor(double ataquemedidor) {
        if (ataquemedidor > 0) {
            this.ataquemedidor = ataquemedidor;
        }
    }

    public int getNivelSuelo() {
        return nivelSuelo;
    }

    public void setNivelSuelo(int nivelSuelo) {
        this.nivelSuelo = nivelSuelo;
    }

    // administra la lista de integrantes
    public void agregarIntegrante(IntegranteBanda integrante) {
        integrantes.add(integrante);
    }

    public boolean eliminarIntegrante(IntegranteBanda integrante) {
        return integrantes.remove(integrante);
    }

    //se resetea la partida
    public void reiniciar() {
        this.PuntajeActual = 0;
        this.cantidadVidas = 3;
        this.ataquemedidor = 0;
        this.enemigosAsesinados = 0;
        this.monedasRecolectadas = 0;
    }

    //suma puntos si son mayores a cero
    public void sumarPuntaje(int puntos) {
        if (puntos > 0) {
            this.PuntajeActual += puntos;
        }
    }
}