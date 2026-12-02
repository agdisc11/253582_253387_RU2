/**
 * Tipo de mantenimiento que solicita el departamento.
 */
public enum TipoMantenimiento {
    PREVENTIVO(1, "Preventivo"),
    CORRECTIVO(2, "Correctivo"),
    PREDICTIVO(3, "Predictivo");

    private final int opcion;
    private final String descripcion;

    TipoMantenimiento(int opcion, String descripcion) {
        this.opcion = opcion;
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    /** Convierte la opción del menú (1, 2 o 3) en un tipo de mantenimiento. */
    public static TipoMantenimiento desdeOpcion(int opcion) {
        for (TipoMantenimiento tipo : values()) {
            if (tipo.opcion == opcion) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("Tipo de mantenimiento invalido: " + opcion);
    }
}
