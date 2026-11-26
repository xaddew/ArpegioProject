package persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import modelo.Partida;
import modelo.jugadores.IntegranteBanda;

public class GestionArchivo {
    private static final String ARCHIVO_PARTIDA = "partida.txt";
    private static final String SEPARADOR = ";";

    // verifica si existe el archivo de partida guardada
    public boolean existePartida() {
        return new File(ARCHIVO_PARTIDA).exists();
    }

    // guarda el estado de la partida y sus integrantes en el archivo
    public void guardarPartida(Partida partida) throws IOException {
        if (partida == null) {
            throw new IllegalArgumentException("No hay partida que guardar");
        }
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO_PARTIDA))) {
            String nombre = partida.getJugadorNombre() == null ? "" : partida.getJugadorNombre();
            
            // guarda datos generales de la partida
            bw.write("PARTIDA" + SEPARADOR
                    + nombre + SEPARADOR
                    + partida.getPuntajeActual() + SEPARADOR
                    + partida.getCantidadVidas() + SEPARADOR
                    + partida.getAtaquemedidor() + SEPARADOR
                    + partida.getNivelSuelo() + SEPARADOR
                    + partida.getNumeroSala());
            bw.newLine();
            
            // guarda los datos de cada integrante
            for (IntegranteBanda i : partida.getIntegrantes()) {
                bw.write("INTEGRANTE" + SEPARADOR
                        + i.getClass().getSimpleName() + SEPARADOR
                        + i.getPosX() + SEPARADOR
                        + i.getPosY() + SEPARADOR
                        + i.getAncho() + SEPARADOR
                        + i.getAlto() + SEPARADOR
                        + i.getVida() + SEPARADOR
                        + i.getVidaMax() + SEPARADOR
                        + i.getVelocidadX() + SEPARADOR
                        + i.getVelocidadY() + SEPARADOR
                        + i.isEnSuelo() + SEPARADOR
                        + i.isMirandoDer());
                bw.newLine();
            }
        }
    }
    // lee el archivo de partida y restaura su estado e integrantes
    public void cargarPartida(Partida partida) throws IOException { 
        if (partida == null) { 
            throw new IllegalArgumentException("No hay partida donde cargar los datos");
        }
        if (!existePartida()) { 
            throw new IOException("No hay una partida guardada");
        }
        
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO_PARTIDA))) { 
            String linea; 
            int indice = 0; 
            
            while ((linea = br.readLine()) != null) {  
                String[] p = linea.split(SEPARADOR, -1); 
                
                // cargar datos generales de la partida
                if (p[0].equals("PARTIDA") && p.length >= 6) { 
                    if (!p[1].trim().isEmpty()) {
                        partida.setJugadorNombre(p[1]);
                    }
                    int puntaje = Integer.parseInt(p[2]);  
                    if (puntaje >= 0) { 
                        partida.setPuntajeActual(puntaje); 
                    }
                    
                    partida.setCantidadVidas(Integer.parseInt(p[3])); 
                    partida.setAtaquemedidor(Double.parseDouble(p[4])); 
                    partida.setNivelSuelo(Integer.parseInt(p[5])); 
                    
                    // cargar el numero de sala si existe
                    if (p.length >= 7 && !p[6].trim().isEmpty()) {
                        partida.setNumeroSala(Integer.parseInt(p[6]));
                    }
                    
                } else if (p[0].equals("INTEGRANTE") && p.length == 12) { 
                    if (indice >= partida.getIntegrantes().size()) { 
                        throw new IOException("El archivo tiene mas integrantes que la partida"); 
                    }
                    IntegranteBanda i = partida.getIntegrantes().get(indice); 
                    if (!i.getClass().getSimpleName().equals(p[1])) {
                        throw new IOException("El integrante " + (indice + 1)
                                + " no coincide con el tipo guardado (" + p[1] + ")");
                    }
                    
                    // restaurar posicion y estado del integrante
                    i.setPosX(Integer.parseInt(p[2]));
                    i.setPosY(Integer.parseInt(p[3]));
                    i.setAncho(Integer.parseInt(p[4]));
                    i.setAlto(Integer.parseInt(p[5]));
                    i.setVidaMax(Integer.parseInt(p[7]));
                    i.setVida(Integer.parseInt(p[6]));
                    i.setVelocidadX(Integer.parseInt(p[8]));
                    i.setVelocidadY(Integer.parseInt(p[9]));
                    i.setEnSuelo(Boolean.parseBoolean(p[10]));
                    i.setMirandoDer(Boolean.parseBoolean(p[11]));
                   
                    if (i.isEnSuelo()) {
                        i.aterrizar();
                    }
                    indice++;
                    
                } else if (!linea.trim().isEmpty()) {
                    throw new IOException("Linea invalida en el archivo: " + linea);
                }
            }
        } catch (IllegalArgumentException e) {   
            throw new IOException("El archivo de la partida esta roto: " + e.getMessage(), e);
        }      
    }
}