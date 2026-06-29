package com.faetec.projetofinal.controller;

import com.faetec.projetofinal.data.SQLController;
import com.faetec.projetofinal.entity.Prato;
import com.faetec.projetofinal.entity.TiposPrato;

import java.util.List;
import java.util.Map;

public class PratoController {

    private final SQLController sql;

    public PratoController(SQLController sql) {
        this.sql = sql;
    }

    public boolean salvar(Prato prato) {
        String sql = "INSERT INTO Prato (nome, descricao, tipo, preco) VALUES (?, ?, ?, ?)";
        Object[] params = {
                prato.getNome(),
                prato.getDescricao(),
                prato.getTipo().name(),
                prato.getPreco()
        };
        int linhas = this.sql.executeUpdate(sql, params);
        return linhas > 0;
    }

    public boolean alterar(Prato prato) {
        String sql = "UPDATE Prato SET nome = ?, descricao = ?, tipo = ?, preco = ? WHERE prato_id = ?";
        Object[] params = {
                prato.getNome(),
                prato.getDescricao(),
                prato.getTipo().name(),
                prato.getPreco(),
                prato.getPratoId()
        };
        int linhas = this.sql.executeUpdate(sql, params);
        return linhas > 0;
    }

    public boolean excluir(int codigo) {
        String sql = "DELETE FROM Prato WHERE prato_id = ?";
        Object[] params = { codigo };
        int linhas = this.sql.executeUpdate(sql, params);
        return linhas > 0;
    }

    public List<Prato> listar() {
        String sql = "SELECT * FROM Prato";
        List<Map<String, Object>> linhas = this.sql.executeQuery(sql, null);
        return linhas.stream().map(this::mapearPrato).toList();
    }

    public Prato buscarPorCodigo(int codigo) {
        String sql = "SELECT * FROM Prato WHERE prato_id = ?";
        Object[] params = { codigo };
        List<Map<String, Object>> linhas = this.sql.executeQuery(sql, params);
        if (linhas.isEmpty()) return null;
        return mapearPrato(linhas.getFirst());
    }

    private Prato mapearPrato(Map<String, Object> linha) {
        Prato p = new Prato();
        p.setPratoId(((Number) linha.get("prato_id")).intValue());
        p.setNome((String) linha.get("nome"));
        p.setDescricao((String) linha.get("descricao"));
        p.setTipo(TiposPrato.valueOf((String) linha.get("tipo")));
        p.setPreco(((Number) linha.get("preco")).doubleValue());
        return p;
    }
}