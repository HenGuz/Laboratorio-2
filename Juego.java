//Nombre: Henry Guzmán
//Carnet: 25786
//Fecha de inicio: 05/09/2025
//Fecha de ultima modificacion: 08/09/2025
//Materia: Programación orientada a objetos
//Actividad: Laboratorio 2

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//Clase que sirve como el controlador principal de todo el programa.
public class Juego {
    //Atributos
    private Jugador jugador1;
    private Jugador jugador2;
    private Tablero tablero;
    private boolean continuar;
    private int turnoActual;

    //Constructores
    public Juego() {
        this.continuar = true;
        this.turnoActual = 1;
    }

    //Setters
    public void setJugador1(Jugador jugador1) {
        this.jugador1 = jugador1;
    }
    public void setJugador2(Jugador jugador2) {
        this.jugador2 = jugador2;
    }
    public void setTablero(Tablero tablero) {
        this.tablero = tablero;
    }
    public void setContinuar(boolean continuar) {
        this.continuar = continuar;
    }

    //Getters
    public Jugador getJugador1() {
        return jugador1;
    }
    public Jugador getJugador2() {
        return jugador2;
    }
    public Tablero getTablero() {
        return tablero;
    }
    public boolean getContinuar() {
        return continuar;
    }
    public int getTurnoActual() {
        return turnoActual;
    }

    //Cambia el turno al siguiente jugador.
    public void cambiarTurno() {
        turnoActual = (turnoActual == 1) ? 2 : 1;
    }

    //Inicializa el tablero con simbolos aleatorios.
    public void inicializarTablero(String[] emojis) {
        int largo = tablero.getLargo();
        int ancho = tablero.getAncho();
        int totalCeldas = largo * ancho;
        
        //Validar que el tablero tenga número par de celdas.
        if (totalCeldas % 2 != 0) {
            throw new IllegalArgumentException("El tablero debe tener un número par de celdas");
        }

        // Crear lista de emojis duplicados para las parejas.
        List<String> simbolos = new ArrayList<>();
        for (int i = 0; i < totalCeldas / 2; i++) {
            String emoji = emojis[i % emojis.length];
            simbolos.add(emoji);
            simbolos.add(emoji);
        }
        
        // Mezclar los emojis para la colocacion aleatoria.
        Collections.shuffle(simbolos);
        
        //Crear y asignar celdas al tablero.
        Celda[][] celdas = new Celda[largo][ancho];
        int index = 0;
        for (int i = 0; i < largo; i++) {
            for (int j = 0; j < ancho; j++) {
                celdas[i][j] = new Celda(simbolos.get(index), false);
                celdas[i][j].setPosicion(new int[]{i, j});
                index++;
            }
        }
        
        tablero.setCeldas(celdas);
    }

    //Valida si una celda puede ser seleccionada.
    public boolean validarCelda(int fila, int columna) {
        if (fila < 0 || fila >= tablero.getLargo() || columna < 0 || columna >= tablero.getAncho()) {
            return false;
        }
        
        //Validar que la celda no esté ya emparejada.
        Celda celda = tablero.getCeldas()[fila][columna];
        return !celda.getEmparejada();
    }

    //Veficar que las dos celdas selecccionadas formen una pareja.
    public boolean sonPareja(int fila1, int columna1, int fila2, int columna2) {
        Celda celda1 = tablero.getCeldas()[fila1][columna1];
        Celda celda2 = tablero.getCeldas()[fila2][columna2];
        
        return celda1.getSimbolo().equals(celda2.getSimbolo());
    }

    //Macar una celda como emparejada.
    public void marcarComoEmparejada(int fila, int columna) {
        Celda celda = tablero.getCeldas()[fila][columna];
        celda.setEmparejada(true);
    }

    //Verificar si el juego ha terminado.
    public boolean juegoTerminado() {
        Celda[][] celdas = tablero.getCeldas();
        for (int i = 0; i < tablero.getLargo(); i++) {
            for (int j = 0; j < tablero.getAncho(); j++) {
                if (!celdas[i][j].getEmparejada()) {
                    return false;
                }
            }
        }
        return true;
    }

    //Determinar el ganador del juego.
    public Jugador obtenerGanador() {
        if (jugador1.getPuntos() > jugador2.getPuntos()) {
            return jugador1;
        } else if (jugador2.getPuntos() > jugador1.getPuntos()) {
            return jugador2;
        } else {
            return null; // Empate
        }
    }

    //Reiniciar el juego para una nueva partida.
    public void reiniciarJuego() {
        jugador1.setPuntos(0);
        jugador2.setPuntos(0);
        turnoActual = 1;
        continuar = true;
    }
}