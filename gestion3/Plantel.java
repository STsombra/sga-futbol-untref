package gestion3;

/**
 * Clase contenedora que gestiona la lógica del equipo de fútbol (equivalente a Comision).
 * Administra arreglos nativos fijos (1D y 2D) controlando la memoria de forma explícita 
 */
public class Plantel {
    private String nombreEquipo;
    private Jugador[] listaJugadores;
    private int cantidadJugadores; 
    private CuerpoTecnico[] listaStaff;
    private int cantidadStaff;
    private boolean libroPasesAbierto; 
    private String[][] cronogramaEntrenamientos; // Matriz de la Fase 2 (5 días x 3 turnos)

    /**
     * Instancia un plantel con límites físicos estrictos de memoria para sus componentes.
     * @param nombreEquipo Nombre identificador del equipo de fútbol.
     * @param cupoMaximoJugadores Tamaño máximo para el arreglo nativo de jugadores.
     */
    public Plantel(String nombreEquipo, int cupoMaximoJugadores) {
        this.nombreEquipo = nombreEquipo;
        this.listaJugadores = new Jugador[cupoMaximoJugadores];
        this.cantidadJugadores = 0;
        
        // Inicializamos el staff técnico con un límite fijo estándar
        this.listaStaff = new CuerpoTecnico[5];
        this.cantidadStaff = 0;
        
        this.libroPasesAbierto = true;
        
        // FASE 2: Inicializamos la matriz bidimensional (5 días de la semana por 3 turnos)
        this.cronogramaEntrenamientos = new String[5][3];
        for (int d = 0; d < 5; d++) {
            for (int t = 0; t < 3; t++) {
                this.cronogramaEntrenamientos[d][t] = "Libre";
            }
        }
    }

    /**
     * FASE 1 - ALTA: Incorpora un jugador en el arreglo nativo.
     * @param nuevo Objeto Jugador a incorporar al plantel.
     * @return true si el fichaje fue exitoso, false si falló alguna validación.
     */
    public boolean ficharJugador(Jugador nuevo) {
        if (!libroPasesAbierto) {
            System.out.println("Error: El mercado de pases está cerrado.");
            return false;
        }
        if (cantidadJugadores >= listaJugadores.length) {
            System.out.println("Error: No hay cupo en la lista de buena fe.");
            return false;
        }
        listaJugadores[cantidadJugadores] = nuevo;
        cantidadJugadores++;
        return true;
    }

    /**
     * FASE 1 - BAJA: Elimina un jugador según su dorsal y compacta la memoria.
     * @param dorsalABuscar Número de camiseta del jugador a dar de baja.
     * @return true si se eliminó con éxito, false si el identificador no existía.
     */
    public boolean rescindirContrato(int dorsalABuscar) {
        int indiceEncontrado = -1;
        int i = 0;

        // Búsqueda estructurada (SIN break) para hallar el índice
        while (i < cantidadJugadores && indiceEncontrado == -1) {
            if (listaJugadores[i] != null && listaJugadores[i].getDorsal() == dorsalABuscar) {
                indiceEncontrado = i;
            }
            i++;
        }

        if (indiceEncontrado == -1) {
            System.out.println("Error: No se encontró jugador con la dorsal " + dorsalABuscar);
            return false;
        }

        // Desplazamiento de referencias para evitar fragmentación de memoria
        for (int j = indiceEncontrado; j < cantidadJugadores - 1; j++) {
            listaJugadores[j] = listaJugadores[j + 1];
        }

        // Seteo explícito de la última referencia en null
        listaJugadores[cantidadJugadores - 1] = null;
        cantidadJugadores--;
        System.out.println("Jugador con dorsal " + dorsalABuscar + " fue dado de baja.");
        return true;
    }

    /**
     * FASE 1 - MODIFICACIÓN: Actualiza el puntaje de rendimiento de un jugador.
     * @param dorsalABuscar El identificador único (número de camiseta) a buscar.
     * @param nuevaValoracion El nuevo valor de rendimiento técnico a asignar.
     * @return true si se concretó la modificación, false si el jugador no fue hallado.
     */
    public boolean modificarValoracion(int dorsalABuscar, double nuevaValoracion) {
        boolean encontrado = false;
        int i = 0;

        // Ciclo controlado lógicamente por bandera booleana
        while (i < cantidadJugadores && !encontrado) {
            if (listaJugadores[i] != null && listaJugadores[i].getDorsal() == dorsalABuscar) {
                listaJugadores[i].setValoracion(nuevaValoracion);
                encontrado = true;
                System.out.println("Valoración de " + listaJugadores[i].getNombre() + " actualizada.");
            }
            i++;
        }

        if (!encontrado) {
            System.out.println("Error: No se encontró jugador con la dorsal " + dorsalABuscar);
        }
        return encontrado;
    }

    /**
     * FASE 2 - BÚSQUEDA LINEAL: Busca un jugador por su dorsal de forma estructurada (SIN break).
     * @param dorsalABuscar Número de camiseta que se desea localizar.
     */
    public void buscarJugadorPorDorsal(int dorsalABuscar) {
        Jugador encontrado = null;
        int i = 0;

        while (i < cantidadJugadores && encontrado == null) {
            if (listaJugadores[i] != null && listaJugadores[i].getDorsal() == dorsalABuscar) {
                encontrado = listaJugadores[i];
            }
            i++;
        }

        if (encontrado != null) {
            System.out.println("\n[Jugador Encontrado]\nNombre: " + encontrado.getNombre() + " | Valoración: " + encontrado.getValoracion());
        } else {
            System.out.println("Error: No se encontró ningún jugador con la dorsal " + dorsalABuscar);
        }
    }

    /**
     * FASE 2 - ORDENAMIENTO: Aplica el algoritmo BubbleSort de mayor a menor.
     */
    public void ordenarPorValoracion() {
        if (cantidadJugadores >= 2) {
            for (int i = 0; i < cantidadJugadores - 1; i++) {
                for (int j = 0; j < cantidadJugadores - i - 1; j++) {
                    if (listaJugadores[j].getValoracion() < listaJugadores[j + 1].getValoracion()) {
                        Jugador auxiliar = listaJugadores[j];
                        listaJugadores[j] = listaJugadores[j + 1];
                        listaJugadores[j + 1] = auxiliar;
                    }
                }
            }
            System.out.println("Plantel ordenado por rendimiento exitosamente.");
        }
    }

    /**
     * FASE 2 - MATRIZ: Asigna una actividad a la matriz bidimensional de la agenda.
     */
    public void asignarCronograma(int dia, int turno, String actividad) {
        if (dia >= 0 && dia < 5 && turno >= 0 && turno < 3) {
            cronogramaEntrenamientos[dia][turno] = actividad;
            System.out.println("Cronograma actualizado.");
        } else {
            System.out.println("Error: Coordenadas de agenda fuera de rango.");
        }
    }

    /**
     * FASE 2 - MATRIZ: Muestra el cronograma de entrenamientos en formato de tabla.
     */
    public void mostrarCronograma() {
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes"};
        String[] turnos = {"Mañana", "Tarde ", "Noche "};

        System.out.println("\n--- CRONOGRAMA DE ENTRENAMIENTOS ---");
        for (int d = 0; d < 5; d++) {
            System.out.print(dias[d] + " => ");
            for (int t = 0; t < 3; t++) {
                System.out.print("[" + turnos[t] + ": " + cronogramaEntrenamientos[d][t] + "] ");
            }
            System.out.println();
        }
    }

    /**
     * FASE 3 - SNAPSHOT: Imprime el estado del Stack y del Heap detallando las referencias null.
     */
    public void imprimirSnapshotMemoria() {
        System.out.println("\n================ SNAPSHOT DE MEMORIA ================");
        System.out.println("[STACK (Variables locales de referencia)]");
        System.out.println("miEquipo ----> apunta a la dirección del objeto Plantel en el Heap");
        
        System.out.println("\n[HEAP (Objetos dinámicos y arreglos)]");
        System.out.println("Objeto Plantel (\"" + this.nombreEquipo + "\") contiene:");
        System.out.println("  └─ listaJugadores (Arreglo de tamaño: " + listaJugadores.length + ")");
        
        for (int i = 0; i < listaJugadores.length; i++) {
            if (listaJugadores[i] != null) {
                System.out.println("     ├─ Índice [" + i + "]: Referencia activa a objeto Jugador [#" 
                                   + listaJugadores[i].getDorsal() + " " + listaJugadores[i].getNombre() + "]");
            } else {
                System.out.println("     ├─ Índice [" + i + "]: null (Memoria liberada / Espacio vacío)");
            }
        }
        System.out.println("=====================================================");
    }

    public void agregarCuerpoTecnico(CuerpoTecnico nuevo) {
        if (cantidadStaff < listaStaff.length) {
            listaStaff[cantidadStaff] = nuevo;
            cantidadStaff++;
        }
    }

    /**
     * FASE 1 - LECTURA: Lista la totalidad de los jugadores activos omitiendo nulls.
     */
    public void mostrarPlantel() {
        System.out.println("--- Plantel de " + nombreEquipo + " ---");
        if (cantidadJugadores == 0) {
            System.out.println("[Lista vacía]");
        }
        for (int i = 0; i < cantidadJugadores; i++) {
            if (listaJugadores[i] != null) {
                System.out.println("#" + listaJugadores[i].getDorsal() + " " + listaJugadores[i].getNombre() + " (Valoración: " + listaJugadores[i].getValoracion() + ")");
            }
        }
    }
}