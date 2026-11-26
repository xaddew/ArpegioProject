
package persistencia;

import persistencia.RegistroRanking;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestionRanking {
    private static final String RUTA_ARCHIVO = "assets/ranking.csv";

    // Agrega un nuevo registro al final del archivo permanente
    public static void guardarRegistro(RegistroRanking registro) {
        File folder = new File("assets");
        if (!folder.exists()) folder.mkdirs();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RUTA_ARCHIVO, true))) {
            writer.write(registro.aCSV());
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error al guardar en el ranking: " + e.getMessage());
        }
    }

    // Lee todos los registros históricos del archivo
    public static List<RegistroRanking> cargarRanking() {
        List<RegistroRanking> lista = new ArrayList<>();
        File archivo = new File(RUTA_ARCHIVO);

        if (!archivo.exists()) return lista;

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    RegistroRanking reg = RegistroRanking.desdeCSV(linea.trim());
                    if (reg != null) lista.add(reg);
                }
            }
        } catch (IOException e) {
            System.err.println("Error al cargar el ranking: " + e.getMessage());
        }
        return lista;
    }
}