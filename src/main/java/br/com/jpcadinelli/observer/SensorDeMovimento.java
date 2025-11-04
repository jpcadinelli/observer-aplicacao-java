package br.com.jpcadinelli.observer;

import java.util.Observable;

public class SensorDeMovimento extends Observable {
    private boolean movimentoDetectado = false;

    public void detectarMovimento(boolean movimento) {
        this.movimentoDetectado = movimento;
        setChanged();
        notifyObservers(movimentoDetectado);
    }

    public boolean isMovimentoDetectado() {
        return movimentoDetectado;
    }
}
