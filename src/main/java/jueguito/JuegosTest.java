package jueguito;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class juegosTest {

    @Test
    void testPrepararCartas_9cartas() {
        juegos j = new juegos();
        List<Carta> cartas = j.x;
        assertEquals(9, cartas.size(), "Debe crear exactamente 9 cartas");
    }

    @Test
    void testPrepararCartas_3niveles() {
        juegos j = new juegos();
        List<Carta> cartas = j.x;

        int[] nivelesEsperados = {1, 1, 2, 2, 2, 3, 3, 3, 3};
        for (int i = 0; i < cartas.size(); i++) {
            assertEquals(nivelesEsperados[i], cartas.get(i).getNivel(), "El nivel de la carta en posición " + i + " no coincide");
        }
    }
    
    @Test
    void testCalcularPuntuacionesRey() {
        String[] tipos = {"Rey", "Campesino", "Sacerdote", "Criminal", "Enamorado"};
        List<Carta> cartas = new ArrayList<>();
        Carta carta = new Carta(0);
        carta.setArriba(new TipoCarta(tipos[0], 0));
        carta.setAbajo(new TipoCarta(tipos[0], 0));;
        cartas.add(carta);
        Carta carta1 = new Carta(1);
        carta1.setArriba(new TipoCarta(tipos[0], 1));
        carta1.setAbajo(new TipoCarta(tipos[0], 1));;
        cartas.add(carta1);
        Carta carta2 = new Carta(2);
        carta2.setArriba(new TipoCarta(tipos[0], 2));
        carta2.setAbajo(new TipoCarta(tipos[0], 2));;
        cartas.add(carta2);
        Carta carta3 = new Carta(3);
        carta3.setArriba(new TipoCarta(tipos[0], 3));
        carta3.setAbajo(new TipoCarta(tipos[0], 3));;
        cartas.add(carta3);
        Carta carta4 = new Carta(4);
        carta4.setArriba(new TipoCarta(tipos[0], 4));
        carta4.setAbajo(new TipoCarta(tipos[0], 4));;
        cartas.add(carta4);
        Carta carta5 = new Carta(5);
        carta5.setArriba(new TipoCarta(tipos[0], 5));
        carta5.setAbajo(new TipoCarta(tipos[0], 5));;
        cartas.add(carta5);
        Carta carta6 = new Carta(6);
        carta6.setArriba(new TipoCarta(tipos[0], 6));
        carta6.setAbajo(new TipoCarta(tipos[0], 6));;
        cartas.add(carta6);
        Carta carta7 = new Carta(7);
        carta7.setArriba(new TipoCarta(tipos[0], 7));
        carta7.setAbajo(new TipoCarta(tipos[0], 7));;
        cartas.add(carta7);
        Carta carta8 = new Carta(8);
        carta8.setArriba(new TipoCarta(tipos[0], 8));
        carta8.setAbajo(new TipoCarta(tipos[0], 8));;
        cartas.add(carta8);
        
        juegos juego = new juegos(cartas);
        juego.getPuntuacionReyes();
        juego.imprimirJuego();
        assertEquals(133, juego.getPuntuacionReyes(),"se esperaba otro valor");
    }
    @Test
    void testCalcularPuntuacionesCriminal() {
        String[] tipos = {"Rey", "Campesino", "Sacerdote", "Criminal", "Enamorado"};
        List<Carta> cartas = new ArrayList<>();
        Carta carta = new Carta(0);
        carta.setArriba(new TipoCarta(tipos[0], 0));
        carta.setAbajo(new TipoCarta(tipos[0], 0));;
        cartas.add(carta);
        Carta carta1 = new Carta(1);
        carta1.setArriba(new TipoCarta(tipos[0], 1));
        carta1.setAbajo(new TipoCarta(tipos[0], 1));;
        cartas.add(carta1);
        Carta carta2 = new Carta(2);
        carta2.setArriba(new TipoCarta(tipos[0], 2));
        carta2.setAbajo(new TipoCarta(tipos[0], 2));;
        cartas.add(carta2);
        Carta carta3 = new Carta(3);
        carta3.setArriba(new TipoCarta(tipos[0], 3));
        carta3.setAbajo(new TipoCarta(tipos[0], 3));;
        cartas.add(carta3);
        Carta carta4 = new Carta(4);
        carta4.setArriba(new TipoCarta(tipos[0], 4));
        carta4.setAbajo(new TipoCarta(tipos[0], 4));;
        cartas.add(carta4);
        Carta carta5 = new Carta(5);
        carta5.setArriba(new TipoCarta(tipos[0], 5));
        carta5.setAbajo(new TipoCarta(tipos[0], 5));;
        cartas.add(carta5);
        Carta carta6 = new Carta(6);
        carta6.setArriba(new TipoCarta(tipos[0], 6));
        carta6.setAbajo(new TipoCarta(tipos[0], 6));;
        cartas.add(carta6);
        Carta carta7 = new Carta(7);
        carta7.setArriba(new TipoCarta(tipos[0], 7));
        carta7.setAbajo(new TipoCarta(tipos[0], 7));;
        cartas.add(carta7);
        Carta carta8 = new Carta(8);
        carta8.setArriba(new TipoCarta(tipos[0], 8));
        carta8.setAbajo(new TipoCarta(tipos[0], 8));;
        cartas.add(carta8);
        
        juegos juego = new juegos(cartas);
        juego.imprimirJuego();
        assertEquals(133, juego.getPuntuacionReyes(),"se esperaba otro valor");
    }
    @Test
    void testCalcularPuntuacionesEnamorado() {
        String[] tipos = {"Rey", "Campesino", "Sacerdote", "Criminal", "Enamorado"};
        List<Carta> cartas = new ArrayList<>();
        Carta carta = new Carta(0);
        carta.setArriba(new TipoCarta(tipos[0], 0));
        carta.setAbajo(new TipoCarta(tipos[4], 0));;
        cartas.add(carta);
        Carta carta1 = new Carta(1);
        carta1.setArriba(new TipoCarta(tipos[0], 1));
        carta1.setAbajo(new TipoCarta(tipos[4], 1));;
        cartas.add(carta1);
        Carta carta2 = new Carta(2);
        carta2.setArriba(new TipoCarta(tipos[4], 2));
        carta2.setAbajo(new TipoCarta(tipos[0], 2));;
        cartas.add(carta2);
        Carta carta3 = new Carta(3);
        carta3.setArriba(new TipoCarta(tipos[4], 3));
        carta3.setAbajo(new TipoCarta(tipos[4], 3));;
        cartas.add(carta3);
        Carta carta4 = new Carta(4);
        carta4.setArriba(new TipoCarta(tipos[4], 4));
        carta4.setAbajo(new TipoCarta(tipos[0], 4));;
        cartas.add(carta4);
        Carta carta5 = new Carta(5);
        carta5.setArriba(new TipoCarta(tipos[0], 5));
        carta5.setAbajo(new TipoCarta(tipos[0], 5));;
        cartas.add(carta5);
        Carta carta6 = new Carta(6);
        carta6.setArriba(new TipoCarta(tipos[0], 6));
        carta6.setAbajo(new TipoCarta(tipos[0], 6));;
        cartas.add(carta6);
        Carta carta7 = new Carta(7);
        carta7.setArriba(new TipoCarta(tipos[0], 7));
        carta7.setAbajo(new TipoCarta(tipos[0], 7));;
        cartas.add(carta7);
        Carta carta8 = new Carta(8);
        carta8.setArriba(new TipoCarta(tipos[0], 8));
        carta8.setAbajo(new TipoCarta(tipos[0], 8));;
        cartas.add(carta8);
        
        juegos juego = new juegos(cartas);
        juego.imprimirJuego();
        assertEquals(3, juego.getPuntuacionEnamorado(),"se esperaba "+3+" parejas");
    }
//    @Test
//    void testCalcularPuntuaciones_reyNoCuentaVacios() {
//        List<Carta> cartas = new ArrayList<>();
//        cartas.add(new Carta("Rey", 1));
//        cartas.add(new Carta("Vacio", 2));
//        cartas.add(new Carta("Vacio", 3));
    ////        juegos j = new juegos();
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

    public static void main(String[] args) {
        juegosTest x = new juegosTest();
       //x.testCalcularPuntuacionesRey();
        x.testCalcularPuntuacionesEnamorado();
        //x.testCalcularPuntuaciones_reyNoCuentaVacios();
        //x.testCalcularPuntuaciones_sinReyesNoCambia();
        //x.testPrepararCartas_9cartas();
        //x.testPrepararCartas_3niveles();
    }
}
