package modelo.gestores;

import java.awt.Point;
import java.awt.Rectangle;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import modelo.escenario.Palanca;
import modelo.escenario.PlataformaMovil;

public class GestorNivel {
    
    public static class ContenidoNivel {
        public ArrayList<Rectangle> plataformas = new ArrayList<>();
        public ArrayList<Rectangle> bloquesDanio = new ArrayList<>();
        public ArrayList<Rectangle> bloquesMuerte = new ArrayList<>();
        public ArrayList<Point> spawnsEnemigos = new ArrayList<>();
        public ArrayList<Rectangle> monedas = new ArrayList<>();
        public ArrayList<PlataformaMovil> plataformasMoviles = new ArrayList<>();
        public ArrayList<Palanca> palancas = new ArrayList<>();
        public ArrayList<Rectangle> puertas = new ArrayList<>();
        public ArrayList<Rectangle> bloquesDesbloqueo = new ArrayList<>();
    }
    
    public static ContenidoNivel cargarNivel(String rutaArchivo) {
        ContenidoNivel nivel = new ContenidoNivel();
        int tamanioBloque = 40;
        
        File archivo = new File(rutaArchivo);
        System.out.println("Buscando archivo en: " + archivo.getAbsolutePath());
        
        if(!archivo.exists()) {
            System.err.println("El archivo no existe en esta ruta.");
            return nivel;
        }
        
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int fila = 0;
            
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if(linea.isEmpty()) {
                    continue;
                }
                
                String[] valores = linea.split("[,\\s]+");
                
                for(int columnas = 0; columnas < valores.length; columnas++) {
                    int tipo = Integer.parseInt(valores[columnas]);
                    int posX = columnas * tamanioBloque;
                    int posY = fila * tamanioBloque;
                    
                    
                    if(tipo == 1) { //plataforma sólida
                        nivel.plataformas.add(new Rectangle(posX, posY, tamanioBloque, tamanioBloque));
                    }
                    
                    else if(tipo == 2) {    //danio
                        nivel.bloquesDanio.add(new Rectangle(posX, posY, tamanioBloque, tamanioBloque));
                    }
                    
                    else if(tipo == 3) {    //muerte
                        nivel.bloquesMuerte.add(new Rectangle(posX, posY, tamanioBloque, tamanioBloque));
                    }
                    
                    else if(tipo == 4) {    //enemigoSpawn
                        nivel.spawnsEnemigos.add(new Point(posX, posY));
                    }
                    
                    else if (tipo == 5) {
                        int tamMoneda = 16;
                        int offsetX = (tamanioBloque - tamMoneda) / 2; // Centrado horizontal
                        int offsetY = (tamanioBloque - tamMoneda) / 2; // Centrado vertical
                        nivel.monedas.add(new Rectangle(posX + offsetX, posY + offsetY, tamMoneda, tamMoneda));
                    }
                    else if (tipo == 6) {
                        int tamPalanca = 30;
                        int offsetX = (tamanioBloque - tamPalanca) / 2;
                        int offsetY = tamanioBloque - tamPalanca;
                        nivel.palancas.add(new Palanca(posX + offsetX, posY + offsetY, tamPalanca, tamPalanca));
                    }
                    
                    else if (tipo == 7 || tipo == 8) {

                        nivel.plataformasMoviles.add(new PlataformaMovil(posX, posY, 80, 20, tipo, 120));
                    }
                    else if (tipo == 9) {
                        // Puerta o barrera sólida de 40x40
                        nivel.puertas.add(new Rectangle(posX, posY, tamanioBloque, tamanioBloque));
                    }
                    
                    else if (tipo == 10) {
                        // Bloque Switch/Reliquia de Desbloqueo (40x40)
                        nivel.bloquesDesbloqueo.add(new Rectangle(posX, posY, tamanioBloque, tamanioBloque));
                    }
                }
                fila++;
            }
            
        }catch (IOException | NumberFormatException e) {
            System.err.println("Error al cargar el nivel: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("Nivel cargado -> Plataformas: " + nivel.plataformas.size()
                          +" | Danio " + nivel.bloquesDanio.size()
                          +" | Muerte: " + nivel.bloquesMuerte.size());
        return nivel;
        
    }
} 
