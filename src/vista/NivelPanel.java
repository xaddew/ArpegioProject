package vista;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.ArrayList;
import javax.swing.JPanel;
import modelo.combate.Proyectil;
import modelo.combate.ProyectilEnemigo;
import modelo.jugadores.Pianista;
import modelo.enemigos.Enemigo;
import modelo.enemigos.EnteSuperior;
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
    private ArrayList<EnteSuperior> jefes = new ArrayList<>();
    private ArrayList<ProyectilEnemigo> proyectilesEnemigos = new ArrayList<>();
    
    private final int anchoPanel = 800;
    private final int altoPanel = 600;
    private final int sueloY = 520;
    private int numeroSala = 1;
    
    private int puntaje = 0;
    private int tiempoSegundos = 0;
    private String mensajeFlotante = null;
    private int contadorMensajeFlotante = 0;
    
    public NivelPanel(Pianista pianista, ArrayList<Rectangle> plataformas, ArrayList<Proyectil> proyectiles) {
        this.pianista = pianista;
        this.plataformas = plataformas;
        this.proyectiles = proyectiles;
        setPreferredSize(new Dimension(anchoPanel, altoPanel));
    }
    
    //muestra un mensaje flotante temporal en pantalla
    public void mostrarMensajeFlotante(String mensaje) {
        this.mensajeFlotante = mensaje;
        this.contadorMensajeFlotante = 120; //2 segundos en pantalla aprox
    }
    
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        //fondo
        g2d.setColor(new Color(25, 25, 45));
        g2d.fillRect(0, 0, getWidth(), getHeight());
        
        //plataformas
        if (plataformas != null) {
            for (Rectangle p : plataformas) {
                g2d.setColor(new Color(190, 140, 40));
                g2d.fillRect(p.x, p.y, p.width, p.height);
                
                g2d.setColor(new Color(240, 190, 80));
                g2d.fillRect(p.x, p.y, p.width, 4);
                
                g2d.setColor(new Color(90, 60, 15));
                g2d.drawRect(p.x, p.y, p.width, p.height);
            }
        }
        
        //bloques de danio
        if (bloquesDanio != null) {
            for (Rectangle p : bloquesDanio) {
                g2d.setColor(new Color(220, 60, 40));
                g2d.fillRect(p.x, p.y, p.width, p.height);
                
                g2d.setColor(new Color(255, 130, 110));
                g2d.fillRect(p.x, p.y, p.width, 4);
                
                g2d.setColor(new Color(120, 20, 10));
                g2d.drawRect(p.x, p.y, p.width, p.height);
            }
        }
     
        //bloques de muerte
        if (bloquesMuerte != null) {
            for (Rectangle p : bloquesMuerte) {
                g2d.setColor(new Color(90, 15, 25, 80));
                g2d.fillRect(p.x, p.y, p.width, p.height);
                
                g2d.setColor(new Color(160, 30, 45, 120));
                g2d.fillRect(p.x, p.y, p.width, p.height);
            }
        }
        
        //monedas
        if (monedas != null) {
            for (Rectangle m : monedas) {
                g2d.setColor(new Color(255, 215, 0));
                g2d.fillOval(m.x, m.y, m.width, m.height);

                g2d.setColor(new Color(218, 165, 32));
                g2d.drawOval(m.x, m.y, m.width, m.height);
            }
        }
        
        //proyectiles del jugador
        if (proyectiles != null) {
            for (Proyectil p : proyectiles) {
                if (p.isActivo()) {
                    g2d.setColor(p.getColor());
                    g2d.fillOval(p.getPosX(), p.getPosY(), p.getAncho(), p.getAlto());
                    g2d.setColor(Color.WHITE);
                    g2d.drawOval(p.getPosX(), p.getPosY(), p.getAncho(), p.getAlto());
                }
            }
        }
        
        //pianista
        if (pianista != null && pianista.estaVivo()) {
            boolean dibujable = true;

            if (pianista.esInvulnerable()) {
                dibujable = (System.currentTimeMillis() / 100) % 2 == 0;
            }

            if (dibujable) {
                Color colorCuerpo = new Color(50, 205, 50);
                Color colorBorde  = new Color(20, 100, 20);

                String armaActual = pianista.getNombreIntrumentoActual();

                if (armaActual != null) {
                    if (armaActual.equalsIgnoreCase("Saxofonista") || armaActual.equalsIgnoreCase("Saxofon")) {
                        colorCuerpo = new Color(0, 210, 220);
                        colorBorde  = new Color(0, 110, 130);
                    } else if (armaActual.equalsIgnoreCase("Baterista") || armaActual.equalsIgnoreCase("Bateria")) {
                        colorCuerpo = new Color(220, 50, 160);
                        colorBorde  = new Color(130, 20, 90);
                    }
                }

                g2d.setColor(colorCuerpo);
                g2d.fillRect(pianista.getPosX(), pianista.getPosY(), pianista.getAncho(), pianista.getAlto());

                g2d.setColor(colorBorde);
                g2d.drawRect(pianista.getPosX(), pianista.getPosY(), pianista.getAncho(), pianista.getAlto());

                g2d.setColor(Color.WHITE);
                int ojoX = pianista.isMirandoDer() ? (pianista.getPosX() + pianista.getAncho() - 8) : (pianista.getPosX() + 3);
                g2d.fillRect(ojoX, pianista.getPosY() + 8, 5, 5);
            }
        }
        
        //enemigos comunes
        if (enemigos != null) {
            for (Enemigo e : enemigos) {
                if (e.estaVivo()) {
                    g2d.setColor(Color.RED);
                    g2d.fillRect(e.getPosX(), e.getPosY(), e.getAncho(), e.getAlto());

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
        }
        
        //plataformas moviles
        if (plataformasMoviles != null) {
            for (PlataformaMovil pm : plataformasMoviles) {
                g2d.setColor(new Color(40, 180, 120));
                g2d.fillRect(pm.getPosX(), pm.getPosY(), pm.getAncho(), pm.getAlto());

                g2d.setColor(new Color(120, 240, 180));
                g2d.fillRect(pm.getPosX(), pm.getPosY(), pm.getAncho(), 4);

                g2d.setColor(new Color(15, 80, 50));
                g2d.drawRect(pm.getPosX(), pm.getPosY(), pm.getAncho(), pm.getAlto());
            }
        }

        //palancas
        if (palancas != null) {
            for (Palanca p : palancas) {
                int px = p.getPosX();
                int py = p.getPosY();

                g2d.setColor(new Color(80, 80, 95));
                g2d.fillRect(px + 4, py + 22, 22, 8);
                g2d.setColor(Color.WHITE);
                g2d.drawRect(px + 4, py + 22, 22, 8);

                if (p.estaActivada()) {
                    g2d.setColor(new Color(200, 200, 200));
                    g2d.drawLine(px + 15, py + 22, px + 24, py + 8);

                    g2d.setColor(new Color(50, 220, 100));
                    g2d.fillOval(px + 20, py + 4, 10, 10);
                    g2d.setColor(Color.WHITE);
                    g2d.drawOval(px + 20, py + 4, 10, 10);
                } else {
                    g2d.setColor(new Color(200, 200, 200));
                    g2d.drawLine(px + 15, py + 22, px + 6, py + 8);

                    g2d.setColor(new Color(230, 50, 50));
                    g2d.fillOval(px + 2, py + 4, 10, 10);
                    g2d.setColor(Color.WHITE);
                    g2d.drawOval(px + 2, py + 4, 10, 10);
                }
            }
        }

        //puertas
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
                    g2d.setColor(new Color(110, 60, 30));
                    g2d.fillRect(puerta.x, puerta.y, puerta.width, puerta.height);

                    g2d.setColor(new Color(70, 35, 15));
                    g2d.drawRect(puerta.x, puerta.y, puerta.width, puerta.height);

                    g2d.setColor(new Color(220, 180, 50));
                    g2d.fillOval(puerta.x + 14, puerta.y + 12, 12, 12);
                    g2d.setColor(Color.BLACK);
                    g2d.fillRect(puerta.x + 18, puerta.y + 20, 4, 8);
                } else {
                    g2d.setColor(new Color(110, 60, 30, 60));
                    g2d.fillRect(puerta.x, puerta.y, puerta.width, puerta.height);

                    g2d.setColor(new Color(50, 220, 100, 150));
                    g2d.drawRect(puerta.x, puerta.y, puerta.width, puerta.height);
                }
            }
        }

        //bloques de desbloqueo
        if (bloquesDesbloqueo != null) {
            for (Rectangle b : bloquesDesbloqueo) {
                g2d.setColor(new Color(240, 190, 60));
                g2d.fillRect(b.x + 5, b.y + 25, 30, 15);

                g2d.setColor(Color.CYAN);
                g2d.fillOval(b.x + 10, b.y + 5, 20, 20);
                g2d.setColor(Color.WHITE);
                g2d.drawOval(b.x + 10, b.y + 5, 20, 20);
            }
        }

        //jefes finales
        if (jefes != null) {
            for (EnteSuperior j : jefes) {
                if (!j.estaVivo()) {
                    continue;
                }

                int x = j.getPosX();
                int y = j.getPosY();

                g2d.setColor(Color.BLACK);
                g2d.fillRect(x, y, j.getAncho(), j.getAlto());
                g2d.setColor(new Color(100, 20, 120));
                g2d.drawRect(x, y, j.getAncho(), j.getAlto());

                g2d.setColor(Color.RED);
                int ojoX = j.isMovimientoDerecha() ? x + 50 : x + 10;
                g2d.fillRect(ojoX, y + 20, 20, 10);

                if (j.tieneEscudo()) {
                    Color colorEscudo = Color.YELLOW;
                    if (j.getEscudoActivo() == 1) {
                        colorEscudo = Color.CYAN;
                    } else if (j.getEscudoActivo() == 2) {
                        colorEscudo = Color.MAGENTA;
                    }

                    g2d.setColor(new Color(colorEscudo.getRed(), colorEscudo.getGreen(), colorEscudo.getBlue(), 110));
                    g2d.fillOval(x - 8, y - 8, j.getAncho() + 16, j.getAlto() + 16);
                    g2d.setColor(colorEscudo);
                    g2d.drawOval(x - 8, y - 8, j.getAncho() + 16, j.getAlto() + 16);
                }

                int anchoVida = (int) (((double) j.getVida() / j.getVidaMax()) * j.getAncho());
                g2d.setColor(Color.DARK_GRAY);
                g2d.fillRect(x, y - 15, j.getAncho(), 8);
                g2d.setColor(j.tieneEscudo() ? Color.ORANGE : Color.RED);
                g2d.fillRect(x, y - 15, anchoVida, 8);
            }
        }
        
        //proyectiles enemigos
        if (proyectilesEnemigos != null) {
            for (ProyectilEnemigo pe : proyectilesEnemigos) {
                if (pe.isActivo()) {
                    g2d.setColor(new Color(230, 30, 30));
                    g2d.fillOval(pe.getPosX(), pe.getPosY(), pe.getAncho(), pe.getAlto());
                    g2d.setColor(Color.WHITE);
                    g2d.drawOval(pe.getPosX(), pe.getPosY(), pe.getAncho(), pe.getAlto());
                }
            }
        }

        //HUD
        dibujarHUD(g2d);
    }
    //dibuja los elementos de la interfaz de usuario (HUD)
    private void dibujarHUD(Graphics2D g2d) {
        if (pianista == null) {
            return;
        }
            
        dibujarMensajeFlotante(g2d);
        dibujarPuntaje(g2d);
        dibujarTiempo(g2d);
        dibujarVidas(g2d);
        dibujarArma(g2d);
    }
    
    private void dibujarPuntaje(Graphics2D g2d) {
        int x = 540;
        int y = 15;
        int ancho = 150;
        int alto = 42;

        g2d.setColor(new Color(15, 15, 30, 200));
        g2d.fillRoundRect(x, y, ancho, alto, 15, 15);
        
        g2d.setColor(Color.WHITE);
        g2d.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 16));

        String textoPuntos = String.format("%06d", puntaje);
        g2d.drawString(textoPuntos, x + 82, y + 27);

        g2d.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 10));
        g2d.setColor(new Color(200, 200, 200));
        g2d.drawString("PUNTAJE:", x + 15, y + 26);
    }
    
    private void dibujarTiempo(Graphics2D g2d) {
        int ancho = 80;
        int alto = 42;
        int x = 700;
        int y = 15;

        g2d.setColor(new Color(15, 15, 30, 200));
        g2d.fillRoundRect(x, y, ancho, alto, 15, 15);

        int minutos = tiempoSegundos / 60;
        int segundos = tiempoSegundos % 60;
        String tiempoFormateado = String.format("%02d:%02d", minutos, segundos);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 16));
        g2d.drawString(tiempoFormateado, x + 21, y + 26);
    }
    
    private void dibujarVidas(Graphics2D g2d) {
        int ancho = 175;
        int alto = 42;
        int x = 15;
        int y = 15;

        g2d.setColor(new Color(15, 15, 30, 200));
        g2d.fillRoundRect(x, y, ancho, alto, 12, 12);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 15));
        g2d.drawString("HP:", x + 15, y + 26);

        int maxVidas = pianista.getVidaMax();
        int vidaActual = pianista.getVida();

        for (int i = 0; i < maxVidas; i++) {
            int blockX = x + 46 + (i * 42);
            int blockY = y + 12;
            int blockW = 34;
            int blockH = 18;

            if (i < vidaActual) {
                g2d.setColor(new Color(230, 50, 50));
                g2d.fillRect(blockX, blockY, blockW, blockH);

                g2d.setColor(new Color(255, 130, 130));
                g2d.fillRect(blockX, blockY, blockW, 3);
            } else {
                g2d.setColor(new Color(50, 50, 60));
                g2d.fillRect(blockX, blockY, blockW, blockH);
            }
        }
    }
    
    private void dibujarArma(Graphics2D g2d) {
        int ancho = 195;
        int alto = 42;
        int x = 15;
        int y = getHeight() - alto - 15;

        g2d.setColor(new Color(15, 15, 30, 200));
        g2d.fillRoundRect(x, y, ancho, alto, 12, 12);

        String armaActual = pianista.getNombreIntrumentoActual();

        Color colorArma = new Color(50, 205, 50); 

        if (armaActual.equalsIgnoreCase("Saxofonista") || armaActual.equalsIgnoreCase("Saxofon")) {
            colorArma = Color.CYAN;
        } else if (armaActual.equalsIgnoreCase("Baterista") || armaActual.equalsIgnoreCase("Bateria")) {
            colorArma = Color.MAGENTA;
        }

        g2d.setColor(colorArma);
        g2d.fillRoundRect(x + 10, y + 10, 32, 22, 6, 6);

        g2d.setColor(Color.BLACK);
        g2d.setFont(new java.awt.Font("Monospaced", java.awt.Font.BOLD, 13));
        g2d.drawString("[Q]", x + 14, y + 25);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 14));
        g2d.drawString(armaActual, x + 50, y + 26);
    }
    
    private void dibujarMensajeFlotante(Graphics2D g2d) {
        if (mensajeFlotante == null || contadorMensajeFlotante <= 0) {
            return;
        }

        contadorMensajeFlotante--;

        int anchoGlobo = 392;
        int altoGlobo = 36;
        int x = (getWidth() - anchoGlobo) / 2;
        int y = (getHeight() - altoGlobo) / 4;

        g2d.setColor(new Color(15, 15, 30, 230));
        g2d.fillRoundRect(x, y, anchoGlobo, altoGlobo, 12, 12);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new java.awt.Font("Monospaced", java.awt.Font.BOLD, 12));
        g2d.drawString(mensajeFlotante, x + 16, y + 23);
    }

    public void setEnemigos(ArrayList<Enemigo> enemigos) {
        this.enemigos = enemigos;
    }
    
    public void setMonedas(ArrayList<Rectangle> monedas) {
        this.monedas = monedas;
    }

    public void setJefes(ArrayList<EnteSuperior> jefes) { 
        this.jefes = jefes; 
    }
    
    public void setProyectilesEnemigos(ArrayList<ProyectilEnemigo> proyectilesEnemigos) { 
        this.proyectilesEnemigos = proyectilesEnemigos; 
    }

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