//Nombre: Henry Guzmán
//Carnet: 25786
//Fecha de inicio: 05/09/2025
//Fecha de ultima modificacion: 08/09/2025
//Materia: Programación orientada a objetos
//Actividad: Laboratorio 2

//Clase que sirve como acceso a los distintos puntos del tablero para el jugador.
public class Celda {
    //Atributos
    private String simbolo;
    private boolean emparejada;
    private int[] posicion;
    
    //Constructores
    public Celda(String simbolo, boolean emparejada){
        this.simbolo = simbolo;
        this.emparejada = emparejada;
        this.posicion = new int[2];
    }

    //Setters
    public void setSimbolo(String simbolo){
        this.simbolo = simbolo;
    }
    public void setEmparejada(boolean emparejada) {
        this.emparejada = emparejada;
    }
    public void setPosicion(int[] posicion) {
        this.posicion = posicion;
    }

    //Getters
    public String getSimbolo(){
        return simbolo;
    }
    public boolean getEmparejada(){
        return emparejada;
    }
    public int[] getPosicion() {
        return posicion;
    }
}