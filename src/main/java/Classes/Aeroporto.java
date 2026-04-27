/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

/**
 *
 * @author Giovana
 */
import java.util.ArrayList;
import java.util.List;

public class Aeroporto {
    private String nome;
    private String localizacao;
    private List<Voo> listaVoos;

    public Aeroporto(String nome, String localizacao) {
        this.nome = nome;
        this.localizacao = localizacao;
        this.listaVoos = new ArrayList<>();
    }


    public void adicionarVoo(Voo voo) {
        listaVoos.add(voo);
        System.out.println("Voo " + voo.getNumeroDoVoo() + " adicionado ao aeroporto.");
    }

    public void removerVoo(String numeroDoVoo) {
        for (Voo v : listaVoos) {
            if (v.getNumeroDoVoo().equals(numeroDoVoo)) {
                listaVoos.remove(v);
                System.out.println("Voo " + numeroDoVoo + " removido.");
                return;
            }
        }
        System.out.println("Voo não encontrado.");
    }

    public void listarVoos() {
        for (Voo v : listaVoos) {
            System.out.println(v);
        }
    }

    public List<Voo> calcularVoosComPrejuizo() {
        List<Voo> voosComPrejuizo = new ArrayList<>();
        for (Voo v : listaVoos) {
            if (v.estaAbaixoCapacidadeMinima()) { 
                voosComPrejuizo.add(v);
            }
        }
        return voosComPrejuizo;
    }


    public void iniciarVoo(String numeroDoVoo) {
        for (Voo v : listaVoos) {
            if (v.getNumeroDoVoo().equals(numeroDoVoo)) {
                if (v.getEstado().equals("Aguardando decolagem")) {
                    v.alterarEstado("Voando");

                    for (Passageiro p : v.getListaPassageiros()) {
                        p.getSistemaFidelidade().adicionarPontos(500);
                    }
                    System.out.println("Voo " + numeroDoVoo + " iniciado! Pontos adicionados aos passageiros.");
                } else {
                    System.out.println("Voo " + numeroDoVoo + " não está aguardando decolagem.");
                }
                return;
            }
        }
        System.out.println("Voo não encontrado.");
    }

    public String getNome() { return nome; }
    public String getLocalizacao() { return localizacao; }
}