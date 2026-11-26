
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
import modelo.gestores.GestorNivel.ContenidoNivel;
import vista.PausaMenu;
import modelo.enemigos.Enemigo;
import modelo.enemigos.EnemigoMenor;
import modelo.escenario.Palanca;
import modelo.escenario.PlataformaMovil;

public class JuegoControlador implements KeyListener, ActionListener {
    
    private Pianista pianista;
    private NivelPanel nivelPanel;
    private ArrayList<Proyectil> proyectiles;
    private ArrayList<Enemigo> enemigos;
    
    //tipos de bloques
    private ArrayList<Rectangle> plataformas;
    private ArrayList<Rectangle> bloquesDanio;
    private ArrayList<Rectangle> bloquesMuerte;
    private ArrayList<Rectangle> monedas;
    private ArrayList<PlataformaMovil> plataformasMoviles;
    private ArrayList<Palanca> palancas;
    private ArrayList<Rectangle> puertas;
    
    private Timer timer;
    
    //Declaramos los atributos para el guardado y carga de la partida
    private Partida partida;
    private GestionArchivo gestion;
    
    // Menu de pausa
    private JLayeredPane capas;
    private PausaMenu pausa;
    
    private boolean teclaIzquierda;      //la implementación de estos booleans me fixean el error de
    private boolean teclaDerecha;        //intercambio de velocidad al anternar entre izq y der
    private boolean disparoPresionado;
    
    private int contadorTicks = 0;
    private int tiempoSegundos = 0;
    
    //coords de la matriz de salas
    private int numeroSala = 6;
    private final int maxSalas = 20;     //LIMITE DE SALAS PARA TERMINAR EL JUEGO
    private final String rutaBase = "assets/niveles/";

    public JuegoControlador(Pianista pianista, NivelPanel nivelPanel,JLayeredPane capas,PausaMenu pausa) {
        this.pianista = pianista;
        this.nivelPanel = nivelPanel;
        
        //carga de la sala inicial
        ContenidoNivel datosIniciales = GestorNivel.cargarNivel(obtenerRutaSala(numeroSala));
        //ContenidoNivel datosIniciales = GestorNivel.cargarNivel("assets/niveles/sala1.csv");
        this.plataformas = datosIniciales.plataformas;
        this.bloquesDanio = datosIniciales.bloquesDanio;
        this.bloquesMuerte = datosIniciales.bloquesMuerte;
        this.monedas = datosIniciales.monedas;
        this.plataformasMoviles = datosIniciales.plataformasMoviles;
        this.palancas = datosIniciales.palancas;
        
        this.proyectiles = new ArrayList<>();
        this.enemigos = new ArrayList<>();
        generarEnemigosDesdeNivel(datosIniciales.spawnsEnemigos);
        this.nivelPanel.setEnemigos(this.enemigos);
        this.disparoPresionado = false;
        
        //ajustes de partida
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
        
        this.nivelPanel.addKeyListener(this);
        this.nivelPanel.setFocusable(true);
        this.nivelPanel.requestFocusInWindow();
        
        //esto permite que el controlador tenga acceso al JPanel
        this.capas = capas;
        this.pausa = pausa;
        
        this.timer = new Timer(16, this);
    }

    public void setEnemigos(ArrayList<Enemigo> enemigos) {
        this.enemigos = enemigos;
    }
    
    
    public void iniciarJuego() {
        this.timer.start();      //timer de 16mil seg
    }
    
    public void abrirMenuPausa() {
        if (pausa != null && pausa.isVisible()) {
            return;
        }

        timer.stop();

        teclaIzquierda = false;
        teclaDerecha = false;
        disparoPresionado = false;

        pausa.mostrar();
        capas.repaint();
    }
    
    public void continuarJuego(){
        if(pausa != null) {
            pausa.cerrar();
        }
        
        teclaDerecha = false;
        teclaIzquierda = false;
        
        disparoPresionado = false;
        
        timer.start();
        nivelPanel.requestFocusInWindow();
    }
    
    public void salirJuego(){
        timer.stop();
        java.awt.Window ventana = javax.swing.SwingUtilities.getWindowAncestor(nivelPanel);
        if (ventana != null){
            ventana.dispose();
        }
    }
    
    public void reiniciarJuego(){
        
        timer.stop();
        
        //restaura la vida del pianista 
        if(pianista != null) {
            pianista.reiniciar();
            pianista.setVida(pianista.getVidaMax());
        }
        
        //restaura stats
        if(partida != null) {
            partida.reiniciar();
        }
        
        numeroSala = 1; //Volvemos a la primera sala
        
        ContenidoNivel datos = GestorNivel.cargarNivel(obtenerRutaSala(numeroSala));
        this.plataformas = datos.plataformas;
        this.bloquesDanio = datos.bloquesDanio;
        this.bloquesMuerte = datos.bloquesMuerte;
        this.monedas = datos.monedas;
        this.plataformasMoviles = datos.plataformasMoviles;
        this.palancas = datos.palancas;
        
        
        this.nivelPanel.setPlataformas(this.plataformas);
        this.nivelPanel.setBloquesDanio(this.bloquesDanio);
        this.nivelPanel.setBloquesMuerte(this.bloquesMuerte);
        this.nivelPanel.setMonedas(this.monedas);
        this.nivelPanel.setPlataformasMoviles(this.plataformasMoviles);
        this.nivelPanel.setPalancas(this.palancas);
        this.nivelPanel.setPuertas(this.puertas);
        
        //Eliminamos los proyectiles anteriores
        proyectiles.clear();
        generarEnemigosDesdeNivel(datos.spawnsEnemigos);
        
        //Se reestablecen la teclas
        teclaDerecha = false;
        teclaIzquierda = false;
        disparoPresionado = false;
        
        //Se cierra el menu de pausa
        if(pausa != null) {
            pausa.cerrar();
        }
        
        nivelPanel.repaint();
        nivelPanel.requestFocusInWindow();
                
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ArrayList<Rectangle> fijasYPuertas = obtenerPlataformasFijasYPuertas();
        actualizarPlataformasMoviles(); 
        ArrayList<Rectangle> todasLasPlataformas  = obtenerTodasLasPlataformas();
        comprobarInteraccionPalancas();
        
        actualizarMovimientoJugador();
        pianista.moverX(fijasYPuertas);
        pianista.aplicarGravedad(nivelPanel.getSueloY(), fijasYPuertas);
        
        actualizarProyectiles();
        actualizarEnemigos();
        
        comprobarColisionTrampas();
        comprobarColisionEnemigosJugador();
        comprobarColisionesProyectilesEnemigos();
        comprobarRecolectarMonedas();
        comprobarInteraccionPalancas();
        comprobarCambiosSala(); //verificacion si es que cruzó algun borde

        this.nivelPanel.setPuntaje(partida.getPuntajeActual());
        
        actualizarProyectiles();
        comprobarColisionesProyectilesEnemigos();
        actualizarEnemigos();
        
        contadorTicks++;
        if (contadorTicks >= 62) {
            tiempoSegundos++;
            contadorTicks = 0;
        }
        this.nivelPanel.setTiempoSegundos(tiempoSegundos);
        
        nivelPanel.repaint();
    }
    
    private void actualizarEnemigos() {
        if (enemigos == null) {
            return;
        }

        for (Enemigo enemigo : enemigos) {
            if (enemigo.estaVivo()) {
                // Se le pasan las plataformas y bloques de daño para que reaccione a ellos
                enemigo.mover(plataformas, bloquesDanio);
            }
        }
    }
    
    private void comprobarInteraccionPalancas() {
        if (pianista == null || !pianista.estaVivo() || palancas == null) return;

        Rectangle hitbox = pianista.getHitbox();

        for (Palanca p : palancas) {
            if (hitbox.intersects(p.getHitbox())) {
                if (!p.estaActivada()) {
                    p.setActivada(true); // Cambia el estado a encendido
                    System.out.println("¡Palanca activada!");

                    // AQUÍ PUEDES AGREGAR EL EFECTO DESEADO:
                    // Ejemplo: Desbloquear un pasadizo, hacer sonar un efecto o modificar plataformas
                }
            }
        }
    }
    
    private void comprobarColisionTrampas() {
        if(pianista == null || !pianista.estaVivo()) {
            return;
        }
        
        Rectangle hitbox = pianista.getHitbox();
        
        //bloques tipo 2 (danio)
        if(bloquesDanio != null) {
            for(Rectangle b : bloquesDanio) {
                if(hitbox.intersects(b)) {
                    if(!pianista.esInvulnerable()) {
                        pianista.recibirDanio(1);
                        pianista.setVelocidadY(-7); 
                    }
                    break;
                }
            }
        }
        //bloques tipo 3 (muerte)
        if(bloquesMuerte != null) {
            for(Rectangle b : bloquesMuerte) {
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
        
        //derecha -> avanzar horizontal
        if(pianista.getPosX() >= 800 - anchoJugador) {
            if(numeroSala >= maxSalas) {
                mostrarVictoria();
            }
            else {
                intentarCambiarSala(numeroSala + 1, 10, pianista.getPosY());
            }
        }
        
        //izquierda -> retroceder horizontal
        else if (pianista.getPosX() <= 0) {
            if(numeroSala > 1) {
                intentarCambiarSala(numeroSala - 1, 800 - anchoJugador - 10, pianista.getPosY());
            }
            else {
                pianista.setPosX(0);
            }
        }
    }
    
    private void mostrarVictoria() {
        timer.stop();
        JOptionPane.showMessageDialog(nivelPanel, "  ¡Has terminado Arpegio! \n       ¡Gracias por Jugar!","GAME OVER", JOptionPane.INFORMATION_MESSAGE);
        reiniciarJuego();
    }
    
    private void comprobarColisionesProyectilesEnemigos(){
        for (int i = proyectiles.size() - 1 ; i >=0;i--){ //Recorremos los proyectiles desde el último hasta el primero.
            Proyectil proyectil = proyectiles.get(i); //pbtenemos el proyectil actual
            
            if (!proyectil.isActivo()){
                continue;
            }
            
            for (Enemigo enemigo : enemigos){
                if (enemigo.estaVivo() && proyectil.getHitbox().intersects(enemigo.getHitBox())){ 
                    enemigo.recibirDanio(proyectil.getDanio());
                    System.out.println("Vida del enemigo: " + enemigo.getVida());
                    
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
                // Se crea un EnemigoMenor en cada coordenada '4' encontrada en el CSV
                this.enemigos.add(new EnemigoMenor(p.x, p.y));
            }
        }

        this.nivelPanel.setEnemigos(this.enemigos);
    }
    
    private void comprobarColisionEnemigosJugador() {
        if (pianista == null || !pianista.estaVivo() || enemigos == null) {
            return;
        }

        Rectangle hitbox = pianista.getHitbox();

        for (Enemigo e : enemigos) {
            if (e.estaVivo() && hitbox.intersects(e.getHitBox())) {
                if (!pianista.esInvulnerable()) {
                    pianista.recibirDanio(1);
                    pianista.setVelocidadY(-7); // impulso hacia arriba al recibir golpe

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
    
    private void comprobarRecolectarMonedas() {
        if (pianista == null || !pianista.estaVivo() || monedas == null) {
            return;
        }

        Rectangle hitbox = pianista.getHitbox();

        // Recorremos la lista de monedas desde la última hasta la primera
        for (int i = monedas.size() - 1; i >= 0; i--) {
            Rectangle m = monedas.get(i);

            // Si el Pianista toca la moneda
            if (hitbox.intersects(m)) {
                partida.sumarPuntaje(100); // Suma 100 puntos al contador general
                monedas.remove(i);        // Elimina la moneda de la lista (desaparece)
                break;                    // Procesa una moneda por ciclo
            }
        }
    }
    private boolean hayPalancaActivada() {
        if (palancas != null) {
            for (Palanca p : palancas) {
                if (p.estaActivada()) {
                    return true;
                }
            }
        }
        return false;
    }

    // Modificación en obtenerTodasLasPlataformas():
    private ArrayList<Rectangle> obtenerTodasLasPlataformas() {
        ArrayList<Rectangle> todas = new ArrayList<>();

        // A. Plataformas fijas sólidas (ID 1)
        if (plataformas != null) {
            todas.addAll(plataformas);
        }

        // B. Puertas (ID 9): SI LA PALANCA NO ESTÁ ACTIVADA, ACTÚAN COMO PAREDES SÓLIDAS
        if (!hayPalancaActivada() && puertas != null) {
            todas.addAll(puertas);
        }

        // C. Plataformas móviles (IDs 7 y 8)
        if (plataformasMoviles != null) {
            for (PlataformaMovil pm : plataformasMoviles) {
                if (pm != null) {
                    todas.add(pm.getHitbox());
                }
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
            
            this.nivelPanel.setPlataformas(this.plataformas);
            this.nivelPanel.setBloquesDanio(this.bloquesDanio);
            this.nivelPanel.setBloquesMuerte(this.bloquesMuerte);
            this.nivelPanel.setMonedas(this.monedas);
            this.nivelPanel.setPlataformasMoviles(this.plataformasMoviles);
            this.nivelPanel.setPalancas(this.palancas);
            this.nivelPanel.setPuertas(this.puertas);
            
            this.proyectiles.clear();
            
            this.pianista.setPosX(nuevaPosX);
            this.pianista.setPosY(nuevaPosY);
            
            generarEnemigosDesdeNivel(datosNivel.spawnsEnemigos);
            System.out.println("Transicion exitosa a: " + rutaNueva);
        }
        else {
            if(pianista.getPosX() >= 800 - pianista.getAncho()) {
                pianista.setPosX((800 - pianista.getAncho()));
            }
        }
    }
    
    private void actualizarMovimientoJugador() {
        if(teclaIzquierda && !teclaDerecha) {
            pianista.setVelocidadX(-5);
        }
        else if (teclaDerecha && !teclaIzquierda) {
            pianista.setVelocidadX(5);
        }
        else {
            pianista.setVelocidadX(0);
        }
    }
    
    private void actualizarProyectiles() {
        for (int i = proyectiles.size() - 1; i >= 0; i--) {
            Proyectil p = proyectiles.get(i);
            if (p.isActivo()) {
                p.mover();
            }
            else {
                proyectiles.remove(i);
            }
        }
    }
    
    // 1. Obtiene únicamente plataformas fijas y puertas (sin meter las móviles para evitar conflictos laterales)
    private ArrayList<Rectangle> obtenerPlataformasFijasYPuertas() {
        ArrayList<Rectangle> fijas = new ArrayList<>();
        if (plataformas != null) {
            fijas.addAll(plataformas);
        }
        if (!hayPalancaActivada() && puertas != null) {
            fijas.addAll(puertas);
        }
        return fijas;
    }
    
    private void actualizarPlataformasMoviles() {
        if (plataformasMoviles == null || pianista == null || !pianista.estaVivo()) return;

        ArrayList<Rectangle> plataformasFijas = obtenerPlataformasFijasYPuertas();

        for (PlataformaMovil pm : plataformasMoviles) {
            if (pm == null) continue;

            // 1. Mover la plataforma (comprobando rebote contra plataformas fijas)
            pm.actualizar(plataformasFijas);

            int px = pianista.getPosX();
            int py = pianista.getPosY();
            int pw = pianista.getAncho();
            int ph = pianista.getAlto();

            // Solape horizontal entre el Pianista y la Plataforma
            boolean solapeX = (px + pw > pm.getPosX() + 2) && (px < pm.getPosX() + pm.getAncho() - 2);

            // Posición del pie del Pianista respecto al techo de la plataforma
            int pieJugador = py + ph;
            boolean cercaDelTecho = (pieJugador >= pm.getPosY() - 8) && (pieJugador <= pm.getPosY() + 12);

            // CASO A: JUGADOR CAYENDO O PARADO SOBRE LA PLATAFORMA (Velocidad Y >= 0)
            if (solapeX && cercaDelTecho && pianista.getVelocidadY() >= 0) {
                pianista.setPosX(px + pm.getDeltaX());
                pianista.setPosY(pm.getPosY() - ph); // Adherido exacto a la superficie
                pianista.setVelocidadY(0);
                pianista.setEnSuelo(true);
                pianista.aterrizar(); // Restablece los saltos (saltosRealizados = 0)
            } 
            // CASO B: JUGADOR SALTANDO DESDE ABAJO (Velocidad Y < 0)
            else if (pianista.getVelocidadY() < 0) {
                // VALIDACIÓN DE SALTO: Solo choca por abajo si el cuerpo está por DEBAJO del techo de la plataforma
                boolean vieneDesdeAbajo = (py >= pm.getPosY() + 10);

                if (vieneDesdeAbajo && pianista.getHitbox().intersects(pm.getHitbox())) {
                    pianista.setVelocidadY(0);
                    pianista.setPosY(pm.getPosY() + pm.getAlto()); // Rebotar hacia abajo
                }
            }
        }
    }
    
    
    public void guardarPartida(){
        try{
            gestion.guardarPartida(partida);
            mostrarMensaje("Partida guardada");
            
        }catch(IOException ex){
            mostrarMensaje("No se pudo guardar la partida: " + ex.getMessage());
        }
    }
    
    public void cargarPartida(){
        if(!gestion.existePartida()){
            mostrarMensaje("No hay una partida guardada");
            return;
        }
        try{
            gestion.cargarPartida(partida);
            proyectiles.clear();
            mostrarMensaje("Partida cargada");
            
        }catch(IOException ex){
            mostrarMensaje("No se pudo cargar la partida: " + ex.getMessage());
        }
    }
    
    //Asigna el nombre al jugador (lanza IllegalA si no es valido
    public void setNombreJugador(String nombre){
        partida.setJugadorNombre(nombre);
    }
    
    //Carga la partida guardada sin mostrar aviso (solo se usa desde la pantalla de inicio)
    public void cargarPartidaGuardada() throws IOException{
        gestion.cargarPartida(partida);
        proyectiles.clear(); 
    }
 
    public void mostrarMensaje(String mensaje){
        timer.stop(); //Pausa mientras se ve el mensaje
        JOptionPane.showMessageDialog(nivelPanel, mensaje);
        teclaIzquierda = false; //Se pudo soltar la tecla mientras estaba el dialogo
        
        teclaDerecha = false;
        disparoPresionado = false;
        timer.start();
        nivelPanel.requestFocusInWindow(); 
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        int codigo = e.getKeyCode();
        
        if (codigo == KeyEvent.VK_ESCAPE) {
            abrirMenuPausa();
            return;
        }
        
        if (codigo == KeyEvent.VK_Q) {
            boolean sePudoCambiar = pianista.cambiarInstrumento(numeroSala);

            if (!sePudoCambiar) {
                nivelPanel.mostrarMensajeFlotante("¡No puedo usar esto aún, debo salvar a mi compañero!");
            }
        }
        
        if(codigo == KeyEvent.VK_LEFT || codigo == KeyEvent.VK_A) {     //botones de izquierda
            teclaIzquierda = true;
        }
        
        if(codigo == KeyEvent.VK_RIGHT || codigo == KeyEvent.VK_D) {    //botones de derecha
            teclaDerecha = true;
        }
        
        if(codigo == KeyEvent.VK_Z || codigo == KeyEvent.VK_J) {   //botones de salto
            pianista.saltar();
        }
        
        if((codigo == KeyEvent.VK_X || codigo == KeyEvent.VK_K) && !disparoPresionado) {    //botones de disparo
            disparoPresionado = true;
            Proyectil p = pianista.disparar();
            if(p != null) {
                proyectiles.add(p);
            }
        }
        //Implementamos los botones para guardar y cargar partida
        if (codigo == KeyEvent.VK_G){
            guardarPartida();
        }
        if (codigo == KeyEvent.VK_C){
            cargarPartida();
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        int codigo = e.getKeyCode();
        
        if(codigo == KeyEvent.VK_LEFT || codigo == KeyEvent.VK_A) {
            teclaIzquierda = false;
        }
        if(codigo == KeyEvent.VK_RIGHT || codigo == KeyEvent.VK_D) {
            teclaDerecha = false;
        }
        if(codigo == KeyEvent.VK_X || codigo == KeyEvent.VK_K) {
            disparoPresionado = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    
    }    
}

