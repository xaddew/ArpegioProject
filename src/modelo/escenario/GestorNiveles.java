package modelo.escenario;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class GestorNiveles {

    //lee el archivo csv y carga los bloques de la sala
    public static ArrayList<Bloque> cargarSala(String rutaArchivo) {
        ArrayList<Bloque> bloques = new ArrayList<>();
        
        try {
            File archivo = new File(rutaArchivo);
            Scanner scanner = new Scanner(archivo);
            int fila = 0;
            
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine();
                
                //ignora lineas vacias o comentarios
                if (linea.trim().isEmpty() || linea.startsWith("/*") || linea.startsWith("*")) {
                    continue;
                }
                
                String[] valores = linea.split(",");
                for (int col = 0; col < valores.length; col++) {
                    int tipo = Integer.parseInt(valores[col].trim());
                    
                    //si hay un bloque lo agrega en la coordenada correspondiente
                    if (tipo > 0) {
                        int posX = col * 40;
                        int posY = fila * 40;
                        bloques.add(new Bloque(posX, posY, 40, 40, tipo));
                    }
                }
                fila++;
            }
            scanner.close();
        } catch (Exception e) {
            System.out.println("Error al cargar la sala " + e.getMessage());
        }
        return bloques;
    }
}