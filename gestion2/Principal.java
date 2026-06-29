package gestion2;
import java.util.Scanner;

/**
 * Clase principal que ejecuta el Sistema de Gestión Académica versión Fútbol.
 * Controla el flujo del programa mediante un menú estructurado con if-else (sin switch/break).
 */
public class Principal {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);
        
        Plantel miEquipo = new Plantel("F.C. UNTREF", 25);
        CuerpoTecnico dt = new CuerpoTecnico("Carlos Bianchi", "Director Técnico", 20);
        miEquipo.agregarCuerpoTecnico(dt);

        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n╔═══════════════════════════════════════╗");
            System.out.println("║      SGA - Gestión Académica UNTREF   ║");
            System.out.println("╠═══════════════════════════════════════╣");
            System.out.println("║ 1. Alta de Jugador (Fichaje)          ║");
            System.out.println("║ 2. Baja de Jugador (Por Dorsal)       ║");
            System.out.println("║ 3. Modificación (Editar Valoración)   ║");
            System.out.println("║ 4. Leer Datos de Jugador Específico   ║");
            System.out.println("║ 5. Listar Jugadores (Ordenados)       ║");
            System.out.println("║ 6. Asignar Cronograma (Arreglo 2D)    ║");
            System.out.println("║ 7. Ver Snapshot de Memoria            ║");
            System.out.println("║ 0. Salir                              ║");
            System.out.println("╚═══════════════════════════════════════╝");
            System.out.print("Seleccione una opción: ");
            
            opcion = teclado.nextInt();
            teclado.nextLine(); // Limpieza de buffer

            if (opcion == 1) {
                System.out.println("\n--- ALTA DE JUGADOR ---");
                System.out.print("Ingrese nombre completo: ");
                String nombre = teclado.nextLine();
                System.out.print("Ingrese número de dorsal (Legajo): ");
                int dorsal = teclado.nextInt();
                System.out.print("Ingrese valoración de rendimiento (Promedio): ");
                double valoracion = teclado.nextDouble();
                teclado.nextLine();

                Jugador nuevoJugador = new Jugador(nombre, dorsal, valoracion);
                miEquipo.ficharJugador(nuevoJugador);
                
            } else if (opcion == 2) {
                System.out.println("\n--- BAJA DE JUGADOR ---");
                System.out.print("Ingrese el dorsal del jugador a rescindir contrato: ");
                int dorsalBaja = teclado.nextInt();
                teclado.nextLine();
                miEquipo.rescindirContrato(dorsalBaja);
                
            } else if (opcion == 3) {
                System.out.println("\n--- MODIFICACIÓN DE VALORACIÓN ---");
                System.out.print("Ingrese el dorsal del jugador a modificar: ");
                int dorsalModif = teclado.nextInt();
                System.out.print("Ingrese la nueva valoración: ");
                double nuevaVal = teclado.nextDouble();
                teclado.nextLine();
                miEquipo.modificarValoracion(dorsalModif, nuevaVal);
                
            } else if (opcion == 4) {
                System.out.println("\n--- BÚSQUEDA LINEAL DE JUGADOR ---");
                System.out.print("Ingrese el número de dorsal a buscar: ");
                int dorsalBuscar = teclado.nextInt();
                teclado.nextLine();
                miEquipo.buscarJugadorPorDorsal(dorsalBuscar);
                
            } else if (opcion == 5) {
                System.out.println("\n--- ORDENANDO PLANTEL POR BUBBLESORT ---");
                miEquipo.ordenarPorValoracion();
                miEquipo.mostrarPlantel();
                
            } else if (opcion == 6) {
                System.out.println("\n--- ASIGNACIÓN DE CRONOGRAMA 2D ---");
                System.out.println("Días: 0=Lunes, 1=Martes, 2=Miércoles, 3=Jueves, 4=Viernes");
                System.out.print("Seleccione número de día: ");
                int dia = teclado.nextInt();
                System.out.println("Turnos: 0=Mañana, 1=Tarde, 2=Noche");
                System.out.print("Seleccione número de turno: ");
                int turno = teclado.nextInt();
                teclado.nextLine();
                System.out.print("Ingrese la actividad (ej: Táctico, Gimnasio, Partido): ");
                String actividad = teclado.nextLine();
                
                miEquipo.asignarCronograma(dia, turno, actividad);
                miEquipo.mostrarCronograma();
                
            } else if (opcion == 7) {
            	miEquipo.imprimirSnapshotMemoria();
                
            } else if (opcion == 0) {
                System.out.println("\nCerrando el sistema... ¡Muchas gracias!");
                
            } else {
                System.out.println("\nOpción inválida. Intente nuevamente.");
            }
        }

        teclado.close();
    }
}