package br.com.jpcadinelli.observer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SensorDeMovimentoTest {

    @Test
    public void testMovimentoAtivaDispositivos() {
        SensorDeMovimento sensor = new SensorDeMovimento();
        LuzInteligente luz = new LuzInteligente();
        AlarmeInteligente alarme = new AlarmeInteligente();

        sensor.addObserver(luz);
        sensor.addObserver(alarme);

        sensor.detectarMovimento(true);

        assertTrue(luz.isLigada());
        assertTrue(alarme.isAtivo());
        assertEquals("Luz ligada", luz.getEstado());
        assertEquals("Alarme disparado", alarme.getEstado());
    }

    @Test
    public void testSemMovimentoDesativaDispositivos() {
        SensorDeMovimento sensor = new SensorDeMovimento();
        LuzInteligente luz = new LuzInteligente();
        AlarmeInteligente alarme = new AlarmeInteligente();

        sensor.addObserver(luz);
        sensor.addObserver(alarme);

        sensor.detectarMovimento(false);

        assertFalse(luz.isLigada());
        assertFalse(alarme.isAtivo());
        assertEquals("Luz desligada", luz.getEstado());
        assertEquals("Alarme desativado", alarme.getEstado());
    }
}
