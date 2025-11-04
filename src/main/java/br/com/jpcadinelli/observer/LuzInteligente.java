package br.com.jpcadinelli.observer;

import java.util.Observable;
import java.util.Observer;

public class LuzInteligente implements Observer {
    private boolean ligada = false;

    @Override
    public void update(Observable o, Object arg) {
        if (arg instanceof Boolean movimento) {
            this.ligada = movimento;
        }
    }

    public boolean isLigada() {
        return ligada;
    }

    public String getEstado() {
        return ligada ? "Luz ligada" : "Luz desligada";
    }
}
