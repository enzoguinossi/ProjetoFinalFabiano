package com.faetec.projetofinal.controller;

import com.faetec.projetofinal.data.SQLController;
import com.faetec.projetofinal.entity.Garcom;
import com.faetec.projetofinal.entity.TurnosTrabalho;

import java.util.List;
import java.util.Map;

public class GarcomController {

    private final SQLController sql;

    public GarcomController(SQLController sql) {
        this.sql = sql;
    }

    public boolean salvar(Garcom garcom) {
        String sql = "INSERT INTO Garcom (nome, telefone, cpf, salario, turno) VALUES (?, ?, ?, ?, ?)";
        Object[] params = {
                garcom.getNome(),
                garcom.getTelefone(),
                garcom.getCpf(),
                garcom.getSalario(),
                garcom.getTurno().name()
        };
        int linhas = this.sql.executeUpdate(sql, params);
        return linhas > 0;
    }

    public boolean alterar(Garcom garcom) {
        String sql = "UPDATE Garcom SET nome = ?, telefone = ?, cpf = ?, salario = ?, turno = ? WHERE garcom_id = ?";
        Object[] params = {
                garcom.getNome(),
                garcom.getTelefone(),
                garcom.getCpf(),
                garcom.getSalario(),
                garcom.getTurno().name(),
                garcom.getGarcomId()
        };
        int linhas = this.sql.executeUpdate(sql, params);
        return linhas > 0;
    }

    public boolean excluir(int codigo) {
        String sql = "DELETE FROM Garcom WHERE garcom_id = ?";
        Object[] params = { codigo };
        int linhas = this.sql.executeUpdate(sql, params);
        return linhas > 0;
    }

    public List<Garcom> listar() {
        String sql = "SELECT * FROM Garcom";
        List<Map<String, Object>> linhas = this.sql.executeQuery(sql, null);
        return linhas.stream().map(this::mapearGarcom).toList();
    }

    public Garcom buscarPorCodigo(int codigo) {
        String sql = "SELECT * FROM Garcom WHERE garcom_id = ?";
        Object[] params = { codigo };
        List<Map<String, Object>> linhas = this.sql.executeQuery(sql, params);
        if (linhas.isEmpty()) return null;
        return mapearGarcom(linhas.getFirst());
    }

    private Garcom mapearGarcom(Map<String, Object> linha) {
        Garcom g = new Garcom();
        g.setGarcomId(((Number) linha.get("garcom_id")).intValue());
        g.setNome((String) linha.get("nome"));
        g.setTelefone((String) linha.get("telefone"));
        g.setCpf((String) linha.get("cpf"));
        g.setSalario(((Number) linha.get("salario")).doubleValue());
        g.setTurno(TurnosTrabalho.valueOf((String) linha.get("turno")));
        return g;
    }
}