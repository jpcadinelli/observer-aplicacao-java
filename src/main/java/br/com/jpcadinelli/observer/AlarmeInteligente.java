package br.com.jpcadinelli.observer;

import java.util.Observer;
import java.util.Observable;

public class AlarmeInteligente implements Observer {
    private boolean ativo = false;

    @Override
    public void update(Observable o, Object arg) {
        if (arg instanceof Boolean movimento) {
            this.ativo = movimento;
        }
    }

    public boolean isAtivo() {
        return ativo;
    }

    public String getEstado() {
        return ativo ? "Alarme disparado" : "Alarme desativado";
    }
}
