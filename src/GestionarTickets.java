import java.util.ArrayList;
import java.util.PriorityQueue;

public class GestionarTickets {

    // ← AQUÍ va el PriorityQueue. Ordena automáticamente por prioridad (ALTA primero)
    private PriorityQueue<Ticket> colaTickets = new PriorityQueue<>();

    // Lista auxiliar para buscar/eliminar por código (PriorityQueue no permite acceso directo)
    private ArrayList<Ticket> listaTickets = new ArrayList<>();

    // ── CREAR TICKET ──────────────────────────────────────────────
    public Ticket crearTicket(String descripcion, String tipoSoporte) throws Exception {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new Exception("La descripción no puede estar vacía.");
        }

        GestionarClasificacion gestor = new GestionarClasificacion();
        if (!gestor.validarTipoSoporte(tipoSoporte)) {
            throw new Exception("Tipo de soporte no válido.");
        }

        String prioridad = gestor.asignarPrioridad(tipoSoporte);
        Ticket t = new Ticket(descripcion.trim(), tipoSoporte, prioridad);

        colaTickets.add(t);   // entra a la cola ordenada por prioridad
        listaTickets.add(t);  // entra a la lista para búsqueda

        return t;
    }

    // ── BUSCAR TICKET POR CÓDIGO ──────────────────────────────────
    public Ticket buscarPorCodigo(int codigo) throws Exception {
        for (Ticket t : listaTickets) {
            if (t.getCodigo() == codigo) {
                return t;
            }
        }
        throw new Exception("No se encontró un ticket con código: " + codigo);
    }

    // ── VISUALIZAR DETALLE ────────────────────────────────────────
    // (buscarPorCodigo ya devuelve el objeto completo; este método
    //  es un alias semántico por si quieres llamarlo distinto en el form)
    public String obtenerDetalle(int codigo) throws Exception {
        return buscarPorCodigo(codigo).toString();
    }

    // ── ELIMINAR TICKET PENDIENTE ─────────────────────────────────
    public void eliminarTicketPendiente(int codigo) throws Exception {
        Ticket t = buscarPorCodigo(codigo);

        if (!t.getEstado().equals("PENDIENTE")) {
            throw new Exception("Solo se pueden eliminar tickets en estado PENDIENTE.");
        }

        colaTickets.remove(t);   // lo saca de la cola
        listaTickets.remove(t);  // lo saca de la lista
    }

    // ── OBTENER TODOS LOS TICKETS (para mostrar en tabla/lista) ───
    public ArrayList<Ticket> obtenerTodos() {
        return listaTickets;
    }
}