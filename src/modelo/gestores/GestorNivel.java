package modelo.gestores;

import java.awt.Rectangle;
import java.util.ArrayList;

public class GestorNivel {
    
    private static final int tamanioBloque = 40;
    
    public static ArrayList<Rectangle> cargarNivel1() {
        ArrayList<Rectangle> plataformas = new ArrayList<>();
        
        //PLATAFORMAS FLOTANTES
        
        //escalon inferior izquierdo
        plataformas.add(new Rectangle (80, 430, 120, 20));
        
        //escalon inferior izquierdo
        plataformas.add(new Rectangle (260, 360, 280, 25));
        
        //escalon inferior izquierdo
        plataformas.add(new Rectangle (580, 300, 140, 20));
        
        //escalon inferior izquierdo
        plataformas.add(new Rectangle (320, 210, 160, 20));
        
        return plataformas;
    }
    
    public static ArrayList<Rectangle> cargarMatriz(int[][] mapa) {
        ArrayList<Rectangle> plataformas = new ArrayList<>();
        
        for (int fila = 0; fila < mapa.length; fila++) {
            for(int columna = 0; columna < mapa[columna].length; columna++) {
                if(mapa[fila][columna] > 0) {
                    int x = columna * tamanioBloque;
                    int y = fila * tamanioBloque;
                    plataformas.add(new Rectangle(x, y, tamanioBloque, tamanioBloque));
                }
            }
        }
        return plataformas;
    }
} 
