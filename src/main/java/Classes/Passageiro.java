/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

/**
 *
 * @author Giovana
 */
public class Passageiro {
    private String nome;
    private String cpf;
    private sistemaFidelidade fidelidade; 

    public Passageiro() {
        this.nome = "";
        this.cpf = "";
        this.fidelidade = new sistemaFidelidade(); 
    }

    public Passageiro(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.fidelidade = new sistemaFidelidade(); 
    }

    
    public sistemaFidelidade getSistemaFidelidade() {
        return fidelidade;
    }

    @Override
    public String toString() {
        return "------------------------\n" +
               "Nome: " + this.nome + "\n" +
               "CPF: " + this.cpf + "\n" +
               this.fidelidade.toString() + "\n" +
               "------------------------";
    }

    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public void setNome(String nome) { this.nome = nome; }
    public void setCpf(String cpf) { this.cpf = cpf; }
}