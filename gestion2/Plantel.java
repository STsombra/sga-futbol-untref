package gestion2;

/**
 * Clase contenedora que gestiona la lógica del equipo de fútbol (equivalente a Comision).
 * Administra arreglos nativos fijos (1D y 2D) controlando la memoria sin usar la sentencia break.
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
     * Instancia un plantel con límites físicos estrictos de memoria.
     * @param nombreEquipo Nombre identificador del equipo.
     * @param cupoMaximoJugadores Tamaño máximo para el arreglo nativo de jugadores.
     */
    public Plantel(String nombreEquipo, int cupoMaximoJugadores) {
        this.nombreEquipo = nombreEquipo;
        this.listaJugadores = new Jugador[cupoMaximoJugadores];
        this.cantidadJugadores = 0;
        this.listaStaff = new CuerpoTecnico[5];
        this.cantidadStaff = 0;
        this.libroPasesAbierto = true;
        
        // Inicializamos la matriz de la Fase 2 (5 días de la semana por 3 turnos)
        this.cronogramaEntrenamientos = new String[5][3];
        for (int d = 0; d < 5; d++) {
            for (int t = 0; t < 3; t++) {
                this.cronogramaEntrenamientos[d][t] = "Libre";
            }
        }
    }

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

    public boolean rescindirContrato(int dorsalABuscar) {
        int indiceEncontrado = -1;
        int i = 0;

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

        for (int j = indiceEncontrado; j < cantidadJugadores - 1; j++) {
            listaJugadores[j] = listaJugadores[j + 1];
        }

        listaJugadores[cantidadJugadores - 1] = null;
        cantidadJugadores--;
        System.out.println("Jugador con dorsal " + dorsalABuscar + " fue dado de baja.");
        return true;
    }

    public boolean modificarValoracion(int dorsalABuscar, double nuevaValoracion) {
        boolean encontrado = false;
        int i = 0;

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
     * FASE 2: Busca un jugador por su dorsal usando Búsqueda Lineal estructurada (SIN break).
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
     * FASE 2: Aplica el algoritmo BubbleSort para ordenar los jugadores por valoración de mayor a menor.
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
     * FASE 2: Asigna una actividad a la matriz bidimensional.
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
     * FASE 2: Muestra la matriz de entrenamientos por consola.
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

    public void agregarCuerpoTecnico(CuerpoTecnico nuevo) {
        if (cantidadStaff < listaStaff.length) {
            listaStaff[cantidadStaff] = nuevo;
            cantidadStaff++;
        }
    }
    
    public void imprimirSnapshotMemoria() {
    	System.out.println("------- Snapshot de Memoria -------");
    	System.out.println("--- Stack ---");
    	System.out.println("---");
    	for (int i = 0; i < listaJugadores.length; i++) {
    		if (listaJugadores[i] != null) {
    		}
    		else {
    			System.out.println("---");
    		}
    	
    }
    }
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
