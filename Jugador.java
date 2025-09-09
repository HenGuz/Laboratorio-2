//Nombre: Henry Guzmán
//Carnet: 25786
//Fecha de inicio: 05/09/2025
//Fecha de ultima modificacion: 08/09/2025
//Materia: Programación orientada a objetos
//Actividad: Laboratorio 2

//Clase que sirve como almacenamiento para guardar datos de los usuarios que usan el programa.
public class Jugador {
    //Atributos
    private String nombre;
    private int puntos;

    //Constructores
    public Jugador(String nombre, int puntos) {
        this.nombre = nombre;
        this.puntos = puntos;
    }

    //Setters
    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    //Getters
    public String getNombre() {
        return nombre;
    }
    public int getPuntos() {
        return puntos;
    }

    //Incrementa la puntuación del jugador en 1 punto. Se usa cuando el jugador encuentra una pareja.
    public void incrementarPuntos() {
        this.puntos++;
    }
}