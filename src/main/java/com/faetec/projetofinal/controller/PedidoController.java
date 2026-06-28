package com.faetec.projetofinal.controller;

import com.faetec.projetofinal.data.SQLController;
import com.faetec.projetofinal.entity.*;
import com.faetec.projetofinal.view.FormularioBase;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PedidoController {

    private final SQLController sql;
    private final ClienteController clienteController;
    private final GarcomController garcomController;
    private final MesaController mesaController;
    private final PratoController pratoController;

    public PedidoController(SQLController sql,
                            ClienteController clienteController,
                            GarcomController garcomController,
                            MesaController mesaController,
                            PratoController pratoController) {
        this.sql = sql;
        this.clienteController = clienteController;
        this.garcomController = garcomController;
        this.mesaController = mesaController;
        this.pratoController = pratoController;
    }

    public int novoPedido(Pedido pedido) {
        String sql = "INSERT INTO Pedido (data, status, cliente_id, garcom_id, mesa_id) VALUES (?, ?, ?, ?, ?)";
        Object[] params = {
                Date.valueOf(pedido.getData()),
                pedido.getStatus().name(),
                pedido.getCliente().getCodigo(),
                pedido.getGarcom().getCodigo(),
                pedido.getMesa().getCodigo()
        };
        return this.sql.executeInsert(sql, params);
    }

    public boolean adicionarItem(Pedido pedido, ItemPedido item) {
        String sql = "INSERT INTO ItemPedido (pedido_id, prato_id, quantidade, precoUnitario, subtotal) VALUES (?, ?, ?, ?, ?)";
        Object[] params = {
                pedido.getCodigo(),
                item.getPrato().getCodigo(),
                item.getQuantidade(),
                item.getPrecoUnitario(),
                item.getSubtotal()
        };
        int linhas = this.sql.executeUpdate(sql, params);
        return linhas > 0;
    }

    public boolean removerItem(Pedido pedido, ItemPedido item) {
        String sql = "DELETE FROM ItemPedido WHERE pedido_id = ? AND prato_id = ?";
        Object[] params = {
                pedido.getCodigo(),
                item.getPrato().getCodigo()
        };
        int linhas = this.sql.executeUpdate(sql, params);
        return linhas > 0;
    }

    public boolean alterarPedido(Pedido pedido) {
        String sql = "UPDATE Pedido SET cliente_id = ?, garcom_id = ?, mesa_id = ?, status = ? WHERE codigo = ?";
        Object[] params = {
                pedido.getCliente().getCodigo(),
                pedido.getGarcom().getCodigo(),
                pedido.getMesa().getCodigo(),
                pedido.getStatus().name(),
                pedido.getCodigo()
        };
        int linhas = this.sql.executeUpdate(sql, params);
        return linhas > 0;
    }

    public boolean excluirPedido(int codigo) {
        String delItens = "DELETE FROM ItemPedido WHERE pedido_id = ?";
        this.sql.executeUpdate(delItens, new Object[]{codigo});
        String sql = "DELETE FROM Pedido WHERE codigo = ?";
        int linhas = this.sql.executeUpdate(sql, new Object[]{codigo});
        return linhas > 0;
    }

    public List<Pedido> listar() {
        String sql = "SELECT * FROM Pedido";
        List<Map<String, Object>> linhas = this.sql.executeQuery(sql, null);
        List<Pedido> pedidos = new ArrayList<>();
        for (Map<String, Object> linha : linhas) {
            pedidos.add(mapearPedido(linha));
        }
        return pedidos;
    }

    public Pedido buscarPorCodigo(int codigo) {
        String sql = "SELECT * FROM Pedido WHERE codigo = ?";
        Object[] params = { codigo };
        List<Map<String, Object>> linhas = this.sql.executeQuery(sql, params);
        if (linhas.isEmpty()) return null;
        return mapearPedido(linhas.get(0));
    }

    private Pedido mapearPedido(Map<String, Object> linha) {
        Pedido p = new Pedido();
        p.setCodigo(((Number) linha.get("codigo")).intValue());
        p.setData(((Date) linha.get("data")).toLocalDate());
        p.setStatus(StatusPedido.valueOf((String) linha.get("status")));

        int clienteId = ((Number) linha.get("cliente_id")).intValue();
        int garcomId = ((Number) linha.get("garcom_id")).intValue();
        int mesaId = ((Number) linha.get("mesa_id")).intValue();

        p.setCliente(clienteController.buscarPorCodigo(clienteId));
        p.setGarcom(garcomController.buscarPorCodigo(garcomId));
        p.setMesa(mesaController.buscarPorCodigo(mesaId));

        p.setItens(buscarItensPorPedido(p.getCodigo()));

        return p;
    }

    private List<ItemPedido> buscarItensPorPedido(int pedidoId) {
        String sql = "SELECT * FROM ItemPedido WHERE pedido_id = ?";
        Object[] params = { pedidoId };
        List<Map<String, Object>> linhas = this.sql.executeQuery(sql, params);
        List<ItemPedido> itens = new ArrayList<>();
        for (Map<String, Object> linha : linhas) {
            ItemPedido item = new ItemPedido();
            item.setQuantidade(((Number) linha.get("quantidade")).intValue());
            item.setPrecoUnitario(((Number) linha.get("precoUnitario")).doubleValue());
            int pratoId = ((Number) linha.get("prato_id")).intValue();
            item.setPrato(pratoController.buscarPorCodigo(pratoId));
            itens.add(item);
        }
        return itens;
    }
}