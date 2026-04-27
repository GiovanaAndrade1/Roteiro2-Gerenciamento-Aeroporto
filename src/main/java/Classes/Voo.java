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

public class Voo {
    private String numeroDoVoo;
    private String destino;
    private int capacidadeMaxima;
    private List<Passageiro> listaPassageiros;
    private List<String> escalas;
    private String estado;
    private static final int CAPACIDADE_MINIMA = 5; 

    public Voo() {
        this.numeroDoVoo = "";
        this.destino = "";
        this.capacidadeMaxima = 0;
        this.listaPassageiros = new ArrayList<>();
        this.escalas = new ArrayList<>();
        this.estado = "Aguardando decolagem";
    }

    public Voo(String numeroDoVoo, String destino, int capacidadeMaxima) {
        this.numeroDoVoo = numeroDoVoo;
        this.destino = destino;
        this.capacidadeMaxima = capacidadeMaxima;
        this.listaPassageiros = new ArrayList<>();
        this.escalas = new ArrayList<>();
        this.estado = "Aguardando decolagem";
    }

   
    public void adicionarPassageiro(Passageiro passageiro) {
        if (listaPassageiros.size() < capacidadeMaxima) {
            listaPassageiros.add(passageiro);
            System.out.println(passageiro.getNome() + " embarcou no voo " + this.numeroDoVoo);
        } else {
            System.out.println("Voo lotado! Não foi possível adicionar " + passageiro.getNome());
        }
    }

    public void removerPassageiro(String cpf) {
        for (Passageiro p : listaPassageiros) {
            if (p.getCpf().equals(cpf)) {
                listaPassageiros.remove(p);
                System.out.println("Passageiro removido do voo.");
                return;
            }
        }
        System.out.println("Passageiro não encontrado no voo.");
    }


    public void adicionarEscala(String cidade) {
        escalas.add(cidade);
    }

    public void removerEscala(String cidade) {
        if (!escalas.remove(cidade)) {
            System.out.println("Escala não encontrada.");
        }
    }

 
    public void alterarEstado(String novoEstado) {
        this.estado = novoEstado;
        System.out.println("Voo " + this.numeroDoVoo + " agora está: " + novoEstado);
    }

    
    public boolean estaAbaixoCapacidadeMinima() {
        return listaPassageiros.size() < CAPACIDADE_MINIMA;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("========================\n");
        sb.append("Voo: ").append(this.numeroDoVoo).append("\n");
        sb.append("Destino: ").append(this.destino).append("\n");
        sb.append("Estado: ").append(this.estado).append("\n");
        sb.append("Passageiros: ").append(listaPassageiros.size())
          .append("/").append(capacidadeMaxima).append("\n");
        if (!escalas.isEmpty()) {
            sb.append("Escalas: ").append(String.join(" → ", escalas)).append("\n");
        }
        sb.append("========================");
        return sb.toString();
    }

    public String getNumeroDoVoo() { return numeroDoVoo; }
    public String getDestino() { return destino; }
    public String getEstado() { return estado; }
    public int getCapacidadeMaxima() { return capacidadeMaxima; }
    public List<Passageiro> getListaPassageiros() { return listaPassageiros; }
    public List<String> getEscalas() { return escalas; }
}
