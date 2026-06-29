package com.faetec.projetofinal.entity;

public class Garcom {
    private int garcomId;
    private String nome;
    private String telefone;
    private String cpf;
    private double salario;
    private TurnosTrabalho turno;

    public Garcom() {}

    public Garcom(int garcomId, String nome, String telefone, String cpf, double salario, TurnosTrabalho turno) {
        this.garcomId = garcomId;
        this.nome = nome;
        this.telefone = telefone;
        this.cpf = cpf;
        this.salario = salario;
        this.turno = turno;
    }

    public int getGarcomId() { return garcomId; }
    public void setGarcomId(int garcomId) { this.garcomId = garcomId; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }

    public TurnosTrabalho getTurno() { return turno; }
    public void setTurno(TurnosTrabalho turno) { this.turno = turno; }

    @Override
    public String toString() {
        return "Garcom{" +
                "garcomId=" + garcomId +
                ", nome='" + nome + '\'' +
                ", telefone='" + telefone + '\'' +
                ", cpf='" + cpf + '\'' +
                ", salario=" + salario +
                ", turno=" + turno +
                '}';
    }
}