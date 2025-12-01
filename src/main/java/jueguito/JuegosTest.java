package jueguito;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class juegosTest {
//
//    @Test
//    void testPrepararCartas_9cartas() {
//        juegos j = new juegos();
//        List<Carta> cartas = j.x;
//
//        assertEquals(9, cartas.size(), "Debe crear exactamente 9 cartas");
//    }
//
//    @Test
//    void testPrepararCartas_3niveles() {
//        juegos j = new juegos();
//        List<Carta> cartas = j.x;
//
//        int[] nivelesEsperados = {1,1,2,2,2,3,3,3,3};
//        for (int i = 0; i < cartas.size(); i++) {
//            assertEquals(nivelesEsperados[i], cartas.get(i).getNivel(), "El nivel de la carta en posición " + i + " no coincide");
//        }
//    }
//
//    @Test
//    void testCalcularPuntuaciones_reyCuentaBien() {
//        List<Carta> cartas = new ArrayList<>();
//        cartas.add(new Carta("Rey", 1));
//        cartas.add(new Carta("Campesino", 2));
//        cartas.add(new Carta("Campesino", 3));
//        cartas.add(new Carta("Vacio", 3)); 
//        juegos j = new juegos();
//        List<Carta> resultado = j.calcularPuntuaciones(cartas);
//
//        assertEquals(2, resultado.get(0).getPuntuacion(),"El Rey debería tener 2 puntos");
//    }
//
//    @Test
//    void testCalcularPuntuaciones_reyNoCuentaVacios() {
//        List<Carta> cartas = new ArrayList<>();
//        cartas.add(new Carta("Rey", 1));
//        cartas.add(new Carta("Vacio", 2));
//        cartas.add(new Carta("Vacio", 3));
//        juegos j = new juegos();
//        j.calcularPuntuaciones(cartas);
//        assertEquals(0, cartas.get(0).getPuntuacion());
//    }
//
//    @Test
//    void testCalcularPuntuaciones_sinReyesNoCambia() {
//        List<Carta> cartas = new ArrayList<>();
//        cartas.add(new Carta("Campesino", 1));
//        cartas.add(new Carta("Campesino", 3));
//        juegos j = new juegos();
//        j.calcularPuntuaciones(cartas);
//        assertTrue(cartas.stream().allMatch(c -> c.getPuntuacion() == 0));
//    }
//    
//    public static void main(String[] args) {
//        juegosTest x = new juegosTest();
//        x.testCalcularPuntuaciones_reyCuentaBien();
//        x.testCalcularPuntuaciones_reyNoCuentaVacios();
//        x.testCalcularPuntuaciones_sinReyesNoCambia();
//        x.testPrepararCartas_9cartas();
//        x.testPrepararCartas_3niveles();
//    }
}