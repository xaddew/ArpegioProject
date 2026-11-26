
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
    
    
    
    
    public Partida(int nivelSuelo){
        this.nivelSuelo = nivelSuelo;
        this.PuntajeActual = 0;
        this.cantidadVidas = 3;
        this.ataquemedidor = 0;
        this.integrantes = new ArrayList<>();
        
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
    
    public void setJugadorNombre(String JugadorNombre) {
         if (JugadorNombre == null || JugadorNombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (JugadorNombre.contains(";")) {      // ';' es el separador del archivo de guardado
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
          if(PuntajeActual >= 0){                 // antes: > 0, rechazaba el 0
            this.PuntajeActual = PuntajeActual;
        }else{
            throw new IllegalArgumentException("El puntaje actual no puede ser menor a cero");
        }
        
    }

    public int getCantidadVidas() {
        return cantidadVidas;
    }

    public void setCantidadVidas(int cantidadVidas) {
        if(cantidadVidas > 0){
             this.cantidadVidas = cantidadVidas;
        }else{
            throw new IllegalArgumentException("");
            
        }
       
    }

    public double getAtaquemedidor() {
        return ataquemedidor;
    }

    public void setAtaquemedidor(double ataquemedidor) {
        if(ataquemedidor > 0){
            this.ataquemedidor = ataquemedidor;
        }
        
    }

    public int getNivelSuelo() {
        return nivelSuelo;
    }

    public void setNivelSuelo(int nivelSuelo) {
        this.nivelSuelo = nivelSuelo;
    }
    //METODO PARA ADMINISTRAR LA LISTA
    
    public void agregarIntegrante(IntegranteBanda integrante){
        integrantes.add(integrante);
        
    }
    public boolean eliminarIntegrante(IntegranteBanda integrante) {
        return integrantes.remove(integrante);
    }
    
    public void reiniciar(){
        this.PuntajeActual = 0;
        this.cantidadVidas = 3;
        this.ataquemedidor = 0;
    }
    
    public void sumarPuntaje(int puntos) {
        if (puntos > 0) {
            this.PuntajeActual += puntos;
        }
    }
}