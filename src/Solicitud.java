import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

/**
 * Solicitud de soporte técnico: es el dato que se guarda en la cola.
 */
public class Solicitud {
    public static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static int siguienteFolio = 1;

    private final int folio;
    private final TipoAtencion tipoAtencion;
    private final String departamento;
    private final LocalDate fecha;
    private final TipoMantenimiento tipoMantenimiento;

    public Solicitud(TipoAtencion tipoAtencion, String departamento,
                     LocalDate fecha, TipoMantenimiento tipoMantenimiento) {
        if (departamento == null || departamento.isBlank()) {
            throw new IllegalArgumentException("El departamento no puede estar vacio");
        }
        if (fecha == null || fecha.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha no puede ser futura");
        }
        this.folio = siguienteFolio++;
        this.tipoAtencion = tipoAtencion;
        this.departamento = departamento.trim();
        this.fecha = fecha;
        this.tipoMantenimiento = tipoMantenimiento;
    }

    public int getFolio() {
        return folio;
    }

    public TipoAtencion getTipoAtencion() {
        return tipoAtencion;
    }

    public String getDepartamento() {
        return departamento;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public TipoMantenimiento getTipoMantenimiento() {
        return tipoMantenimiento;
    }

    @Override
    public String toString() {
        return String.format("Folio %03d | %-10s | %-16s | %s | %s",
                folio, tipoAtencion.getDescripcion(), departamento,
                fecha.format(FORMATO_FECHA), tipoMantenimiento.getDescripcion());
    }
}
