package integracion;

import estructuras.MyQueue;
import estructuras.MyStack;
import estructuras.MyLinkedList;
import estructuras.MyBST;

/**
 * Demonstrates the four data structures applied to a real use case:
 * a support-chat management system (matches the author's real job as
 * a chat operator; adapt to your own semester project's domain if different).
 *
 * - MyQueue<Conversacion>: FIFO waiting line of chats not yet attended.
 *   Use case: the operator always attends the customer who has been
 *   waiting the longest -> perfect fit for a Queue (O(1) enqueue/dequeue).
 *
 * - MyStack<String>: undo history of the operator's last actions
 *   (e.g. canned replies sent), so the most recent action can be undone
 *   first -> perfect fit for a Stack (O(1) push/pop).
 *
 * - MyLinkedList<String>: ordered message thread of a single conversation,
 *   where messages are appended one after another -> O(1) addLast thanks
 *   to the tail pointer.
 *
 * - MyBST<Conversacion>: index of conversations by ticket id, so an
 *   operator or supervisor can look up a specific ticket in O(log n)
 *   instead of scanning every ticket.
 */
public class DemoIntegracion {

    public static void main(String[] args) {

        // ---------- Queue: waiting line (FIFO) ----------
        MyQueue<Conversacion> colaEspera = new MyQueue<>();
        colaEspera.enqueue(new Conversacion(101, "Laura Gomez", "en_cola"));
        colaEspera.enqueue(new Conversacion(102, "Carlos Ruiz", "en_cola"));
        colaEspera.enqueue(new Conversacion(103, "Maria Perez", "en_cola"));
        System.out.println("Cola de espera: " + colaEspera);
        Conversacion siguiente = colaEspera.dequeue();
        siguiente.setEstado("atendida");
        System.out.println("Siguiente en ser atendido -> " + siguiente);
        System.out.println("Cola de espera despues de atender: " + colaEspera);

        // ---------- Stack: undo history of operator actions ----------
        MyStack<String> historialAcciones = new MyStack<>();
        historialAcciones.push("Envio respuesta rapida: Bienvenida");
        historialAcciones.push("Transfirio chat a Ventas");
        historialAcciones.push("Envio respuesta rapida: Cierre");
        System.out.println("\nHistorial de acciones: " + historialAcciones);
        System.out.println("Deshacer ultima accion -> " + historialAcciones.pop());
        System.out.println("Historial despues de deshacer: " + historialAcciones);

        // ---------- LinkedList: message thread of one conversation ----------
        MyLinkedList<String> hiloMensajes = new MyLinkedList<>();
        hiloMensajes.addLast("Cliente: Hola, tengo un problema con mi pedido");
        hiloMensajes.addLast("Operador: Hola! Con gusto te ayudo, dame tu numero de pedido");
        hiloMensajes.addLast("Cliente: Es el 45892");
        System.out.println("\nHilo de mensajes: " + hiloMensajes);
        System.out.println("Mensaje #1: " + hiloMensajes.get(1));

        // ---------- BST: lookup conversations by ticket id ----------
        MyBST<Conversacion> indicePorId = new MyBST<>();
        indicePorId.insert(new Conversacion(101, "Laura Gomez", "atendida"));
        indicePorId.insert(new Conversacion(102, "Carlos Ruiz", "en_cola"));
        indicePorId.insert(new Conversacion(103, "Maria Perez", "en_cola"));
        indicePorId.insert(new Conversacion(87, "Andres Diaz", "cerrada"));
        System.out.println("\nIndice de conversaciones (in-order por id): " + indicePorId.inorder());
        boolean existe = indicePorId.search(new Conversacion(102, "", ""));
        System.out.println("Existe el ticket #102? " + existe);
    }
}
