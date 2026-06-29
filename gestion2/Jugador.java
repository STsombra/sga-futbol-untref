package gestion2;
/**
 * Clase que representa a un estudiante en el dominio de fútbol.
 * Almacena los datos básicos de rendimiento y su identificador único.
 */
public class Jugador {
    private String nombre;
    private int dorsal; 
    private double valoracion; 

    /**
     * Constructor de la clase Jugador. Normaliza el nombre automáticamente.
     * @param nombre Nombre y apellido del jugador.
     * @param dorsal Número de camiseta único (equivalente a legajo).
     * @param valoracion Puntaje de rendimiento (equivalente a promedio).
     */
    public Jugador(String nombre, int dorsal, double valoracion) {
        this.nombre = normalizarNombre(nombre);
        this.dorsal = dorsal;
        this.valoracion = valoracion;
    }

    /**
     * Convierte un texto en formato de Nombre Propio (ej: "diego maradona" -> "Diego Maradona").
     * @param nom Texto original a normalizar.
     * @return Texto normalizado con mayúsculas iniciales.
     */
    private String normalizarNombre(String nom) {
        if (nom == null || nom.isEmpty()) return nom;
        String[] palabras = nom.split(" ");
        String resultado = "";
        for (String p : palabras) {
            if (!p.isEmpty()) {
                resultado += p.substring(0, 1).toUpperCase() + p.substring(1).toLowerCase() + " ";
            }
        }
        return resultado.trim();
    }

    /** @return El nombre normalizado del jugador. */
    public String getNombre() { return nombre; }

    /** @return El número de dorsal único. */
    public int getDorsal() { return dorsal; }

    /** @return La valoración actual del jugador. */
    public double getValoracion() { return valoracion; }

    /** @param valoracion Nueva valoración de rendimiento a asignar. */
    public void setValoracion(double valoracion) { this.valoracion = valoracion; }

    /** @param nombre Nuevo nombre a asignar (será normalizado). */
    public void setNombre(String nombre) { this.nombre = normalizarNombre(nombre); }
}