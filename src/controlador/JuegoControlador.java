package controlador;

import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 
import java.awt.event.KeyEvent; 
import java.awt.event.KeyListener; 
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.Timer; 
import modelo.combate.Proyectil;
import modelo.gestores.GestorNivel;
import modelo.jugadores.Pianista; 
import vista.NivelPanel;
import persistencia.GestionArchivo;
import modelo.Partida;
import javax.swing.JOptionPane;
import javax.swing.JLayeredPane;
import modelo.combate.ProyectilEnemigo;
import modelo.gestores.GestorNivel.ContenidoNivel;
import vista.PausaMenu;
import modelo.enemigos.Enemigo;
import modelo.enemigos.EnemigoMenor;
import modelo.enemigos.EnteSuperior;
import modelo.escenario.Palanca;
import modelo.escenario.PlataformaMovil;
import persistencia.RegistroRanking;
import vista.VentanaRanking;

public class JuegoControlador implements KeyListener, ActionListener {
    
    private Pianista pianista;
    private NivelPanel nivelPanel;
    private ArrayList<Proyectil> proyectiles;
    private ArrayList<Enemigo> enemigos;
    
    // Tipos de bloques
    private ArrayList<Rectangle> plataformas;
    private ArrayList<Rectangle> bloquesDanio;
    private ArrayList<Rectangle> bloquesMuerte;
    private ArrayList<Rectangle> monedas;
    private ArrayList<PlataformaMovil> plataformasMoviles;
    private ArrayList<Palanca> palancas;
    private ArrayList<Rectangle> puertas;
    private ArrayList<Rectangle> bloquesDesbloqueo;
    private ArrayList<EnteSuperior> jefes = new ArrayList<>();
    private ArrayList<ProyectilEnemigo> proyectilesEnemigos = new ArrayList<>();
    
    
    private Timer timer;
    private Partida partida;
    private GestionArchivo gestion;
    
    private JLayeredPane capas;
    private PausaMenu pausa;
    
    private boolean teclaIzquierda;
    private boolean teclaDerecha;
    private boolean disparoPresionado;
    
    private int contadorTicks = 0;
    private int tiempoSegundos = 0;
    
    private int numeroSala = 1;
    private final int maxSalas = 24; // límite total de salas
    private final String rutaBase = "assets/niveles/";

    public JuegoControlador(Pianista pianista, NivelPanel nivelPanel, JLayeredPane capas, PausaMenu pausa) {
        this.pianista = pianista;
        this.nivelPanel = nivelPanel;
        
        ContenidoNivel datosIniciales = GestorNivel.cargarNivel(obtenerRutaSala(numeroSala));
        cargarJefesDesdeNivel(datosIniciales.spawnsJefe);
        this.plataformas = datosIniciales.plataformas;
        this.bloquesDanio = datosIniciales.bloquesDanio;
        this.bloquesMuerte = datosIniciales.bloquesMuerte;
        this.monedas = datosIniciales.monedas;
        this.plataformasMoviles = datosIniciales.plataformasMoviles;
        this.palancas = datosIniciales.palancas;
        this.puertas = datosIniciales.puertas;
        this.bloquesDesbloqueo = datosIniciales.bloquesDesbloqueo;
        
        this.proyectiles = new ArrayList<>();
        this.enemigos = new ArrayList<>();
        generarEnemigosDesdeNivel(datosIniciales.spawnsEnemigos);
        
        this.partida = new Partida(nivelPanel.getSueloY());
        this.partida.agregarIntegrante(pianista);
        this.gestion = new GestionArchivo();
        
        
        this.nivelPanel.setPlataformas(this.plataformas); 
        this.nivelPanel.setBloquesDanio(this.bloquesDanio); 
        this.nivelPanel.setBloquesMuerte(this.bloquesMuerte);
        this.nivelPanel.setProyectiles(this.proyectiles);
        this.nivelPanel.setMonedas(this.monedas);
        this.nivelPanel.setPlataformasMoviles(this.plataformasMoviles);
        this.nivelPanel.setPalancas(this.palancas);
        this.nivelPanel.setPuertas(this.puertas);
        this.nivelPanel.setBloquesDesbloqueo(this.bloquesDesbloqueo);
        this.nivelPanel.setEnemigos(this.enemigos);
        
        this.nivelPanel.addKeyListener(this);
        this.nivelPanel.setFocusable(true);
        this.nivelPanel.requestFocusInWindow();
        
        this.capas = capas;
        this.pausa = pausa;
        
        this.timer = new Timer(16, this);
    }

    public void iniciarJuego() {
        this.timer.start();
    }
    
    public void abrirMenuPausa() {
        if (pausa != null && pausa.isVisible()) return;
        timer.stop();
        teclaIzquierda = false;
        teclaDerecha = false;
        disparoPresionado = false;
        pausa.mostrar();
        capas.repaint();
    }
    
    public void continuarJuego() {
        if (pausa != null) pausa.cerrar();
        teclaDerecha = false;
        teclaIzquierda = false;
        disparoPresionado = false;
        timer.start();
        nivelPanel.requestFocusInWindow();
    }
    
    public void salirJuego() {
        timer.stop();
        java.awt.Window ventana = javax.swing.SwingUtilities.getWindowAncestor(nivelPanel);
        if (ventana != null) ventana.dispose();
    }
    
    public void reiniciarJuego() {
        timer.stop();

        if (pianista != null) {
            pianista.reiniciar();
        }
        if (partida != null) {
            partida.reiniciar();
        }

        numeroSala = 1;

        ContenidoNivel datos = GestorNivel.cargarNivel(obtenerRutaSala(numeroSala));
        this.plataformas = datos.plataformas;
        this.bloquesDanio = datos.bloquesDanio;
        this.bloquesMuerte = datos.bloquesMuerte;
        this.monedas = datos.monedas;
        this.plataformasMoviles = datos.plataformasMoviles;
        this.palancas = datos.palancas;
        this.puertas = datos.puertas;
        this.bloquesDesbloqueo = datos.bloquesDesbloqueo;

        this.nivelPanel.setPlataformas(this.plataformas);
        this.nivelPanel.setBloquesDanio(this.bloquesDanio);
        this.nivelPanel.setBloquesMuerte(this.bloquesMuerte);
        this.nivelPanel.setMonedas(this.monedas);
        this.nivelPanel.setPlataformasMoviles(this.plataformasMoviles);
        this.nivelPanel.setPalancas(this.palancas);
        this.nivelPanel.setPuertas(this.puertas);
        this.nivelPanel.setBloquesDesbloqueo(this.bloquesDesbloqueo);

        proyectiles.clear();
        generarEnemigosDesdeNivel(datos.spawnsEnemigos);

        teclaDerecha = false;
        teclaIzquierda = false;
        disparoPresionado = false;

        if (pausa != null) pausa.cerrar();

        nivelPanel.repaint();
        nivelPanel.requestFocusInWindow();
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ArrayList<Rectangle> fijasYPuertas = obtenerPlataformasFijasYPuertas();

        actualizarPlataformasMoviles(); 
        comprobarInteraccionPalancas();
        comprobarInteraccionDesbloqueos(); 

        actualizarMovimientoJugador();
        pianista.moverX(fijasYPuertas);
        pianista.aplicarGravedad(nivelPanel.getSueloY(), fijasYPuertas);

        actualizarProyectiles();
        actualizarEnemigos(); // ejecución única por fotograma
        actualizarJefeYDisparos();

        comprobarColisionTrampas();
        comprobarColisionEnemigosJugador();
        comprobarColisionesProyectilesEnemigos();
        comprobarRecolectarMonedas();
        comprobarCambiosSala();

        this.nivelPanel.setPuntaje(partida.getPuntajeActual());

        contadorTicks++;
        if (contadorTicks >= 62) {
            tiempoSegundos++;
            contadorTicks = 0;
        }
        this.nivelPanel.setTiempoSegundos(tiempoSegundos);

        nivelPanel.repaint();
    }
    
    private void actualizarEnemigos() {
        if (enemigos == null) return;

        ArrayList<Rectangle> todasLasPlataformas = obtenerTodasLasPlataformas();

        for (Enemigo enemigo : enemigos) {
            if (enemigo.estaVivo()) {
                enemigo.mover(todasLasPlataformas, bloquesDanio);
            }
        }
    }
    
    private void comprobarInteraccionPalancas() {
        if (pianista == null || !pianista.estaVivo() || palancas == null) return;
        Rectangle hitbox = pianista.getHitbox();

        for (Palanca p : palancas) {
            if (hitbox.intersects(p.getHitbox())) {
                if (!p.estaActivada()) {
                    p.setActivada(true);
                }
            }
        }
    }
    
    private void comprobarColisionTrampas() {
    if (pianista == null || !pianista.estaVivo()) return;
    Rectangle hitbox = pianista.getHitbox();
    
    // 1. BLOQUES DE DAÑO (Púas / Trampas normales)
    if (bloquesDanio != null) {
        for (Rectangle b : bloquesDanio) {
            if (hitbox.intersects(b)) {
                if (!pianista.esInvulnerable()) {
                    pianista.recibirDanio(1);
                    pianista.setVelocidadY(-7); // Impulso hacia arriba al recibir daño
                    
                    // VALIDACIÓN: Si el golpe consumió su última vida, reiniciar partida
                    if (!pianista.estaVivo()) {
                        mostrarMensaje("¡Has sido derrotado por una trampa!");
                        reiniciarJuego();
                        return;
                    }
                }
                break;
            }
        }
    }
    
    // 2. BLOQUES DE MUERTE INSTANTÁNEA (Vacío / Trampas mortales)
    if (bloquesMuerte != null) {
        for (Rectangle b : bloquesMuerte) {
            if (hitbox.intersects(b)) {
                mostrarMensaje("¡Has caído en una trampa mortal!");
                reiniciarJuego();
                break;
            }
        }
    }
}
    
    private String obtenerRutaSala(int numero) {
        return rutaBase + "sala" + numero + ".csv";
    }
    
    private void comprobarCambiosSala() {
        int anchoJugador = pianista.getAncho();
        
        if (pianista.getPosX() >= 800 - anchoJugador) {
            if (numeroSala >= maxSalas) {
                mostrarVictoria();
            } else {
                intentarCambiarSala(numeroSala + 1, 10, pianista.getPosY());
            }
        } else if (pianista.getPosX() <= 0) {
            if (numeroSala > 1) {
                intentarCambiarSala(numeroSala - 1, 800 - anchoJugador - 10, pianista.getPosY());
            } else {
                pianista.setPosX(0);
            }
        }
    }
    
    private void mostrarVictoria() {
        timer.stop();

        //Guardar la partida actual en el ranking
        persistencia.RegistroRanking nuevo = new persistencia.RegistroRanking(
            partida.getJugadorNombre() != null ? partida.getJugadorNombre() : "Pianista",
            pianista.getVida(),
            partida.getMonedasRecolectadas(),
            tiempoSegundos,
            partida.getEnemigosAsesinados(),
            partida.getPuntajeActual()
        );
        persistencia.GestionRanking.guardarRegistro(nuevo);

        // Abrir la ventana de Ranking creada con NetBeans
        VentanaRanking ranking = new VentanaRanking(null, true);
        
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                javax.swing.JOptionPane.showMessageDialog(
                    ranking, // 'ranking' como padre hace que salga centrado sobre la tabla
                    "¡FELICIDADES! \n¡Has completado Arpegio con éxito!\n\nPuntaje Final: " + partida.getPuntajeActual() + " PTS",
                    "¡VICTORIA!",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE
                );
            }
        });
        ranking.setVisible(true);
        reiniciarJuego();
    }
    
    private void comprobarColisionesProyectilesEnemigos() {
        for (int i = proyectiles.size() - 1; i >= 0; i--) {
            Proyectil proyectil = proyectiles.get(i);
            if (!proyectil.isActivo()) continue;

            // 1. Colisión con Enemigos normales
            for (Enemigo enemigo : enemigos) {
                if (enemigo.estaVivo() && proyectil.getHitbox().intersects(enemigo.getHitBox())) {
                    enemigo.recibirDanio(proyectil.getDanio());
                    proyectil.setActivo(false);
                    if (!enemigo.estaVivo()) partida.registrarEnemigoDerrotado(150);
                    break;
                }
            }

            // 2. Colisión con el JEFE FINAL
            // Colisión de Proyectiles con el JEFE FINAL
            // Colisión con el JEFE FINAL (EnteSuperior)
            for (EnteSuperior j : jefes) {
                if (j.estaVivo() && proyectil.getHitbox().intersects(j.getHitBox())) {

                    // 1. Si tiene un escudo activo
                    if (j.tieneEscudo()) {
                        if (proyectil.getTipoInstrumento() == j.getEscudoActivo()) {
                            String escudoRoto = j.getNombreEscudoActual();
                            j.romperEscudo();
                            nivelPanel.mostrarMensajeFlotante("¡Escudo de " + escudoRoto + " destruido!");
                        } else {
                            nivelPanel.mostrarMensajeFlotante("¡Inmune! Usa el " + j.getNombreEscudoActual() + " para romper el escudo.");
                        }
                    } 
                    // 2. Sin escudo: Recibe daño directo a la vida
                    else {
                        j.recibirDanio(proyectil.getDanio());
                        j.verificarNuevosEscudos(); // Comprueba si bajó al 75% o 50% de vida para desplegar el siguiente escudo

                        if (!j.estaVivo()) {
                            nivelPanel.mostrarMensajeFlotante("EnteSuperior Derrotado!");
                            partida.registrarEnemigoDerrotado(1000); // +1000 Puntos por derrotarlo
                        } else if (j.tieneEscudo()) {
                            nivelPanel.mostrarMensajeFlotante("¡EnteSuperior activó su Escudo de " + j.getNombreEscudoActual() + "!");
                        }
                    }

                    proyectil.setActivo(false);
                    break;
                }
            }
        }
    }
    
    private void generarEnemigosDesdeNivel(ArrayList<Point> spawns) {
        if (this.enemigos == null) {
            this.enemigos = new ArrayList<>();
        } else {
            this.enemigos.clear();
        }

        if (spawns != null) {
            for (Point p : spawns) {
                this.enemigos.add(new EnemigoMenor(p.x, p.y));
            }
        }
        this.nivelPanel.setEnemigos(this.enemigos);
    }
    
    private void comprobarColisionEnemigosJugador() {
        if (pianista == null || !pianista.estaVivo()) return;
        Rectangle hitbox = pianista.getHitbox();

        //colision con enemigos normales
        if (enemigos != null) {
            for (Enemigo e : enemigos) {
                if (e.estaVivo() && hitbox.intersects(e.getHitBox())) {
                    if (!pianista.esInvulnerable()) {
                        pianista.recibirDanio(1);
                        pianista.setVelocidadY(-7);

                        if (!pianista.estaVivo()) {
                            mostrarMensaje("¡Has sido derrotado por un enemigo!");
                            reiniciarJuego();
                            return;
                        }
                    }
                    break;
                }
            }
        }

        //colision cuerpo a cuerpo con el jefe final (EnteSuperior)
        if (jefes != null) {
            for (EnteSuperior j : jefes) {
                if (j.estaVivo() && hitbox.intersects(j.getHitBox())) {
                    if (!pianista.esInvulnerable()) {
                        pianista.recibirDanio(1);
                        pianista.setVelocidadY(-7);

                        if (!pianista.estaVivo()) {
                            mostrarMensaje("¡Has sido derrotado por el EnteSuperior!");
                            reiniciarJuego();
                            return;
                        }
                    }
                    break;
                }
            }
        }
    }
    
    private void comprobarInteraccionDesbloqueos() {
        if (pianista == null || !pianista.estaVivo() || bloquesDesbloqueo == null || bloquesDesbloqueo.isEmpty()) return;
        Rectangle hitbox = pianista.getHitbox();

        for (int i = bloquesDesbloqueo.size() - 1; i >= 0; i--) {
               Rectangle b = bloquesDesbloqueo.get(i);

            if (hitbox.intersects(b)) {
                bloquesDesbloqueo.remove(i); // El bloque desaparece al tocarlo

                // 1. Si aún no tiene el Saxofón, desbloquea el Saxofón
                if(!pianista.isSaxofonDesbloqueado()) {
                    pianista.desbloquearSaxofon();
                    nivelPanel.mostrarMensajeFlotante("¡Saxofón desbloqueado! Presiona [Q] para utilizarla.");
                } 
                // 2. Si ya tiene el Saxofón pero no la Batería, desbloquea la Batería
                else if (!pianista.isBateriaDesbloqueada()) {
                    pianista.desbloquearBateria();
                    nivelPanel.mostrarMensajeFlotante("¡Batería desbloqueada! Presiona [Q] para utilizarla.");
                }

                break; // Procesa una colisión por ciclo
            }
        }
        
    }
    
    private void comprobarRecolectarMonedas() {
        if (pianista == null || !pianista.estaVivo() || monedas == null) return;
        Rectangle hitbox = pianista.getHitbox();

        for (int i = monedas.size() - 1; i >= 0; i--) {
            Rectangle m = monedas.get(i);
            if (hitbox.intersects(m)) {
                partida.registrarMonedaRecolectada(100); // Suma contador + 100 puntos
                monedas.remove(i);
                break;
            }
        }
    }
    
    private boolean hayPalancaActivada() {
        if (palancas != null) {
            for (Palanca p : palancas) {
                if (p.estaActivada()) return true;
            }
        }
        return false;
    }

    private ArrayList<Rectangle> obtenerTodasLasPlataformas() {
        ArrayList<Rectangle> todas = new ArrayList<>();
        if (plataformas != null) todas.addAll(plataformas);
        if (!hayPalancaActivada() && puertas != null) todas.addAll(puertas);
        if (plataformasMoviles != null) {
            for (PlataformaMovil pm : plataformasMoviles) {
                if (pm != null) todas.add(pm.getHitbox());
            }
        }
        return todas;
    }
    
    private void intentarCambiarSala(int nuevaSala, int nuevaPosX, int nuevaPosY) {
        String rutaNueva = obtenerRutaSala(nuevaSala);
        ContenidoNivel datosNivel = GestorNivel.cargarNivel(rutaNueva);
        
        if (!datosNivel.plataformas.isEmpty() || !datosNivel.bloquesDanio.isEmpty() || !datosNivel.bloquesMuerte.isEmpty()) {
            this.numeroSala = nuevaSala;
            
            this.plataformas = datosNivel.plataformas;
            this.bloquesDanio = datosNivel.bloquesDanio;
            this.bloquesMuerte = datosNivel.bloquesMuerte;
            this.monedas = datosNivel.monedas;
            this.plataformasMoviles = datosNivel.plataformasMoviles;
            this.palancas = datosNivel.palancas;
            this.puertas = datosNivel.puertas;
            this.bloquesDesbloqueo = datosNivel.bloquesDesbloqueo;
            
            cargarJefesDesdeNivel(datosNivel.spawnsJefe);
            
            this.nivelPanel.setPlataformas(this.plataformas);
            this.nivelPanel.setBloquesDanio(this.bloquesDanio);
            this.nivelPanel.setBloquesMuerte(this.bloquesMuerte);
            this.nivelPanel.setMonedas(this.monedas);
            this.nivelPanel.setPlataformasMoviles(this.plataformasMoviles);
            this.nivelPanel.setPalancas(this.palancas);
            this.nivelPanel.setPuertas(this.puertas);
            this.nivelPanel.setBloquesDesbloqueo(this.bloquesDesbloqueo);
            
            this.proyectiles.clear();
            this.pianista.setPosX(nuevaPosX);
            this.pianista.setPosY(nuevaPosY);
            
            generarEnemigosDesdeNivel(datosNivel.spawnsEnemigos);
        } else {
            if (pianista.getPosX() >= 800 - pianista.getAncho()) {
                pianista.setPosX((800 - pianista.getAncho()));
            }
        }
    }
    
    private void actualizarMovimientoJugador() {
        if (teclaIzquierda && !teclaDerecha) {
            pianista.setVelocidadX(-5);
        } else if (teclaDerecha && !teclaIzquierda) {
            pianista.setVelocidadX(5);
        } else {
            pianista.setVelocidadX(0);
        }
    }
    
    private void actualizarProyectiles() {
        for (int i = proyectiles.size() - 1; i >= 0; i--) {
            Proyectil p = proyectiles.get(i);
            if (p.isActivo()) {
                p.mover();
            } else {
                proyectiles.remove(i);
            }
        }
    }
    
    private ArrayList<Rectangle> obtenerPlataformasFijasYPuertas() {
        ArrayList<Rectangle> fijas = new ArrayList<>();
        if (plataformas != null) fijas.addAll(plataformas);
        if (!hayPalancaActivada() && puertas != null) fijas.addAll(puertas);
        return fijas;
    }
    
    private void actualizarPlataformasMoviles() {
        if (plataformasMoviles == null || pianista == null || !pianista.estaVivo()) return;
        ArrayList<Rectangle> plataformasFijas = obtenerPlataformasFijasYPuertas();

        for (PlataformaMovil pm : plataformasMoviles) {
            if (pm == null) continue;
            pm.actualizar(plataformasFijas);

            int px = pianista.getPosX();
            int py = pianista.getPosY();
            int pw = pianista.getAncho();
            int ph = pianista.getAlto();

            boolean solapeX = (px + pw > pm.getPosX() + 2) && (px < pm.getPosX() + pm.getAncho() - 2);
            int pieJugador = py + ph;
            boolean cercaDelTecho = (pieJugador >= pm.getPosY() - 8) && (pieJugador <= pm.getPosY() + 12);

            if (solapeX && cercaDelTecho && pianista.getVelocidadY() >= 0) {
                pianista.setPosX(px + pm.getDeltaX());
                pianista.setPosY(pm.getPosY() - ph);
                pianista.setVelocidadY(0);
                pianista.setEnSuelo(true);
                pianista.aterrizar();
            } else if (pianista.getVelocidadY() < 0) {
                boolean vieneDesdeAbajo = (py >= pm.getPosY() + 10);
                if (vieneDesdeAbajo && pianista.getHitbox().intersects(pm.getHitbox())) {
                    pianista.setVelocidadY(0);
                    pianista.setPosY(pm.getPosY() + pm.getAlto());
                }
            }
        }
    }
    
    private void cargarJefesDesdeNivel(ArrayList<Point> spawnsJefe) {
        this.jefes.clear();
        this.proyectilesEnemigos.clear();

        if (spawnsJefe != null) {
            for (Point p : spawnsJefe) {
                this.jefes.add(new EnteSuperior(p.x, p.y));
            }
        }
        this.nivelPanel.setJefes(this.jefes);
        this.nivelPanel.setProyectilesEnemigos(this.proyectilesEnemigos);
    }
    
    private void actualizarJefeYDisparos() {
        if (jefes == null) return;

        ArrayList<Rectangle> todasLasPlataformas = obtenerTodasLasPlataformas();

        for (EnteSuperior j : jefes) {
            if (j.estaVivo()) {
                j.mover(todasLasPlataformas, bloquesDanio);

                if (j.puedoDisparar()) {
                    int posXDisparo = j.isMovimientoDerecha() ? (j.getPosX() + j.getAncho()) : (j.getPosX() - 15);

                    proyectilesEnemigos.add(new ProyectilEnemigo(posXDisparo, j.getPosY() + 20, j.isMovimientoDerecha()));
                    proyectilesEnemigos.add(new ProyectilEnemigo(posXDisparo, j.getPosY() + 50, j.isMovimientoDerecha()));
                }
            }
        }

        for (int i = proyectilesEnemigos.size() - 1; i >= 0; i--) {
            ProyectilEnemigo pe = proyectilesEnemigos.get(i);
            if (pe.isActivo()) {
                pe.mover();

                // colision del proyectil del jefe con el pianista
                if (pianista != null && pianista.estaVivo() && pe.getHitbox().intersects(pianista.getHitbox())) {
                    if (!pianista.esInvulnerable()) {
                        pianista.recibirDanio(1);
                        pianista.setVelocidadY(-5);

                        // validacion de muerte por disparo del jefe
                        if (!pianista.estaVivo()) {
                            mostrarMensaje("Has sido derrotado por el EnteSuperior.");
                            reiniciarJuego();
                            return;
                        }
                    }
                    pe.setActivo(false);
                }
            } else {
                proyectilesEnemigos.remove(i);
            }
        }
    }
    
    public void guardarPartida() {
        try {
            // Asignar el numero de sala actual antes de guardar
            partida.setNumeroSala(this.numeroSala);
            gestion.guardarPartida(partida);
            mostrarMensaje("Partida guardada en la Sala " + numeroSala);
        } catch (IOException ex) {
            mostrarMensaje("No se pudo guardar la partida: " + ex.getMessage());
        }
    }

    public void cargarPartida() {
        if (!gestion.existePartida()) {
            mostrarMensaje("No hay una partida guardada");
            return;
        }
        try {
            gestion.cargarPartida(partida);
            // Cargar el nivel CSV correspondiente a la sala guardada
            this.numeroSala = partida.getNumeroSala();
            intentarCambiarSala(this.numeroSala, pianista.getPosX(), pianista.getPosY());
            proyectiles.clear();
            mostrarMensaje("Partida cargada en la Sala " + this.numeroSala);
        } catch (IOException ex) {
            mostrarMensaje("No se pudo cargar la partida: " + ex.getMessage());
        }
    }

    public void cargarPartidaGuardada() throws IOException {
        gestion.cargarPartida(partida);
        // Reconstruir el mapa de la sala al iniciar desde el menu
        this.numeroSala = partida.getNumeroSala();
        intentarCambiarSala(this.numeroSala, pianista.getPosX(), pianista.getPosY());
        proyectiles.clear(); 
    }
    
    public void setNombreJugador(String nombre) {
        partida.setJugadorNombre(nombre);
    }
 
    public void mostrarMensaje(String mensaje) {
        timer.stop();
        JOptionPane.showMessageDialog(nivelPanel, mensaje);
        teclaIzquierda = false;
        teclaDerecha = false;
        disparoPresionado = false;
        timer.start();
        nivelPanel.requestFocusInWindow(); 
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        int codigo = e.getKeyCode();
        
        // Atajos de Testeo Rápido
        if (codigo == KeyEvent.VK_F2) { // F2: Avanza de sala
            intentarCambiarSala(numeroSala + 1, 10, pianista.getPosY());
            return;
        }
        if (codigo == KeyEvent.VK_F1 && numeroSala > 1) { // F1: Retrocede de sala
            intentarCambiarSala(numeroSala - 1, 750, pianista.getPosY());
            return;
        }
        
        if (codigo == KeyEvent.VK_ESCAPE) {
            abrirMenuPausa();
            return;
        }
        
        if (codigo == KeyEvent.VK_Q) {
            boolean sePudoCambiar = pianista.cambiarInstrumento();
            if (!sePudoCambiar) {
                nivelPanel.mostrarMensajeFlotante("¡No puedo usar esto aún, debo salvar a mi compañero!");
            }
        }
        
        if (codigo == KeyEvent.VK_LEFT || codigo == KeyEvent.VK_A) {
            teclaIzquierda = true;
        }
        if (codigo == KeyEvent.VK_RIGHT || codigo == KeyEvent.VK_D) {
            teclaDerecha = true;
        }
        if (codigo == KeyEvent.VK_Z || codigo == KeyEvent.VK_J) {
            pianista.saltar();
        }
        if ((codigo == KeyEvent.VK_X || codigo == KeyEvent.VK_K) && !disparoPresionado) {
            disparoPresionado = true;
            Proyectil p = pianista.disparar();
            if (p != null) proyectiles.add(p);
        }
        if (codigo == KeyEvent.VK_G) {
            guardarPartida();
        }
        if (codigo == KeyEvent.VK_C) {
            cargarPartida();
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        int codigo = e.getKeyCode();
        if (codigo == KeyEvent.VK_LEFT || codigo == KeyEvent.VK_A) teclaIzquierda = false;
        if (codigo == KeyEvent.VK_RIGHT || codigo == KeyEvent.VK_D) teclaDerecha = false;
        if (codigo == KeyEvent.VK_X || codigo == KeyEvent.VK_K) disparoPresionado = false;
    }

    @Override
    public void keyTyped(KeyEvent e) {}    
}