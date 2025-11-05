package test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import excepciones.NoEsSegundoOrdenException;
import excepciones.NoHayRaicesRealesException;
import logica.Parcial;

public class ParcialTest {

    private Parcial parcial;

    @BeforeEach
    public void setUp() {
        this.parcial = new Parcial();
    }

    @Test
    public void raicesDiscriminantePositivo_dosRaicesDistintas() throws Exception {
        ArrayList<Double> r = this.parcial.raices(1.0, -3.0, 2.0);
        assertEquals(2, r.size());
        assertEquals(2.0, r.get(0));
        assertEquals(1.0, r.get(1));
    }

    @Test
    public void raicesDiscriminanteCero_raizDobleRepetida() throws Exception {
        ArrayList<Double> r = this.parcial.raices(1.0, 2.0, 1.0);
        assertEquals(2, r.size());
        assertEquals(-1.0, r.get(0));
        assertEquals(-1.0, r.get(1));
    }

    @Test
    public void noEsSegundoOrden_lanzaExcepcion() {
        assertThrows(NoEsSegundoOrdenException.class,
                () -> this.parcial.raices(0.0, 2.0, 1.0));
    }

    @Test
    public void noHayRaicesReales() {
        assertThrows(NoHayRaicesRealesException.class,
                () -> this.parcial.raices(1.0, 0.0, 1.0));
    }

    @Test
    public void gettersSetters() {
        this.parcial.setNum_a(3.5);
        this.parcial.setNum_b(-7.25);
        this.parcial.setNum_c(1.125);
        assertEquals(3.5, this.parcial.getNum_a(), 0.0);
        assertEquals(-7.25, this.parcial.getNum_b(), 0.0);
        assertEquals(1.125, this.parcial.getNum_c(), 0.0);
    }
}


