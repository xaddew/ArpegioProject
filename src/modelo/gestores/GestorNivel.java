package modelo.gestores;

import java.awt.Rectangle;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class GestorNivel {
    
    private static final int tamanioBloque = 40;
    private static final int columnasFila = 20;
    
    public static ArrayList<Rectangle> cargarNivel(String rutaArchivo) {
        ArrayList<Rectangle> plataformas = new ArrayList<>();
        File archivo = new File(rutaArchivo);
        
        System.out.println("Buscando archivo en: " + archivo.getAbsolutePath());
        
        if(!archivo.exists()) {
            System.err.println("El archivo no existe en esta ruta.");
            return plataformas;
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
                    
                    if(tipo == 1) {
                        int posX = columnas * tamanioBloque;
                        int posY = fila * tamanioBloque;
                        System.out.println("Plataforma " + plataformas.size() + " en X: " + posX + ", Y: " + posY);
                        plataformas.add(new Rectangle(posX, posY, tamanioBloque, tamanioBloque));
                    }
                }
                fila++;
            }
            
        }catch (IOException | NumberFormatException e) {
            System.err.println("Error al cargar el nivel: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("Plataformas cargadas con éxito: " + plataformas.size());
        return plataformas;
        
    }
    
    public static ArrayList<Rectangle> cargarNivel1() {
        return cargarNivel("sala1.csv");
    }
} 
