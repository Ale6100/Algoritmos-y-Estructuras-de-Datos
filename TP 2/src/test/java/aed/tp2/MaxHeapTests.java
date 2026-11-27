package aed.tp2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import aed.tp2.recursos.MaxHeap;
import aed.tp2.recursos.Usuario;

public class MaxHeapTests {
    private MaxHeap<Integer> miHeap;

    @BeforeEach
    void setUp() {
        miHeap = new MaxHeap<Integer>();
    }

    @Test
    void nuevo_heap_vacio() {
        assertTrue(miHeap.esVacio());
        assertEquals(0, miHeap.tamaño());
        assertNull(miHeap.maximo());
    }

    @Test
    void encolar_y_desencolar_un_elemento() {
        miHeap.encolar(42);

        assertEquals(1, miHeap.tamaño());
        assertEquals(42, miHeap.desencolar());
        assertEquals(0, miHeap.tamaño());
        assertTrue(miHeap.esVacio());
    }

    @Test
    void encolar_y_desencolar_varios_elementos() {
        miHeap.encolar(12);
        miHeap.encolar(36);
        miHeap.encolar(7);
        miHeap.encolar(0);
        miHeap.encolar(-2);

        assertEquals(5, miHeap.tamaño());
        assertEquals(36, miHeap.desencolar());
        assertEquals(4, miHeap.tamaño());
        assertEquals(12, miHeap.desencolar());
        assertEquals(3, miHeap.tamaño());
        miHeap.desencolar();
        miHeap.desencolar();
        miHeap.desencolar();
        assertTrue(miHeap.esVacio());
    }

    @Test
    void ejemploClase() {
        miHeap.encolar(6);
        miHeap.encolar(4);
        miHeap.encolar(2);
        miHeap.encolar(9);
        miHeap.encolar(3);
        miHeap.encolar(8);
        miHeap.encolar(5);

        assertEquals(7, miHeap.tamaño());

        assertEquals(9, miHeap.desencolar());
        assertEquals(8, miHeap.desencolar());
        assertEquals(6, miHeap.desencolar());
        assertEquals(5, miHeap.desencolar());
        assertEquals(4, miHeap.desencolar());
        assertEquals(3, miHeap.desencolar());
        assertEquals(2, miHeap.desencolar());

        assertTrue(miHeap.esVacio());
    }

    @Test
    void testModificarPrioridadConHandle() {
        Handle<Integer> h1 = miHeap.encolar(10);
        Handle<Integer> h2 = miHeap.encolar(50);
        Handle<Integer> h3 = miHeap.encolar(30);

        assertEquals(h2, miHeap.maximo());

        miHeap.modificarPrioridad(h1, 100);
        assertEquals(h1, miHeap.maximo());

        miHeap.modificarPrioridad(h1, 5);
        assertEquals(h2, miHeap.maximo());
    }

    @Test
    void handleOperacionesDeLaInterfaz() {
        Handle<Integer> h1 = miHeap.encolar(10);
        Handle<Integer> h2 = miHeap.encolar(10);
        Handle<Integer> h3 = miHeap.encolar(15);

        assertEquals(10, h1.valor());
        assertTrue(h1.equals(h2));
        assertFalse(h1.equals(h3));

        h1.modificar(20);
        assertEquals(h1, miHeap.maximo());
        assertEquals(20, h1.valor());

        h1.eliminar();
        assertEquals(15, miHeap.maximo().valor());
        assertEquals(2, miHeap.tamaño());
    }

    @Test
    void testModificarPrioridadInPlaceConUsuario() {
        MaxHeap<Usuario> heapUsuarios = new MaxHeap<Usuario>();
        Usuario u1 = new Usuario(1);
        Usuario u2 = new Usuario(2);

        Handle<Usuario> h1 = heapUsuarios.encolar(u1);
        Handle<Usuario> h2 = heapUsuarios.encolar(u2);

        // Desempate por menor ID / usuario más viejo: u1 tiene prioridad sobre u2 con 0 millas
        assertEquals(h1, heapUsuarios.maximo());

        u2.millasDisponibles = 500;
        heapUsuarios.modificarPrioridad(h2, u2);
        assertEquals(h2, heapUsuarios.maximo());

        u2.millasDisponibles = 0;
        heapUsuarios.modificarPrioridad(h2, u2);
        assertEquals(h1, heapUsuarios.maximo());
    }
}