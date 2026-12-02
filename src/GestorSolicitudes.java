/**
 * Administra las solicitudes con tres colas, una por tipo de atención.
 * Dentro de cada cola se respeta FIFO (orden de llegada) y entre colas
 * se atiende primero la crítica, luego la estándar y al final la no urgente.
 */
public class GestorSolicitudes {
    private final Cola<Solicitud> colaCritica = new Cola<>();
    private final Cola<Solicitud> colaEstandar = new Cola<>();
    private final Cola<Solicitud> colaNoUrgente = new Cola<>();
    private final Cola<Solicitud> atendidas = new Cola<>();

    /** Forma la solicitud al final de la cola de su tipo. */
    public void registrar(Solicitud solicitud) {
        colaSegunTipo(solicitud.getTipoAtencion()).encolar(solicitud);
    }

    /** Atiende (desencola) la siguiente solicitud según la prioridad. */
    public Solicitud atenderSiguiente() {
        Cola<Solicitud> cola = colaConMayorPrioridad();
        if (cola == null) {
            throw new IllegalStateException("No hay solicitudes pendientes");
        }
        Solicitud atendida = cola.desencolar();
        atendidas.encolar(atendida);   // se guarda en el historial
        return atendida;
    }

    /** Muestra cuál sigue sin sacarla de la cola. */
    public Solicitud verSiguiente() {
        Cola<Solicitud> cola = colaConMayorPrioridad();
        if (cola == null) {
            throw new IllegalStateException("No hay solicitudes pendientes");
        }
        return cola.verFrente();
    }

    /** Regla del caso: las incidencias críticas se atienden primero. */
    private Cola<Solicitud> colaConMayorPrioridad() {
        if (!colaCritica.estaVacia()) {
            return colaCritica;
        }
        if (!colaEstandar.estaVacia()) {
            return colaEstandar;
        }
        if (!colaNoUrgente.estaVacia()) {
            return colaNoUrgente;
        }
        return null;
    }

    private Cola<Solicitud> colaSegunTipo(TipoAtencion tipo) {
        switch (tipo) {
            case CRITICA:
                return colaCritica;
            case ESTANDAR:
                return colaEstandar;
            default:
                return colaNoUrgente;
        }
    }

    public int totalPendientes() {
        return colaCritica.getTamanio() + colaEstandar.getTamanio()
                + colaNoUrgente.getTamanio();
    }

    public void mostrarPendientes() {
        imprimirCola("CRITICA", colaCritica);
        imprimirCola("ESTANDAR", colaEstandar);
        imprimirCola("NO URGENTE", colaNoUrgente);
        System.out.println("Total pendientes: " + totalPendientes());
    }

    public void mostrarAtendidas() {
        imprimirCola("ATENDIDAS (en orden de atencion)", atendidas);
    }

    private void imprimirCola(String titulo, Cola<Solicitud> cola) {
        System.out.println("-- Cola " + titulo + " (" + cola.getTamanio() + ") --");
        if (cola.estaVacia()) {
            System.out.println("   (vacia)");
        } else {
            cola.mostrar("   ");
        }
    }
}
