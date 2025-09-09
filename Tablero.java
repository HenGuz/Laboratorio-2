//Nombre: Henry Guzmán
//Carnet: 25786
//Fecha de inicio: 05/09/2025
//Fecha de ultima modificacion: 08/09/2025
//Materia: Programación orientada a objetos
//Actividad: Laboratorio 2

//Clase que sirve como espacio en el que se desarrollan las acciones de los jugadores.
public class Tablero {
    //Atributos
    private int largo;
    private int ancho;
    private Celda[][] celdas;

    //Constructores
    public Tablero(int largo, int ancho) {
        this.largo = largo;
        this.ancho = ancho;
        this.celdas = new Celda[largo][ancho];
    }

    //Setters
    public void setCeldas(Celda[][] celdas) {
        this.celdas = celdas;
    }

    //Getters
    public int getLargo() {
        return largo;
    }
    public int getAncho() {
        return ancho;
    }
    public Celda[][] getCeldas() {
        return celdas;
    }
}