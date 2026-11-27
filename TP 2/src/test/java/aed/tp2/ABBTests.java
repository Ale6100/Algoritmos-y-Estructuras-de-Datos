package aed.tp2;

import aed.tp2.recursos.*;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ABBTests {

    @Test
    void nuevo_diccionario_vacio() {
        ABB<Integer, String> diccionario = new ABB<Integer, String>();

        assertFalse(diccionario.pertenece(42));
        assertNull(diccionario.devolver(42));
        assertEquals(0, diccionario.cardinal());
    }

    @Test
    void insertar_un_elemento() {
        ABB<Integer, String> diccionario = new ABB<Integer, String>();

        diccionario.insertar(42, "v42");

        assertEquals(1, diccionario.cardinal());
        assertTrue(diccionario.pertenece(42));
        assertEquals("v42", diccionario.devolver(42));
    }

    @Test
    void insertar_izquierda() {
        ABB<Integer, String> diccionario = new ABB<Integer, String>();

        diccionario.insertar(43, "v43");
        diccionario.insertar(42, "v42");
        diccionario.insertar(41, "v41");

        assertTrue(diccionario.pertenece(43));
        assertTrue(diccionario.pertenece(42));
        assertTrue(diccionario.pertenece(41));
        assertEquals("v41", diccionario.devolver(41));
        assertEquals(3, diccionario.cardinal());
    }

    @Test
    void insertar_derecha() {
        ABB<Integer, String> diccionario = new ABB<Integer, String>();

        diccionario.insertar(43, "v43");
        diccionario.insertar(44, "v44");
        diccionario.insertar(45, "v45");

        assertTrue(diccionario.pertenece(43));
        assertTrue(diccionario.pertenece(44));
        assertTrue(diccionario.pertenece(45));
        assertEquals("v45", diccionario.devolver(45));
        assertEquals(3, diccionario.cardinal());
    }

    @Test
    void insertar_clave_repetida_actualiza_valor() {
        ABB<Integer, String> diccionario = new ABB<Integer, String>();

        diccionario.insertar(2, "v2");
        diccionario.insertar(1, "v1");
        diccionario.insertar(5, "v5");
        diccionario.insertar(3, "v3");
        diccionario.insertar(7, "v7");
        diccionario.insertar(3, "v3_actualizado");

        assertEquals(5, diccionario.cardinal());

        assertTrue(diccionario.pertenece(2));
        assertTrue(diccionario.pertenece(1));
        assertTrue(diccionario.pertenece(5));
        assertTrue(diccionario.pertenece(3));
        assertTrue(diccionario.pertenece(7));
        assertEquals("v3_actualizado", diccionario.devolver(3));

        assertFalse(diccionario.pertenece(4));
        assertNull(diccionario.devolver(4));
    }

    @Test
    void insertar_cinco_nombres() {
        ABB<String, Integer> diccionario = new ABB<String, Integer>();

        assertTrue("Jujuy".compareTo("La Pampa") < 0);
        assertTrue("Jujuy".compareTo("Chubut") > 0);

        diccionario.insertar("La Pampa", 1);
        assertEquals(1, diccionario.cardinal());
        assertEquals(1, diccionario.minimo());
        assertEquals(1, diccionario.maximo());

        diccionario.insertar("Chubut", 2);
        assertEquals(2, diccionario.cardinal());
        assertEquals(2, diccionario.minimo());
        assertEquals(1, diccionario.maximo());

        diccionario.insertar("Formosa", 3);
        assertEquals(3, diccionario.cardinal());
        assertEquals(2, diccionario.minimo());
        assertEquals(1, diccionario.maximo());

        diccionario.insertar("Catamarca", 4);
        assertEquals(4, diccionario.cardinal());
        assertEquals(4, diccionario.minimo());
        assertEquals(1, diccionario.maximo());

        diccionario.insertar("Jujuy", 5);
        assertEquals(5, diccionario.cardinal());
        assertEquals(4, diccionario.minimo());
        assertEquals(1, diccionario.maximo());

        assertTrue(diccionario.pertenece("Catamarca"));
        assertFalse(diccionario.pertenece("Buenos Aires"));
        assertTrue(diccionario.pertenece("Jujuy"));
        assertEquals(5, diccionario.devolver("Jujuy"));
    }

    @Test
    void eliminar_elemento_con_un_descendiente() {
        ABB<Integer, String> diccionario = new ABB<Integer, String>();

        diccionario.insertar(5, "v5");
        diccionario.insertar(6, "v6");
        diccionario.insertar(7, "v7");
        diccionario.eliminar(6);

        assertFalse(diccionario.pertenece(6));
        assertNull(diccionario.devolver(6));
        assertEquals(2, diccionario.cardinal());
        assertEquals("v5", diccionario.minimo());
        assertEquals("v7", diccionario.maximo());
    }

    @Test
    void eliminar_elemento_con_dos_descendientes() {
        ABB<Integer, String> diccionario = new ABB<Integer, String>();

        diccionario.insertar(5, "v5");
        diccionario.insertar(4, "v4");
        diccionario.insertar(7, "v7");
        diccionario.insertar(6, "v6");
        diccionario.insertar(8, "v8");
        diccionario.eliminar(7);

        assertFalse(diccionario.pertenece(7));
        assertEquals(4, diccionario.cardinal());
        assertEquals("v4", diccionario.minimo());
        assertEquals("v8", diccionario.maximo());
    }

    @Test
    void eliminar_raiz_con_dos_hijos() {
        ABB<Integer, String> diccionario = new ABB<Integer, String>();

        diccionario.insertar(5, "v5");
        diccionario.insertar(4, "v4");
        diccionario.insertar(7, "v7");
        diccionario.insertar(6, "v6");
        diccionario.insertar(8, "v8");
        diccionario.eliminar(5);

        assertFalse(diccionario.pertenece(5));
        assertEquals(4, diccionario.cardinal());
        assertEquals("v4", diccionario.minimo());
        assertEquals("v8", diccionario.maximo());
        assertEquals("v6", diccionario.devolver(6));
    }

    @Test
    void eliminar_raiz_con_derecho() {
        ABB<Integer, String> diccionario = new ABB<Integer, String>();

        diccionario.insertar(6, "v6");
        diccionario.insertar(8, "v8");
        diccionario.insertar(9, "v9");
        diccionario.insertar(7, "v7");

        diccionario.eliminar(6);

        assertFalse(diccionario.pertenece(6));
        assertTrue(diccionario.pertenece(8));
        assertTrue(diccionario.pertenece(7));
        assertTrue(diccionario.pertenece(9));

        assertEquals(3, diccionario.cardinal());
        assertEquals("v7", diccionario.minimo());
        assertEquals("v9", diccionario.maximo());
    }

    @Test
    void eliminar_raiz_con_hijo_izquierdo() {
        ABB<Integer, String> diccionario = new ABB<Integer, String>();

        diccionario.insertar(6, "v6");
        diccionario.insertar(4, "v4");
        diccionario.insertar(2, "v2");
        diccionario.insertar(5, "v5");

        diccionario.eliminar(6);

        assertFalse(diccionario.pertenece(6));
        assertTrue(diccionario.pertenece(4));
        assertTrue(diccionario.pertenece(2));
        assertTrue(diccionario.pertenece(5));

        assertEquals(3, diccionario.cardinal());
        assertEquals("v2", diccionario.minimo());
        assertEquals("v5", diccionario.maximo());
    }

    @Test
    void eliminar_elemento_con_doble_descendencia() {
        ABB<Integer, String> diccionario = new ABB<Integer, String>();

        diccionario.insertar(5, "v5");
        diccionario.insertar(4, "v4");
        diccionario.insertar(20, "v20");
        diccionario.insertar(15, "v15");
        diccionario.insertar(12, "v12");
        diccionario.insertar(16, "v16");
        diccionario.insertar(24, "v24");
        diccionario.insertar(22, "v22");
        diccionario.insertar(25, "v25");
        diccionario.eliminar(20);

        assertFalse(diccionario.pertenece(20));
        assertEquals(8, diccionario.cardinal());
        assertEquals("v4", diccionario.minimo());
        assertEquals("v25", diccionario.maximo());
        assertEquals("v22", diccionario.devolver(22));
    }

    @Test
    void eliminar_elemento_con_sucesor_arriba() {
        ABB<Integer, String> diccionario = new ABB<Integer, String>();

        diccionario.insertar(5, "v5");
        diccionario.insertar(4, "v4");
        diccionario.insertar(20, "v20");
        diccionario.insertar(15, "v15");
        diccionario.insertar(12, "v12");
        diccionario.insertar(24, "v24");
        diccionario.insertar(22, "v22");
        diccionario.insertar(25, "v25");
        diccionario.insertar(19, "v19");
        diccionario.insertar(21, "v21");
        diccionario.eliminar(20);

        assertFalse(diccionario.pertenece(20));
        assertEquals(9, diccionario.cardinal());
        assertEquals("v4", diccionario.minimo());
        assertEquals("v25", diccionario.maximo());
        assertEquals("v21", diccionario.devolver(21));
    }

    @Test
    void siguiente_inorder() {
        ABB<Integer, String> diccionario = new ABB<Integer, String>();

        diccionario.insertar(5, "v5");
        diccionario.insertar(4, "v4");
        diccionario.insertar(20, "v20");
        diccionario.insertar(15, "v15");
        diccionario.insertar(12, "v12");
        diccionario.insertar(16, "v16");
        diccionario.insertar(24, "v24");
        diccionario.insertar(22, "v22");
        diccionario.insertar(25, "v25");

        ABB<Integer, String>.ABB_Iterador iterador = diccionario.iterador();
        assertEquals(4, iterador.siguiente());
        assertEquals(5, iterador.siguiente());
        assertEquals(12, iterador.siguiente());
        assertEquals(15, iterador.siguiente());
        assertEquals(16, iterador.siguiente());
        assertEquals(20, iterador.siguiente());
        assertEquals(22, iterador.siguiente());
        assertEquals(24, iterador.siguiente());
        assertEquals(25, iterador.siguiente());
        assertFalse(iterador.haySiguiente());
    }

    @Test
    void buscarYEliminarClaveInexistenteEnRamaVacia() {
        ABB<Integer, String> diccionario = new ABB<>();
        diccionario.insertar(10, "v10");
        diccionario.insertar(5, "v5");
        diccionario.insertar(15, "v15");
        diccionario.insertar(20, "v20");

        assertNull(diccionario.devolver(12));
        assertFalse(diccionario.pertenece(12));
        diccionario.eliminar(12);
        assertEquals(4, diccionario.cardinal());
    }

    @Test
    void eliminarNodoConUnHijoIzquierdoNoRaiz() {
        ABB<Integer, String> diccionario = new ABB<>();
        diccionario.insertar(10, "v10");
        diccionario.insertar(15, "v15");
        diccionario.insertar(12, "v12");
        diccionario.insertar(11, "v11");

        diccionario.eliminar(12);

        assertFalse(diccionario.pertenece(12));
        assertEquals("v11", diccionario.devolver(11));
        assertEquals(3, diccionario.cardinal());
    }

    Integer NCLAVES = 1000;

    private Integer clave(Integer i) {
        return NCLAVES * ((i * i - 100 * i) % NCLAVES) + i;
    }

    @Test
    void stress() {
        ABB<Integer, Integer> diccionario = new ABB<Integer, Integer>();

        // Insertar
        for (Integer i = 0; i < NCLAVES; i++) {
            Integer k = clave(i);
            assertEquals(i, diccionario.cardinal());
            assertFalse(diccionario.pertenece(k));
            diccionario.insertar(k, i);
            assertTrue(diccionario.pertenece(k));
            assertEquals(i, diccionario.devolver(k));
        }
        assertEquals(NCLAVES, diccionario.cardinal());

        // Insertar de nuevo (actualizando valor)
        for (Integer i = 0; i < NCLAVES; i++) {
            Integer k = clave(i);
            assertTrue(diccionario.pertenece(k));

            diccionario.insertar(k, i + 1000);

            assertTrue(diccionario.pertenece(k));
            assertEquals(i + 1000, diccionario.devolver(k));
            assertEquals(NCLAVES, diccionario.cardinal());
        }

        // Eliminar los valores para i par
        for (Integer i = 0; i < NCLAVES; i++) {
            Integer k = clave(i);
            assertTrue(diccionario.pertenece(k));
            if (i % 2 == 0) {
                diccionario.eliminar(k);
                assertFalse(diccionario.pertenece(k));
                assertNull(diccionario.devolver(k));
            }
        }
        assertEquals(NCLAVES / 2, diccionario.cardinal());

        // Eliminar los valores para i impar
        for (Integer i = 0; i < NCLAVES; i++) {
            Integer k = clave(i);
            if (i % 2 == 0) {
                assertFalse(diccionario.pertenece(k));
            } else {
                assertTrue(diccionario.pertenece(k));
                diccionario.eliminar(k);
                assertFalse(diccionario.pertenece(k));
            }
        }
        assertEquals(0, diccionario.cardinal());

        // Verificar que no haya valores
        for (Integer i = 0; i < NCLAVES; i++) {
            Integer k = clave(i);
            assertFalse(diccionario.pertenece(k));
        }
    }
}