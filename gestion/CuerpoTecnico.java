package gestion;
/**
 * Clase que representa al cuerpo académico o cuerpo técnico en el dominio futbolístico.
 * Almacena información sobre la especialidad y los años de experiencia.
 */
public class CuerpoTecnico {
    private String nombre;
    private String funcion; // Equivalente a Cátedra (ej: "Director Técnico", "Preparador Físico")
    private int antiguedad; // En años

    /**
     * Constructor de la clase CuerpoTecnico.
     * @param nombre Nombre y apellido del profesional.
     * @param funcion Rol asignado dentro del equipo.
     * @param antiguedad Años de trayectoria en la profesión.
     */
    public CuerpoTecnico(String nombre, String funcion, int antiguedad) {
        this.nombre = nombre;
        this.funcion = funcion;
        this.antiguedad = antiguedad;
    }

    /** @return El nombre del integrante del cuerpo técnico. */
    public String getNombre() { return nombre; }

    /** @return La función o rol asignado. */
    public String getFuncion() { return funcion; }

    /** @return Los años de antigüedad. */
    public int getAntiguedad() { return antiguedad; }

    /** @param funcion Nueva función a asignar. */
    public void setFuncion(String funcion) { this.funcion = funcion; }

    /** @param antiguedad Nueva antigüedad a actualizar. */
    public void setAntiguedad(int antiguedad) { this.antiguedad = antiguedad; }
}