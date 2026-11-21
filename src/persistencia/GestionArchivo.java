
package persistencia;
import modelo.Partida;
import modelo.jugadores.IntegranteBanda;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class GestionArchivo {
    private static final String ARCHIVO_PARTIDA = "partida.txt"; //Nombre del archivo donde se guardara todo
    private static final String SEPARADOR = ";"; //Caracter que separa 

    
    
    public boolean existePartida(){     //Metodo que indica si una partida a sido guardada
        return new File(ARCHIVO_PARTIDA).exists(); //Crea un archivo con ese nombre y consulta si ya existe
         
    }
    public void guardarPartida(Partida partida) throws IOException{ // Guarda la partida completa (datos generales + integrantes) , 
        //Reemplazando el archivo anterior
        if (partida == null){ //Si no entrego ninguna partida
            throw new IllegalArgumentException("No hay partida que guardar");  //Se avisa con un error  
        }
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO_PARTIDA))){ //Abre el archivo (se cierra solo para terminar)
            
            String nombre = partida.getJugadorNombre() == null ? "" : partida.getJugadorNombre(); //Si el nombre es null usa texto vacio
            bw.write("PARTIDA" + SEPARADOR //Escribimos la etiqueta que identifica la linea
                    + nombre + SEPARADOR
                    + partida.getPuntajeActual() + SEPARADOR
                    + partida.getCantidadVidas() + SEPARADOR
                    + partida.getAtaquemedidor() + SEPARADOR
                    + partida.getNivelSuelo());
            bw.newLine(); //Salto de linea para pasar a la siguiente
            
            for (IntegranteBanda i : partida.getIntegrantes()){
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
                bw.newLine(); //SALTO DE LINEA PARA NUEVO INTEGRANTE
            }   
            
        }
        
    }
    
    public void cargarPartida(Partida partida) throws IOException { //
        if(partida == null){ // Si no entrego ninguna partida
            throw new IllegalArgumentException("No hay partida donde cargar los datos");
            
        }
        if (!existePartida()){ //Si el archivo no existe
            throw new IOException("No hay una partida guardada"); //No hay nada que cargar
        }
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO_PARTIDA))){ //Abrimos el archivo para leer
            String linea; // Aqui se guarda cada linea leida
            int indice = 0; //Posicion del integrante dentro de la partida
            
            while ((linea = br.readLine()) != null){  //Lee linea por linea hasta que no queden mas 
                String[] p = linea.split(SEPARADOR, -1); //Separa la linea en datos por ';'  (-1 conserva los vacios)
                
                if (p[0].equals("PARTIDA") && p.length == 6){ //Linea da datos generales con 6 columnas
                    if (!p[1].trim().isEmpty()){
                        partida.setJugadorNombre(p[1]);
                    }
                    int puntaje = Integer.parseInt(p[2]); //Convierte el texto del puntaje a numero  
                    if(puntaje > 0){ //El setter no acepta 0, por eso se comprueba
                        partida.setPuntajeActual(puntaje); //Asigna el puntaje 
                    }
                    
                    partida.setCantidadVidas(Integer.parseInt(p[3])); //Asigna las vidas
                    partida.setAtaquemedidor(Double.parseDouble(p[4])); //Asigna el medidor(en decimal)
                    partida.setNivelSuelo(Integer.parseInt(p[5])); //Asigna el nivel del suelo
                    
                }else if (p[0].equals("INTEGRANTE") && p.length == 12){ //Linea de integrante con 12 columnas
                    if(indice >= partida.getIntegrantes().size()){ //Si el archivo trae mas integrantes que la partida
                        throw new IOException("El archivo tiene mas integantes que la partida"); //Es 
                    }
                   IntegranteBanda i = partida.getIntegrantes().get(indice); //Toma el integrante que corresponde por orden
                   if (!i.getClass().getSimpleName().equals(p[1])){
                       throw new IOException("El integrante" + (indice + 1)
                       + " No coincide con el tipo guardado (" + p[1] + ")");
                       
                   }
                   //Restaura los campos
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
                   
                    if (i.isEnSuelo()){
                        i.aterrizar();
                    }
                    indice++;
                    
                   
                }else if (!linea.trim().isEmpty()){
                    throw new IOException("Linea invalida en el archivo: " + linea);
                    
                }
                
            }
            
            }    catch (IllegalArgumentException e) {   // incluye NumberFormatException y los errores de los setters
                    throw new IOException("El archivo de la partida esta roto: " + e.getMessage(), e);
        }      
    }
    
}
