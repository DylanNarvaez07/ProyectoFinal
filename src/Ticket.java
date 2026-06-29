public class Ticket implements Comparable<Ticket> {
    private static int contadorId = 1;

    private int codigo;
    private String descripcion;
    private String tipoSoporte;   // TECNICO, OPERATIVO, CONOCIMIENTO
    private String prioridad;     // ALTA, MEDIA, BAJA
    private String estado;        // PENDIENTE, ATENDIDO

    public Ticket(String descripcion, String tipoSoporte, String prioridad) {
        this.codigo      = contadorId++;
        this.descripcion = descripcion;
        this.tipoSoporte = tipoSoporte;
        this.prioridad   = prioridad;
        this.estado      = "PENDIENTE";
    }

    // Getters
    public int    getCodigo()      { return codigo; }
    public String getDescripcion() { return descripcion; }
    public String getTipoSoporte() { return tipoSoporte; }
    public String getPrioridad()   { return prioridad; }
    public String getEstado()      { return estado; }

    // Setter
    public void setEstado(String estado) { this.estado = estado; }

    // PriorityQueue usa esto para ordenar: ALTA > MEDIA > BAJA
    @Override
    public int compareTo(Ticket otro) {
        return getPeso(this.prioridad) - getPeso(otro.prioridad);
        // menor número = mayor prioridad en PriorityQueue (min-heap)
        // por eso ALTA=1, MEDIA=2, BAJA=3
    }

    private int getPeso(String p) {
        switch (p) {
            case "ALTA":  return 1;
            case "MEDIA": return 2;
            default:      return 3;
        }
    }

    @Override
    public String toString() {
        return "Código: "       + codigo      + "\n" +
                "Descripción: "  + descripcion + "\n" +
                "Tipo soporte: " + tipoSoporte + "\n" +
                "Prioridad: "    + prioridad   + "\n" +
                "Estado: "       + estado;
    }
}
