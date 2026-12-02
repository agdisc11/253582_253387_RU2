import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Caso práctico #9 - Atención de solicitudes a soporte técnico.
 * Programa de consola que usa colas (FIFO) con prioridad por tipo de atención.
 */
public class Main {
    private static final Scanner entrada = new Scanner(System.in);
    private static final GestorSolicitudes gestor = new GestorSolicitudes();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opcion: ", 0, 6);
            switch (opcion) {
                case 1: registrarSolicitud(); break;
                case 2: atenderSolicitud(); break;
                case 3: verSiguiente(); break;
                case 4: gestor.mostrarPendientes(); break;
                case 5: gestor.mostrarAtendidas(); break;
                case 6: cargarEjemplos(); break;
                default: System.out.println("Hasta luego.");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("===== SOPORTE TECNICO - COLA DE SOLICITUDES =====");
        System.out.println("1. Registrar solicitud");
        System.out.println("2. Atender siguiente solicitud");
        System.out.println("3. Ver siguiente solicitud (sin atender)");
        System.out.println("4. Mostrar solicitudes pendientes");
        System.out.println("5. Mostrar solicitudes atendidas");
        System.out.println("6. Cargar solicitudes de ejemplo");
        System.out.println("0. Salir");
    }

    private static void registrarSolicitud() {
        System.out.println("Tipo de atencion: 1) Critica  2) Estandar  3) No urgente");
        TipoAtencion tipo = TipoAtencion.desdeOpcion(leerEntero("> ", 1, 3));
        String departamento = leerTexto("Departamento que solicita: ");
        LocalDate fecha = leerFecha("Fecha (dd/MM/aaaa, Enter = hoy): ");
        System.out.println("Mantenimiento: 1) Preventivo  2) Correctivo  3) Predictivo");
        TipoMantenimiento mant = TipoMantenimiento.desdeOpcion(leerEntero("> ", 1, 3));

        Solicitud nueva = new Solicitud(tipo, departamento, fecha, mant);
        gestor.registrar(nueva);
        System.out.println("[OK] Registrada -> " + nueva);
    }

    private static void atenderSolicitud() {
        try {
            Solicitud atendida = gestor.atenderSiguiente();
            System.out.println("[ATENDIDA] " + atendida);
            System.out.println("Pendientes restantes: " + gestor.totalPendientes());
        } catch (IllegalStateException e) {
            System.out.println("[AVISO] " + e.getMessage());
        }
    }

    private static void verSiguiente() {
        try {
            System.out.println("Siguiente en atenderse: " + gestor.verSiguiente());
        } catch (IllegalStateException e) {
            System.out.println("[AVISO] " + e.getMessage());
        }
    }

    /** Carga solicitudes en desorden para demostrar la prioridad. */
    private static void cargarEjemplos() {
        gestor.registrar(new Solicitud(TipoAtencion.NO_URGENTE, "Biblioteca",
                LocalDate.of(2026, 11, 25), TipoMantenimiento.PREVENTIVO));
        gestor.registrar(new Solicitud(TipoAtencion.ESTANDAR, "Recursos Humanos",
                LocalDate.of(2026, 11, 26), TipoMantenimiento.CORRECTIVO));
        gestor.registrar(new Solicitud(TipoAtencion.CRITICA, "Servidores",
                LocalDate.of(2026, 11, 27), TipoMantenimiento.CORRECTIVO));
        gestor.registrar(new Solicitud(TipoAtencion.ESTANDAR, "Contabilidad",
                LocalDate.of(2026, 11, 28), TipoMantenimiento.PREDICTIVO));
        gestor.registrar(new Solicitud(TipoAtencion.CRITICA, "Control Escolar",
                LocalDate.of(2026, 11, 29), TipoMantenimiento.CORRECTIVO));
        System.out.println("[OK] Se cargaron 5 solicitudes de ejemplo.");
    }

    // ----------------- Lectura y validación de datos -----------------

    private static int leerEntero(String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            String texto = entrada.nextLine().trim();
            try {
                int valor = Integer.parseInt(texto);
                if (valor >= min && valor <= max) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // se informa abajo
            }
            System.out.println("[ERROR] Escribe un numero entre " + min + " y " + max + ".");
        }
    }

    private static String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = entrada.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("[ERROR] El departamento no puede estar vacio.");
        }
    }

    private static LocalDate leerFecha(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = entrada.nextLine().trim();
            if (texto.isEmpty()) {
                return LocalDate.now();
            }
            try {
                LocalDate fecha = LocalDate.parse(texto, Solicitud.FORMATO_FECHA);
                if (!fecha.isAfter(LocalDate.now())) {
                    return fecha;
                }
                System.out.println("[ERROR] La fecha no puede ser futura.");
            } catch (DateTimeParseException e) {
                System.out.println("[ERROR] Fecha invalida, usa el formato dd/MM/aaaa.");
            }
        }
    }
}
