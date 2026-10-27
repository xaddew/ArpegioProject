package modelo.jugadores;

public abstract class IntegranteBanda {
    
    private String nombre;
    private int vida;
    private int posX;
    private int posY;
    private int ancho;
    private int alto;
    private int velocidadX;
    private int velocidadY;
    private boolean enSuelo;
    private boolean rescatado;

    public IntegranteBanda(String nombre, int vida, int posX, int posY, int ancho, int alto, int velocidadX, int velocidadY, boolean enSuelo, boolean rescatado) {
        this.setNombre(nombre);
        this.setVida(vida);
        this.setPosX(posX);
        this.setPosY(posY);
        this.ancho = 40;        //estas son las dimensiones del personaje que maneja el jugador
        this.alto = 60;
        this.velocidadX = 0;    //la velocidad está en 0 por su posición base sin movimiento
        this.velocidadY = 0;
        this.enSuelo = false;
        this.setRescatado(rescatado);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre != null && !nombre.trim().isEmpty()) { //recordar que trim() sirve guardar texto sin espacios en blanco
            this.nombre = nombre;
        }
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        if(vida >= 0) {
            this.vida = vida;
        }
    }

    public int getPosX() {
        return posX;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public int getPosY() {
        return posY;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public int getVelocidadX() {
        return velocidadX;
    }

    public void setVelocidadX(int velocidadX) {
        this.velocidadX = velocidadX;
    }

    public int getVelocidadY() {
        return velocidadY;
    }

    public void setVelocidadY(int velocidadY) {
        this.velocidadY = velocidadY;
    }

    public boolean isEnSuelo() {
        return enSuelo;
    }

    public boolean isRescatado() {
        return rescatado;
    }

    public void setRescatado(boolean rescatado) {
        this.rescatado = rescatado;
    }
    // ancho, alto y enSuelo no agregué setters pq no hace falta modificar el valor de ninguno de esos.
    
    public abstract void mover();       //el asbtract de mover que debe heredarse en todos los personajes jugables
    
    public void aplicarGravedad(int nivelSuelo) {
        if(!enSuelo) {
            velocidadY += 1;            //si el jugador esta en el suelo, su velocidad de caida aumenta gradualmente
        }
        posY += velocidadY;             //la posY se ve afectada por la velocidadY, por lo tanto hay que pasarle esa info
        
        if(posY + alto >= nivelSuelo) {
            posY = nivelSuelo - alto;   //esta funcion corrige la pos para que quede apoyado sobre el suelo
            velocidadY = 0;             //indica que se detuvo la caida
            enSuelo = true;             //y marca que tocó el suelo (es una flag para que pueda volver a saltar además)
        }
    }
    
    public void saltar() {              
        if(enSuelo) {                   //primero pregunta si puede saltar, en caso que no
            velocidadY = -15;           //le sumamos una velocidad negativa para que no salte, así como un cooldown
            enSuelo = false;            //y cambia a false pq se despegó del piso
        }
    }//igual basicamente es una regla de que no haya un salto en medio de un salto y además que se respete que cada salto es después de tocar el suelo
    
}
