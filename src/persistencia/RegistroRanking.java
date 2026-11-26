package persistencia;

public class RegistroRanking {
    private String nombre;
    private int vidas;
    private int monedas;
    private int tiempoSegundos;
    private int enemigosAsesinados;
    private int puntajeTotal;

    public RegistroRanking(String nombre, int vidas, int monedas, int tiempoSegundos, int enemigosAsesinados, int puntajeTotal) {
        this.nombre = nombre;
        this.vidas = vidas;
        this.monedas = monedas;
        this.tiempoSegundos = tiempoSegundos;
        this.enemigosAsesinados = enemigosAsesinados;
        this.puntajeTotal = puntajeTotal;
    }

    public String getNombre() { 
        return nombre; 
    }

    public int getVidas() { 
        return vidas; 
    }

    public int getMonedas() { 
        return monedas; 
    }

    public int getTiempoSegundos() { 
        return tiempoSegundos; 
    }

    public int getEnemigosAsesinados() { 
        return enemigosAsesinados; 
    }

    public int getPuntajeTotal() { 
        return puntajeTotal; 
    }

    // convierte el tiempo en segundos a formato mm:ss
    public String getTiempoFormateado() {
        int min = tiempoSegundos / 60;
        int seg = tiempoSegundos % 60;
        return String.format("%02d:%02d", min, seg);
    }

    // convierte el registro a formato csv para guardar
    public String aCSV() {
        return nombre + ";" + vidas + ";" + monedas + ";" + tiempoSegundos + ";" + enemigosAsesinados + ";" + puntajeTotal;
    }

    // parsea una linea del csv a un objeto RegistroRanking
    public static RegistroRanking desdeCSV(String linea) {
        String[] datos = linea.split(";");
        if (datos.length < 6) {
            return null;
        }
        return new RegistroRanking(
            datos[0],
            Integer.parseInt(datos[1]),
            Integer.parseInt(datos[2]),
            Integer.parseInt(datos[3]),
            Integer.parseInt(datos[4]),
            Integer.parseInt(datos[5])
        );
    }
}