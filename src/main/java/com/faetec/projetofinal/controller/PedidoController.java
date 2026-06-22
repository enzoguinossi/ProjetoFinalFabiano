package com.faetec.projetofinal.controller;

import com.faetec.projetofinal.data.SQLController;
import com.faetec.projetofinal.entity.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PedidoController {

    private final SQLController sql;

    public PedidoController(SQLController sql) {
        this.sql = sql;
    }

    public boolean novoPedido(Pedido pedido) {
        String sql = "INSERT INTO Pedido (data, status, cliente_id, garcom_id, mesa_id) VALUES (?, ?, ?, ?, ?)";
        Object[] params = {
                java.sql.Date.valueOf(pedido.getData()),
                pedido.getStatus().name(),
                pedido.getCliente().getCodigo(),
                pedido.getGarcom().getCodigo(),
                pedido.getMesa().getCodigo()
        };
        int linhas = this.sql.executeUpdate(sql, params);
        return linhas > 0;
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

    public boolean encerrarPedido(Pedido pedido) {
        String sql = "UPDATE Pedido SET status = ? WHERE codigo = ?";
        Object[] params = { StatusPedido.ATENDIDO.name(), pedido.getCodigo() };
        int linhas = this.sql.executeUpdate(sql, params);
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

    private Pedido mapearPedido(Map<String, Object> linha) {
        Pedido p = new Pedido();
        p.setCodigo(((Number) linha.get("codigo")).intValue());
        p.setData(((java.sql.Date) linha.get("data")).toLocalDate());
        p.setStatus(StatusPedido.valueOf((String) linha.get("status")));

        int clienteId = ((Number) linha.get("cliente_id")).intValue();
        int garcomId = ((Number) linha.get("garcom_id")).intValue();
        int mesaId = ((Number) linha.get("mesa_id")).intValue();

        p.setCliente(buscarClientePorId(clienteId));
        p.setGarcom(buscarGarcomPorId(garcomId));
        p.setMesa(buscarMesaPorId(mesaId));

        p.setItens(buscarItensPorPedido(p.getCodigo()));

        return p;
    }

    private Cliente buscarClientePorId(int codigo) {
        String sql = "SELECT * FROM Cliente WHERE codigo = ?";
        Object[] params = { codigo };
        List<Map<String, Object>> linhas = this.sql.executeQuery(sql, params);
        if (linhas.isEmpty()) return null;
        Map<String, Object> linha = linhas.get(0);
        Cliente c = new Cliente();
        c.setCodigo(((Number) linha.get("codigo")).intValue());
        c.setNome((String) linha.get("nome"));
        c.setCidade((String) linha.get("cidade"));
        c.setCelular((String) linha.get("celular"));
        c.setEmail((String) linha.get("email"));
        return c;
    }

    private Garcom buscarGarcomPorId(int codigo) {
        String sql = "SELECT * FROM Garcom WHERE codigo = ?";
        Object[] params = { codigo };
        List<Map<String, Object>> linhas = this.sql.executeQuery(sql, params);
        if (linhas.isEmpty()) return null;
        Map<String, Object> linha = linhas.get(0);
        Garcom g = new Garcom();
        g.setCodigo(((Number) linha.get("codigo")).intValue());
        g.setNome((String) linha.get("nome"));
        g.setTelefone((String) linha.get("telefone"));
        g.setCpf((String) linha.get("cpf"));
        g.setSalario(((Number) linha.get("salario")).doubleValue());
        g.setTurno(TurnosTrabalho.valueOf((String) linha.get("turno")));
        return g;
    }

    private Mesa buscarMesaPorId(int codigo) {
        String sql = "SELECT * FROM Mesa WHERE codigo = ?";
        Object[] params = { codigo };
        List<Map<String, Object>> linhas = this.sql.executeQuery(sql, params);
        if (linhas.isEmpty()) return null;
        Map<String, Object> linha = linhas.get(0);
        Mesa m = new Mesa();
        m.setCodigo(((Number) linha.get("codigo")).intValue());
        m.setQuantidadeLugares(((Number) linha.get("quantidadeLugares")).intValue());
        m.setSetor((String) linha.get("setor"));
        m.setStatus(StatusMesa.valueOf((String) linha.get("status")));
        return m;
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
            item.setPrato(buscarPratoPorId(pratoId));
            itens.add(item);
        }
        return itens;
    }

    private Prato buscarPratoPorId(int codigo) {
        String sql = "SELECT * FROM Prato WHERE codigo = ?";
        Object[] params = { codigo };
        List<Map<String, Object>> linhas = this.sql.executeQuery(sql, params);
        if (linhas.isEmpty()) return null;
        Map<String, Object> linha = linhas.get(0);
        Prato p = new Prato();
        p.setCodigo(((Number) linha.get("codigo")).intValue());
        p.setNome((String) linha.get("nome"));
        p.setDescricao((String) linha.get("descricao"));
        p.setTipo(TiposPrato.valueOf((String) linha.get("tipo")));
        p.setPreco(((Number) linha.get("preco")).doubleValue());
        return p;
    }
}