/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.roteiro2.gerenciamento.aeroporto;
import Classes.Aeroporto;
import Classes.Passageiro;
import Classes.Voo;
  import java.util.List;
/**
 *
 * @author Giovana
 */
public class Roteiro2GerenciamentoAeroporto {
    public static void main(String[] args) {
        Aeroporto aeroporto = new Aeroporto("Aeroporto Internacional de Brasília", "Brasília");

        Voo voo1 = new Voo("BR123", "Nova York", 100);
        Voo voo2 = new Voo("BR456", "Paris", 100);   

        Passageiro p1 = new Passageiro("João Silva",  "12345678900");
        Passageiro p2 = new Passageiro("Maria Souza", "98765432100");
        Passageiro p3 = new Passageiro("Carlos Lima", "11122233300");

        voo1.adicionarEscala("Miami");
        voo1.adicionarEscala("Orlando");

    
        voo1.adicionarPassageiro(p1);
        voo1.adicionarPassageiro(p2);
        voo1.adicionarPassageiro(p3);

  
        aeroporto.adicionarVoo(voo1);
        aeroporto.adicionarVoo(voo2);

        System.out.println("\n--- Iniciando voo BR123 ---");
        aeroporto.iniciarVoo("BR123");

        System.out.println("\n--- Voos com prejuízo ---");
        List<Voo> prejuizo = aeroporto.calcularVoosComPrejuizo();
        for (Voo v : prejuizo) {
            System.out.println(v.getNumeroDoVoo() + " → " + v.getDestino());
        }

        System.out.println("\n--- Pontos do João após o voo ---");
        System.out.println(p1.getSistemaFidelidade().getSaldoPontos() + " pontos");

        System.out.println("\n--- Resgatando pontos ---");
        boolean resgate = p1.getSistemaFidelidade().resgatarPontos(200);
        System.out.println(resgate ? "Resgate OK! Saldo restante: " + p1.getSistemaFidelidade().getSaldoPontos() : "Pontos insuficientes.");
    }
}
