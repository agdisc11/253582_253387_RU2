/**
 * Tipos de atención de una solicitud.
 * El número de prioridad define el orden: 1 se atiende primero.
 */
public enum TipoAtencion {
    CRITICA(1, "Critica"),
    ESTANDAR(2, "Estandar"),
    NO_URGENTE(3, "No urgente");

    private final int prioridad;
    private final String descripcion;

    TipoAtencion(int prioridad, String descripcion) {
        this.prioridad = prioridad;
        this.descripcion = descripcion;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    /** Convierte la opción del menú (1, 2 o 3) en un tipo de atención. */
    public static TipoAtencion desdeOpcion(int opcion) {
        for (TipoAtencion tipo : values()) {
            if (tipo.prioridad == opcion) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("Tipo de atencion invalido: " + opcion);
    }
}
