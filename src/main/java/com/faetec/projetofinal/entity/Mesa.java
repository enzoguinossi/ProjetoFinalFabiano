package com.faetec.projetofinal.entity;

public class Mesa {
    private int mesaId;
    private int quantidadeLugares;
    private String setor;
    private StatusMesa status;

    public Mesa() {}

    public Mesa(int mesaId, int quantidadeLugares, String setor, StatusMesa status) {
        this.mesaId = mesaId;
        this.quantidadeLugares = quantidadeLugares;
        this.setor = setor;
        this.status = status;
    }

    public int getMesaId() { return mesaId; }
    public void setMesaId(int mesaId) { this.mesaId = mesaId; }

    public int getQuantidadeLugares() { return quantidadeLugares; }
    public void setQuantidadeLugares(int quantidadeLugares) { this.quantidadeLugares = quantidadeLugares; }

    public String getSetor() { return setor; }
    public void setSetor(String setor) { this.setor = setor; }

    public StatusMesa getStatus() { return status; }
    public void setStatus(StatusMesa status) { this.status = status; }

    @Override
    public String toString() {
        return "Mesa{" +
                "mesaId=" + mesaId +
                ", quantidadeLugares=" + quantidadeLugares +
                ", setor='" + setor + '\'' +
                ", status=" + status +
                '}';
    }
}