package integracion;

/**
 * Domain entity used to demonstrate the four data structures in a real
 * use case, per Guide #2 - Session 3, step 4 ("Integre la estructura de
 * datos al proyecto semestral en al menos un caso de uso real del dominio").
 *
 * ADAPT THIS: replace this entity with the actual domain class of your
 * semester project (proyecto semestral) if it is different from a chat/
 * support-ticket system.
 */
public class Conversacion implements Comparable<Conversacion> {
    private final int id;
    private final String cliente;
    private String estado; // "en_cola", "atendida", "cerrada"

    public Conversacion(int id, String cliente, String estado) {
        this.id = id;
        this.cliente = cliente;
        this.estado = estado;
    }

    public int getId() { return id; }
    public String getCliente() { return cliente; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    /** BST ordering is done by id, so a support agent can look up a ticket by number in O(log n). */
    @Override
    public int compareTo(Conversacion other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Conversacion)) return false;
        return this.id == ((Conversacion) o).id;
    }

    @Override
    public int hashCode() { return id; }

    @Override
    public String toString() {
        return "#" + id + " (" + cliente + ", " + estado + ")";
    }
}
