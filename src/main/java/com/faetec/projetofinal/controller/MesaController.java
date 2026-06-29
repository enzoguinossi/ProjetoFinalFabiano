package com.faetec.projetofinal.controller;

import com.faetec.projetofinal.data.SQLController;
import com.faetec.projetofinal.entity.Mesa;
import com.faetec.projetofinal.entity.StatusMesa;

import java.util.List;
import java.util.Map;

public class MesaController {

    private final SQLController sql;

    public MesaController(SQLController sql) {
        this.sql = sql;
    }

    public boolean salvar(Mesa mesa) {
        String sql = "INSERT INTO Mesa (quantidadeLugares, setor, status) VALUES (?, ?, ?)";
        Object[] params = {
                mesa.getQuantidadeLugares(),
                mesa.getSetor(),
                mesa.getStatus().name()
        };
        int linhas = this.sql.executeUpdate(sql, params);
        return linhas > 0;
    }
    public boolean alterar(Mesa mesa) {
        String sql = "UPDATE Mesa SET quantidadeLugares = ?, setor = ?, status = ? WHERE mesa_id = ?";
        Object[] params = {
                mesa.getQuantidadeLugares(),
                mesa.getSetor(),
                mesa.getStatus().name(),
                mesa.getMesaId()
        };
        int linhas = this.sql.executeUpdate(sql, params);
        return linhas > 0;
    }

    public boolean excluir(int codigo) {
        String sql = "DELETE FROM Mesa WHERE mesa_id = ?";
        Object[] params = { codigo };
        int linhas = this.sql.executeUpdate(sql, params);
        return linhas > 0;
    }

    public List<Mesa> listar() {
        String sql = "SELECT * FROM Mesa";
        List<Map<String, Object>> linhas = this.sql.executeQuery(sql, null);
        return linhas.stream().map(this::mapearMesa).toList();
    }

    public Mesa buscarPorCodigo(int codigo) {
        String sql = "SELECT * FROM Mesa WHERE mesa_id = ?";
        Object[] params = { codigo };
        List<Map<String, Object>> linhas = this.sql.executeQuery(sql, params);
        if (linhas.isEmpty()) return null;
        return mapearMesa(linhas.getFirst());
    }

    private Mesa mapearMesa(Map<String, Object> linha) {
        Mesa m = new Mesa();
        m.setMesaId(((Number) linha.get("mesa_id")).intValue());
        m.setQuantidadeLugares(((Number) linha.get("quantidadeLugares")).intValue());
        m.setSetor((String) linha.get("setor"));
        m.setStatus(StatusMesa.valueOf((String) linha.get("status")));
        return m;
    }
}