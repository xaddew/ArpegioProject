package vista;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;         //componentes graficos
import java.awt.Rectangle;
import java.util.ArrayList;
import javax.swing.JPanel;          //trae el componente de interfaz grafica
import modelo.combate.Proyectil;
import modelo.jugadores.Pianista;
import modelo.enemigos.Enemigo;
import modelo.escenario.Palanca;
import modelo.escenario.PlataformaMovil;


public class NivelPanel extends JPanel {
    
    private Pianista pianista;
    private ArrayList<Proyectil> proyectiles = new ArrayList<>();
    private ArrayList<Rectangle> plataformas = new ArrayList<>();
    private ArrayList<Rectangle> bloquesDanio = new ArrayList<>();
    private ArrayList<Rectangle> bloquesMuerte = new ArrayList<>();
    private ArrayList<Enemigo> enemigos = new ArrayList<>();
    private ArrayList<Rectangle> monedas = new ArrayList<>();
    private ArrayList<PlataformaMovil> plataformasMoviles = new ArrayList<>();
    private ArrayList<Palanca> palancas = new ArrayList<>();
    private ArrayList<Rectangle> puertas = new ArrayList<>();
    private ArrayList<Rectangle> companeros = new ArrayList<>();
    private ArrayList<Rectangle> bloquesDesbloqueo = new ArrayList<>();


    
    private final int anchoPanel = 800;
    private final int altoPanel = 600;
    private final int sueloY = 520;
    private int numeroSala = 1;
    
    private int puntaje = 0;
    private String mensajeFlotante = null;
    private int contadorMensajeFlotante = 0;
    
    public void mostrarMensajeFlotante(String mensaje) {
        this.mensajeFlotante = mensaje;
        this.contadorMensajeFlotante = 120; // Permanece ~2 segundos en pantalla (120 ticks)
    }
    
    
    public NivelPanel(Pianista pianista, ArrayList<Rectangle> plataformas, ArrayList<Proyectil> proyectiles) {
        this.pianista = pianista;
        this.plataformas = plataformas;
        this.proyectiles = proyectiles;
        setPreferredSize(new Dimension(anchoPanel, altoPanel));
    }
    
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        //fondo
        g2d.setColor(new Color(25, 25, 45));
        g2d.fillRect(0, 0, getWidth(), getHeight());
        
        //plataformas
        if(plataformas != null) {
            for(Rectangle p : plataformas) {
                g2d.setColor(new Color(190, 140, 40));
                g2d.fillRect(p.x, p.y, p.width, p.height);
                
                g2d.setColor(new Color(240, 190, 80));
                g2d.fillRect(p.x, p.y, p.width, 4);
                
                g2d.setColor(new Color(90, 60, 15));
                g2d.drawRect(p.x, p.y, p.width, p.height);
            }
        }
        
        //bloqueDanio
        if(bloquesDanio != null) {
            for(Rectangle p : bloquesDanio) {
                g2d.setColor(new Color(220, 60, 40));
                g2d.fillRect(p.x, p.y, p.width, p.height);
                
                g2d.setColor(new Color(255, 130, 110));
                g2d.fillRect(p.x, p.y, p.width, 4);
                
                g2d.setColor(new Color(120, 20, 10));
                g2d.drawRect(p.x, p.y, p.width, p.height);
            }
        }
     
        //bloqueMuerte
        if(bloquesMuerte != null) {
            for(Rectangle p : bloquesMuerte) {
                g2d.setColor(new Color(90, 15, 25, 80));
                g2d.fillRect(p.x, p.y, p.width, p.height);
                
                g2d.setColor(new Color(160, 30, 45, 120));
                g2d.fillRect(p.x, p.y, p.width, p.height);

            }
        }
        
        // Dibujar Monedas (Círculos dorados)
        if (monedas != null) {
            for (Rectangle m : monedas) {
                g2d.setColor(new Color(255, 215, 0)); // Dorado
                g2d.fillOval(m.x, m.y, m.width, m.height);

                g2d.setColor(new Color(218, 165, 32)); // Borde dorado oscuro
                g2d.drawOval(m.x, m.y, m.width, m.height);
            }
        }
        
        //proyectiles
        if(proyectiles != null) {
            for(Proyectil p : proyectiles) {
                if(p.isActivo()) {
                    g2d.setColor(p.getColor());
                    g2d.fillOval(p.getPosX(), p.getPosY(), p.getAncho(), p.getAlto());
                    g2d.setColor(Color.WHITE);
                    g2d.drawOval(p.getPosX(), p.getPosY(), p.getAncho(), p.getAlto());
                }
            }
        }
        
        //pianista
        if(pianista != null && pianista.estaVivo()) {
            boolean dibujable = true;
            
            if(pianista.esInvulnerable()) {
                dibujable = (System.currentTimeMillis() / 100) % 2 == 0;
            }
            
            if(dibujable) {
                g2d.setColor(new Color(40, 130, 230));
                g2d.fillRect(pianista.getPosX(), pianista.getPosY(), pianista.getAncho(), pianista.getAlto());
            
                g2d.setColor(new Color(15, 60, 130));
                g2d.fillRect(pianista.getPosX(), pianista.getPosY(), pianista.getAncho(), pianista.getAlto());
            
                g2d.setColor(Color.WHITE);
                int ojoX = pianista.isMirandoDer() ? (pianista.getPosX() + pianista.getAncho() - 8) : (pianista.getPosX() + 3);
                g2d.fillRect(ojoX, pianista.getPosY() + 8, 5, 5);
            }
        }
        dibujarHUD(g2d);
        
        for (Enemigo e : enemigos) {
            if (e.estaVivo()) {
                g2d.setColor(Color.RED);
                g2d.fillRect(
                    e.getPosX(),
                    e.getPosY(),
                    e.getAncho(),
                    e.getAlto()
                );
                // Barra de vida
                int anchoBarra = e.getAncho();
                int vidaActual = e.getVida();
                int vidaMaxima = e.getVidaMax();

                int anchoVida = (anchoBarra * vidaActual) / vidaMaxima;

                g2d.setColor(Color.BLACK);
                g2d.fillRect(e.getPosX(), e.getPosY() - 10, anchoBarra, 5);

                g2d.setColor(Color.GREEN);
                g2d.fillRect(e.getPosX(), e.getPosY() - 10, anchoVida, 5);
            }
        }
        
        // Dibujar Plataformas Móviles
        if (plataformasMoviles != null) {
            for (PlataformaMovil pm : plataformasMoviles) {
                // Cuerpo verde metálico
                g2d.setColor(new Color(40, 180, 120));
                g2d.fillRect(pm.getPosX(), pm.getPosY(), pm.getAncho(), pm.getAlto());

                // Brillo superior
                g2d.setColor(new Color(120, 240, 180));
                g2d.fillRect(pm.getPosX(), pm.getPosY(), pm.getAncho(), 4);

                // Borde oscuro
                g2d.setColor(new Color(15, 80, 50));
                g2d.drawRect(pm.getPosX(), pm.getPosY(), pm.getAncho(), pm.getAlto());
            }
        }
        //palancas
        if (palancas != null) {
            for (Palanca p : palancas) {
                int px = p.getPosX();
                int py = p.getPosY();

                // 1. Base fija de la palanca (Gris metálico)
                g2d.setColor(new Color(80, 80, 95));
                g2d.fillRect(px + 4, py + 22, 22, 8);
                g2d.setColor(Color.WHITE);
                g2d.drawRect(px + 4, py + 22, 22, 8);

                // 2. Palanca inclinada y Esfera indicadora según estado
                if (p.estaActivada()) {
                    // Estado ACTIVADA: Inclinada hacia la derecha (Verde)
                    g2d.setColor(new Color(200, 200, 200));
                    g2d.drawLine(px + 15, py + 22, px + 24, py + 8);

                    // Esfera verde brillante
                    g2d.setColor(new Color(50, 220, 100));
                    g2d.fillOval(px + 20, py + 4, 10, 10);
                    g2d.setColor(Color.WHITE);
                    g2d.drawOval(px + 20, py + 4, 10, 10);
                } else {
                    // Estado DESACTIVADA: Inclinada hacia la izquierda (Roja)
                    g2d.setColor(new Color(200, 200, 200));
                    g2d.drawLine(px + 15, py + 22, px + 6, py + 8);

                    // Esfera roja brillante
                    g2d.setColor(new Color(230, 50, 50));
                    g2d.fillOval(px + 2, py + 4, 10, 10);
                    g2d.setColor(Color.WHITE);
                    g2d.drawOval(px + 2, py + 4, 10, 10);
                }
            }
        }
        // Dibujar Puertas / Barreras (ID 9)
        if (puertas != null) {
            boolean palancaActiva = false;
            if (palancas != null) {
                for (Palanca p : palancas) {
                    if (p.estaActivada()) {
                        palancaActiva = true;
                        break;
                    }
                }
            }

            for (Rectangle puerta : puertas) {
                if (!palancaActiva) {
                    // PUERTA CERRADA (Bloque sólido de madera/hierro con candado)
                    g2d.setColor(new Color(110, 60, 30)); // Madera oscura
                    g2d.fillRect(puerta.x, puerta.y, puerta.width, puerta.height);

                    g2d.setColor(new Color(70, 35, 15));
                    g2d.drawRect(puerta.x, puerta.y, puerta.width, puerta.height);

                    // Cerrojo metálico
                    g2d.setColor(new Color(220, 180, 50));
                    g2d.fillOval(puerta.x + 14, puerta.y + 12, 12, 12);
                    g2d.setColor(Color.BLACK);
                    g2d.fillRect(puerta.x + 18, puerta.y + 20, 4, 8);
                } else {
                    // PUERTA ABIERTA (Semi-transparente indicando paso libre)
                    g2d.setColor(new Color(110, 60, 30, 60));
                    g2d.fillRect(puerta.x, puerta.y, puerta.width, puerta.height);

                    g2d.setColor(new Color(50, 220, 100, 150)); // Borde verde de paso libre
                    g2d.drawRect(puerta.x, puerta.y, puerta.width, puerta.height);
                }
            }
        }
        // Dibujar Compañeros (ID 10)
        if (bloquesDesbloqueo != null) {
            for (Rectangle b : bloquesDesbloqueo) {
                // Base metálica/dorada
                g2d.setColor(new Color(240, 190, 60));
                g2d.fillRect(b.x + 5, b.y + 25, 30, 15);

                // Orbe cyan brillante central
                g2d.setColor(Color.CYAN);
                g2d.fillOval(b.x + 10, b.y + 5, 20, 20);
                g2d.setColor(Color.WHITE);
                g2d.drawOval(b.x + 10, b.y + 5, 20, 20);
            }
        }
    }

    public void setEnemigos(ArrayList<Enemigo> enemigos) {
        this.enemigos = enemigos;
    }
    
    public void setMonedas(ArrayList<Rectangle> monedas) {
        this.monedas = monedas;
    }
    
    private void dibujarHUD(Graphics2D g2d) {
        if(pianista == null) {
            return;
        }
            
        //dibujos de hud
        dibujarMensajeFlotante(g2d);
        dibujarPuntaje(g2d); // Esquina Superior Izquierda (Puntos)
        dibujarTiempo(g2d);  // Esquina Superior Derecha (Cronómetro)
        dibujarVidas(g2d);   // Esquina Inferior Izquierda (Vidas)
        dibujarArma(g2d);    // Abajo Derecha (Modo de Instrumento [Q])

    }
    
    private void dibujarPuntaje(Graphics2D g2d) {
        int x = 540;
        int y = 15;
        int ancho = 150;
        int alto = 42;

        //Fondo contenedor oscuro semitransparente con esquinas redondeadas
        g2d.setColor(new Color(15, 15, 30, 200));
        g2d.fillRoundRect(x, y, ancho, alto, 15, 15);
        
        //Texto de la Puntuación en letras blancas brillantes
        g2d.setColor(Color.WHITE);
        g2d.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 16));

        //Formateo elegante de números (ej: 000100)
        String textoPuntos = String.format("%06d", puntaje);
        g2d.drawString(textoPuntos, x + 82, y + 27);

        //Etiqueta pequeña decorativa "PTS"
        g2d.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 10));
        g2d.setColor(new Color(200, 200, 200));
        g2d.drawString("PUNTAJE:", x + 15, y + 26);
    }
    
    private void dibujarTiempo(Graphics2D g2d) {
        int ancho = 80;
        int alto = 42;
        int x = 700; // Alineado a la derecha
        int y = 15;

        // Fondo oscuro
        g2d.setColor(new Color(15, 15, 30, 200));
        g2d.fillRoundRect(x, y, ancho, alto, 15, 15);


        // Texto de Tiempo (MM:SS) en fuente Console / Monospaced
        int minutos = tiempoSegundos / 60;
        int segundos = tiempoSegundos % 60;
        String tiempoFormateado = String.format("%02d:%02d", minutos, segundos);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 16));
        g2d.drawString(tiempoFormateado, x+21, y + 26);
    }
    
    private void dibujarVidas(Graphics2D g2d) {
        int ancho = 175;
        int alto = 42;
        int x = 15;
        int y = 15; // Alineado abajo a la izquierda (y = 543 en panel de 600px)

        // 1. Contenedor oscuro translúcido
        g2d.setColor(new Color(15, 15, 30, 200));
        g2d.fillRoundRect(x, y, ancho, alto, 12, 12);

        // 2. Etiqueta "HP" en fuente Console / Monospaced
        g2d.setColor(Color.WHITE);
        g2d.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 15));
        g2d.drawString("HP:", x + 15, y + 26);

        // 4. Bloques rojos rectangulares tradicionales
        int maxVidas = pianista.getVidaMax();
        int vidaActual = pianista.getVida();

        for (int i = 0; i < maxVidas; i++) {
            int blockX = x + 46 + (i * 42);
            int blockY = y + 12;
            int blockW = 34;
            int blockH = 18;

            if (i < vidaActual) {
                // Bloque Rojo Lleno (con brillo superior)
                g2d.setColor(new Color(230, 50, 50));
                g2d.fillRect(blockX, blockY, blockW, blockH);

                g2d.setColor(new Color(255, 130, 130));
                g2d.fillRect(blockX, blockY, blockW, 3);
            } else {
                // Bloque Gris (Vida perdida)
                g2d.setColor(new Color(50, 50, 60));
                g2d.fillRect(blockX, blockY, blockW, blockH);
            }

        }
    }
    
    private void dibujarArma(Graphics2D g2d) {
        int ancho = 195;
        int alto = 42;
        int x = 15; // Alineado abajo a la derecha
        int y = getHeight() - alto - 15;

        // 1. Contenedor oscuro translúcido
        g2d.setColor(new Color(15, 15, 30, 200));
        g2d.fillRoundRect(x, y, ancho, alto, 12, 12);

    // 2. Determinar el color del arma según el instrumento equipado
    String armaActual = pianista.getNombreIntrumentoActual();
    Color colorArma = Color.YELLOW; // Piano (Amarillo)
    if (armaActual.equalsIgnoreCase("Saxofonista")) {
        colorArma = Color.CYAN; // Saxofón (Cyan)
    } else if (armaActual.equalsIgnoreCase("Baterista")) {
        colorArma = Color.MAGENTA; // Batería (Magenta)
    }

    // 3. Bloque de la tecla [Q] relleno con el color del arma activa
    g2d.setColor(colorArma);
    g2d.fillRoundRect(x + 10, y + 10, 32, 22, 6, 6);

    // Texto "[Q]" en color negro para que resalte claramente sobre el color brillante
    g2d.setColor(Color.BLACK);
    g2d.setFont(new java.awt.Font("Monospaced", java.awt.Font.BOLD, 13));
    g2d.drawString("[Q]", x + 14, y + 25);

    // 4. Nombre del Instrumento equipado en texto blanco
    g2d.setColor(Color.WHITE);
    g2d.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 14));
    g2d.drawString(armaActual, x + 50, y + 26);

    }
    
    private void dibujarMensajeFlotante(Graphics2D g2d) {
        if (mensajeFlotante == null || contadorMensajeFlotante <= 0) {
            return;
        }

        contadorMensajeFlotante--;

        // Dimensiones y posición fija en el centro exacto de la pantalla (800x600)
        int anchoGlobo = 392;
        int altoGlobo = 36;
        int x = (getWidth() - anchoGlobo) / 2;  // Centrado horizontal (160px)
        int y = (getHeight() - altoGlobo) / 4; // Centrado vertical (282px)

        // 1. Fondo contenedor oscuro translúcido
        g2d.setColor(new Color(15, 15, 30, 230));
        g2d.fillRoundRect(x, y, anchoGlobo, altoGlobo, 12, 12);

        // 2. Texto del pensamiento en fuente Monospaced (Console)
        g2d.setColor(Color.WHITE);
        g2d.setFont(new java.awt.Font("Monospaced", java.awt.Font.BOLD, 12));
        g2d.drawString(mensajeFlotante, x + 16, y + 23);
    }
    
    
    
    private int tiempoSegundos = 0;

    public void setTiempoSegundos(int tiempoSegundos) {
        this.tiempoSegundos = tiempoSegundos;
    }
    
    public int getSueloY() {
        return sueloY;
    }
    
    public void setPlataformas(ArrayList<Rectangle> plataformas) {
        this.plataformas = plataformas;
    }
    
    public void setProyectiles(ArrayList<Proyectil> proyectiles) {
        this.proyectiles = proyectiles;
    }
    
    public void setBloquesDanio(ArrayList<Rectangle> bloquesDanio) {
        this.bloquesDanio = bloquesDanio;
    }
    
    public void setBloquesMuerte(ArrayList<Rectangle> bloquesMuerte) {
        this.bloquesMuerte = bloquesMuerte;
    }
    
    public void setPlataformasMoviles(ArrayList<PlataformaMovil> plataformasMoviles) {
        this.plataformasMoviles = plataformasMoviles;
    }

    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
    }

    public void setPalancas(ArrayList<Palanca> palancas) {
        this.palancas = palancas;
    }
    public void setPuertas(ArrayList<Rectangle> puertas) {
        this.puertas = puertas;
    }
    public void setNumeroSala(int numeroSala) {
        this.numeroSala = numeroSala;
    }
    public void setBloquesDesbloqueo(ArrayList<Rectangle> bloquesDesbloqueo) {
    this.bloquesDesbloqueo = bloquesDesbloqueo;
}
}
