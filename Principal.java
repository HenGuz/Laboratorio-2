//Nombre: Henry Guzmán
//Carnet: 25786
//Fecha de inicio: 05/09/2025
//Fecha de ultima modificacion: 08/09/2025
//Materia: Programación orientada a objetos
//Actividad: Laboratorio 2

import java.util.Scanner;

public class Principal {
    private Juego juego;
    private Scanner scanner;

    public Principal() {
        this.juego = new Juego();
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Principal principal = new Principal();
        principal.ejecutar();
    }

    public void ejecutar() {
        boolean salir = false;
        
        while (!salir) {
            mostrarMenuPrincipal();
            int opcion = obtenerOpcion(1, 3);
            
            switch (opcion) {
                case 1:
                    iniciarJuego();
                    break;
                case 2:
                    mostrarInstrucciones();
                    break;
                case 3:
                    salir = true;
                    System.out.println("¡Gracias por jugar!");
                    break;
            }
        }
        
        scanner.close();
    }

    private void mostrarMenuPrincipal() {
        System.out.println("=== JUEGO DE MEMORIA ===");
        System.out.println("1. Iniciar juego");
        System.out.println("2. Instrucciones");
        System.out.println("3. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private void mostrarInstrucciones() {
        System.out.println("\n=== INSTRUCCIONES ===");
        System.out.println("1. El juego consiste en encontrar parejas de emojis iguales.");
        System.out.println("2. Los jugadores se turnan para seleccionar dos casillas.");
        System.out.println("3. Si las casillas coinciden, el jugador gana un punto y juega again.");
        System.out.println("4. El juego termina cuando todas las parejas han sido encontradas.");
        System.out.println("5. Gana el jugador con más parejas encontradas.");
        System.out.println("Presione Enter para continuar...");
        scanner.nextLine();
    }

    private void iniciarJuego() {
        // Configurar jugadores
        System.out.print("Ingrese el nombre del Jugador 1: ");
        String nombre1 = scanner.nextLine();
        if (nombre1.trim().isEmpty()) nombre1 = "Jugador 1";

        System.out.print("Ingrese el nombre del Jugador 2: ");
        String nombre2 = scanner.nextLine();
        if (nombre2.trim().isEmpty()) nombre2 = "Jugador 2";
        
        Jugador jugador1 = new Jugador(nombre1, 0);
        Jugador jugador2 = new Jugador(nombre2, 0);
        
        juego.setJugador1(jugador1);
        juego.setJugador2(jugador2);
        
        // Configurar tablero
        int [] dimensiones = seleccionarDimensionesTablero();
        Tablero tablero = new Tablero(dimensiones[0], dimensiones[1]);
        juego.setTablero(tablero);
        
        // Inicializar tablero con emojis
        String[] emojis = {"☕", "😊", "⚠️", "🚀", "❤️", "⭐", "😎", "🔥"};
        
        try {
            juego.inicializarTablero(emojis);
            jugar();
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
            System.out.println("Presione Enter para continuar...");
            scanner.nextLine();
        }
    }

    private int[] seleccionarDimensionesTablero() {
        System.out.println("\nSeleccione las dimensiones del tablero:");
        System.out.println("1. 4x4 (8 parejas)");
        System.out.println("2. 6x6 (18 parejas)");
        System.out.println("3. 8x8 (32 parejas)");
        System.out.println("4. Personalizado (ingresar ancho y largo)");
        System.out.print("Opción: ");
        
        int opcion = obtenerOpcion(1, 4);

        switch (opcion) {
            case 1:
                return new int[]{4, 4};
            case 2:
                return new int[]{6, 6};
            case 3:
                return new int[]{8, 8};
            case 4:
                return obtenerDimensionesPersonalizadas();
            default:
                return new int[]{4, 4};
        }
    }

    private int[] obtenerDimensionesPersonalizadas() {
        int largo = 0, ancho = 0;
        boolean dimensionesValidas = false;
        
        while (!dimensionesValidas) {
            try {
                System.out.print("Ingrese el largo del tablero (número par, mínimo 2): ");
                largo = Integer.parseInt(scanner.nextLine());
                
                System.out.print("Ingrese el ancho del tablero (número par, mínimo 2): ");
                ancho = Integer.parseInt(scanner.nextLine());
                
                if (largo < 2 || ancho < 2) {
                    System.out.println("Error: Las dimensiones deben ser al menos 2x2");
                } else if (largo * ancho % 2 != 0) {
                    System.out.println("Error: El tablero debe tener un número par de celdas");
                } else {
                    dimensionesValidas = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor, ingrese números válidos");
            }
        }
        
        return new int[]{largo, ancho};
    }

    private void jugar() {
        boolean partidaActiva = true;
        
        while (partidaActiva && juego.getContinuar()) {
            mostrarTablero(false);
            
            Jugador jugadorActual = (juego.getTurnoActual() == 1) ? juego.getJugador1() : juego.getJugador2();
            System.out.println("\nTurno de: " + jugadorActual.getNombre());
            System.out.println("Para terminar el juego, ingrese '0' en cualquier momento");
            
            // Primer selección
            int[] primeraSeleccion = obtenerSeleccion(" primera");
            if (primeraSeleccion == null) {
                partidaActiva = false;
            } else {
                int fila1 = primeraSeleccion[0];
                int columna1 = primeraSeleccion[1];
                
                // Mostrar primera selección
                mostrarTableroConSeleccion(fila1, columna1);
                
                // Segunda selección
                int[] segundaSeleccion = obtenerSeleccion(" segunda");
                if (segundaSeleccion == null) {
                    partidaActiva = false;
                } else {
                    int fila2 = segundaSeleccion[0];
                    int columna2 = segundaSeleccion[1];
                    
                    // Verificar si es pareja
                    procesarTurno(jugadorActual, fila1, columna1, fila2, columna2);
                    
                    // Verificar si el juego terminó
                    if (juego.juegoTerminado()) {
                        partidaActiva = false;
                        mostrarResultados();
                        preguntarNuevaPartida();
                    }
                }
            }
            
            // Pequeña pausa entre turnos
            if (partidaActiva && juego.getContinuar()) {
                System.out.println("Presione Enter para continuar...");
                scanner.nextLine();
            }
        }
        
        if (!partidaActiva && !juego.juegoTerminado()) {
            System.out.println("Juego terminado por el usuario.");
            mostrarResultados();
        }
    }

    private void procesarTurno(Jugador jugadorActual, int fila1, int columna1, int fila2, int columna2) {
        if (juego.sonPareja(fila1, columna1, fila2, columna2)) {
            System.out.println("¡Encontraste una pareja!");
            jugadorActual.incrementarPuntos();
            juego.marcarComoEmparejada(fila1, columna1);
            juego.marcarComoEmparejada(fila2, columna2);
            
            // Mostrar tablero actualizado
            mostrarTablero(false);
        } else {
            System.out.println("No es una pareja. Turno del siguiente jugador.");
            juego.cambiarTurno();
        }
    }

    private int[] obtenerSeleccion(String ordinal) {
    int fila = -1, columna = -1;
    boolean seleccionValida = false;
    
    while (!seleccionValida) {
        boolean errorEncontrado = false;
        
        try {
            System.out.print("Ingrese la fila de la" + ordinal + " selección (0 para terminar): ");
            String inputFila = scanner.nextLine();
            
            // Verificar si el usuario quiere terminar el juego
            if (inputFila.equals("0")) {
                return null;
            }
            
            fila = Integer.parseInt(inputFila) - 1;
            
            System.out.print("Ingrese la columna de la" + ordinal + " selección (0 para terminar): ");
            String inputColumna = scanner.nextLine();
            
            // Verificar si el usuario quiere terminar el juego
            if (inputColumna.equals("0")) {
                return null;
            }
            
            columna = Integer.parseInt(inputColumna) - 1;
            
            // Validar rango de fila
            if (fila < 0 || fila >= juego.getTablero().getLargo()) {
                System.out.println("Error: Fila fuera de rango. Debe estar entre 1 y " + juego.getTablero().getLargo());
                errorEncontrado = true;
            }
            
            // Validar rango de columna (solo si no hubo error en fila)
            if (!errorEncontrado && (columna < 0 || columna >= juego.getTablero().getAncho())) {
                System.out.println("Error: Columna fuera de rango. Debe estar entre 1 y " + juego.getTablero().getAncho());
                errorEncontrado = true;
            }
            
            // Validar celda (solo si no hubo error en rangos)
            if (!errorEncontrado && !juego.validarCelda(fila, columna)) {
                System.out.println("Error: La celda ya está emparejada o no es válida");
                errorEncontrado = true;
            }
            
            // Si no hubo errores, la selección es válida
            if (!errorEncontrado) {
                seleccionValida = true;
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Por favor, ingrese un número válido");
        }
    }
    
    return new int[]{fila, columna};
}

    private void mostrarTablero(boolean mostrarTodo) {
        Celda[][] celdas = juego.getTablero().getCeldas();
        int largo = juego.getTablero().getLargo();
        int ancho = juego.getTablero().getAncho();
        
        System.out.println("\n=== TABLERO ===");
        
        // Imprimir números de columnas
        System.out.print("   ");
        for (int j = 0; j < ancho; j++) {
            System.out.print(" " + (j + 1) + "  ");
        }
        System.out.println();
        
        // Imprimir separador
        System.out.print("  +");
        for (int j = 0; j < ancho; j++) {
            System.out.print("---+");
        }
        System.out.println();
        
        // Imprimir filas
        for (int i = 0; i < largo; i++) {
            System.out.print((i + 1) + " |");
            for (int j = 0; j < ancho; j++) {
                Celda celda = celdas[i][j];
                if (mostrarTodo || celda.getEmparejada()) {
                    System.out.print(" " + celda.getSimbolo() + " |");
                } else {
                    System.out.print(" ░░ |");
                }
            }
            System.out.println();
            
            // Imprimir separador
            System.out.print("  +");
            for (int j = 0; j < ancho; j++) {
                System.out.print("---+");
            }
            System.out.println();
        }
    }

    private void mostrarTableroConSeleccion(int filaSeleccionada, int columnaSeleccionada) {
        Celda[][] celdas = juego.getTablero().getCeldas();
        int largo = juego.getTablero().getLargo();
        int ancho = juego.getTablero().getAncho();
        
        System.out.println("\n=== TABLERO ===");
        
        // Imprimir números de columnas
        System.out.print("   ");
        for (int j = 0; j < ancho; j++) {
            System.out.print(" " + (j + 1) + "  ");
        }
        System.out.println();
        
        // Imprimir separador
        System.out.print("  +");
        for (int j = 0; j < ancho; j++) {
            System.out.print("---+");
        }
        System.out.println();
        
        // Imprimir filas
        for (int i = 0; i < largo; i++) {
            System.out.print((i + 1) + " |");
            for (int j = 0; j < ancho; j++) {
                Celda celda = celdas[i][j];
                if (celda.getEmparejada() || (i == filaSeleccionada && j == columnaSeleccionada)) {
                    System.out.print(" " + celda.getSimbolo() + " |");
                } else {
                    System.out.print(" ░░ |");
                }
            }
            System.out.println();
            
            // Imprimir separador
            System.out.print("  +");
            for (int j = 0; j < ancho; j++) {
                System.out.print("---+");
            }
            System.out.println();
        }
    }

    private void mostrarResultados() {
        System.out.println("\n=== RESULTADOS ===");
        System.out.println(juego.getJugador1().getNombre() + ": " + juego.getJugador1().getPuntos() + " puntos");
        System.out.println(juego.getJugador2().getNombre() + ": " + juego.getJugador2().getPuntos() + " puntos");
        
        Jugador ganador = juego.obtenerGanador();
        if (ganador != null) {
            System.out.println("¡¡¡" + ganador.getNombre() + " es el ganador!!!");
        } else {
            System.out.println("¡Empate!");
        }
    }

    private void preguntarNuevaPartida() {
        System.out.print("\n¿Desea jugar otra partida? (s/n): ");
        String respuesta = scanner.nextLine().toLowerCase();
        
        if (respuesta.equals("s") || respuesta.equals("si")) {
            juego.reiniciarJuego();
            iniciarJuego();
        } else {
            juego.setContinuar(false);
        }
    }

    private int obtenerOpcion(int min, int max) {
        int opcion = -1;
        boolean valida = false;
        
        while (!valida) {
            try {
                opcion = Integer.parseInt(scanner.nextLine());
                if (opcion >= min && opcion <= max) {
                    valida = true;
                } else {
                    System.out.print("Por favor, ingrese una opción entre " + min + " y " + max + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Por favor, ingrese un número válido: ");
            }
        }
        return opcion;
    }
}