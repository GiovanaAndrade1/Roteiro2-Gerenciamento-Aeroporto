/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

/**
 *
 * @author Giovana
 */
public class sistemaFidelidade {
    private int pontos;

    public sistemaFidelidade() {
        this.pontos = 0;
    }

    public void adicionarPontos(int pontos) {
        if (pontos > 0) {
            this.pontos += pontos;
        }
    }

    public int getSaldoPontos() {
        return pontos;
    }

    public boolean resgatarPontos(int pontosParaResgate) {
        if (pontosParaResgate <= 0 || pontosParaResgate > this.pontos) {
            return false;
        } else {
            this.pontos -= pontosParaResgate;
            return true;
        }
    }

    @Override
    public String toString() {
        return "Pontos acumulados: " + this.pontos;
    }
}
