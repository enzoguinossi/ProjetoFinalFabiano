package com.faetec.projetofinal.view;

import com.faetec.projetofinal.controller.*;
import com.faetec.projetofinal.entity.*;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class PedidoForm implements FormularioBase {
    private PedidoController controller;
    private ClienteController clienteController;
    private GarcomController garcomController;
    private MesaController mesaController;
    private PratoController pratoController;
    private JPanel pnlBody;
    private JLabel lblCodigo;
    private JTextField txtCodigo;
    private JLabel lblData;
    private JTextField txtData;
    private JLabel lblGarcom;
    private JComboBox<Garcom> cmbGarcom;
    private JLabel lblCliente;
    private JComboBox<Cliente> cmbCliente;
    private JPanel pnlBotoes;
    private JButton btnNovoPedido;
    private JButton btnAdicionarItem;
    private JButton btnRemoverItem;
    private JButton btnExcluirPedido;
    private JPanel content;
    private JLabel lblMesa;
    private JComboBox<Mesa> cmbMesa;
    private JLabel lblStatus;
    private JComboBox<StatusPedido> cmbStatus;
    private JTextField txtTotalPagar;
    private JLabel lblTotalPagar;
    private JTable tblItensPedido;
    private JScrollPane scrlTblItens;
    private JScrollPane scrlTblPedidos;
    private JButton btnListar;
    private JTable tblPedidos;
    private JButton alterarPedidoButton;

    private Pedido pedidoAtual;

    public PedidoForm(PedidoController controller,
                     ClienteController clienteController,
                     GarcomController garcomController,
                     MesaController mesaController,
                     PratoController pratoController) {
        this.controller = controller;
        this.clienteController = clienteController;
        this.garcomController = garcomController;
        this.mesaController = mesaController;
        this.pratoController = pratoController;

        cmbStatus.setModel(new DefaultComboBoxModel<>(StatusPedido.values()));

        btnNovoPedido.addActionListener(e -> salvar());
        btnAdicionarItem.addActionListener(e -> adicionarItem());
        btnRemoverItem.addActionListener(e -> removerItem());
        btnExcluirPedido.addActionListener(e -> excluir());
        btnListar.addActionListener(e -> listar());
        alterarPedidoButton.addActionListener(e -> alterar());

        tblItensPedido.getSelectionModel().addListSelectionListener(this::onItemTableRowSelected);
        tblPedidos.getSelectionModel().addListSelectionListener(this::onPedidoTableRowSelected);

        txtCodigo.setEditable(false);
        txtData.setEditable(false);
        txtTotalPagar.setEditable(false);

        configurarRenderizacaoCombos();
        carregarCombos();
        listar();
    }

    private void configurarRenderizacaoCombos() {
        cmbCliente.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                if (value instanceof Cliente c) {
                    value = c.getClienteId() + " - " + c.getNome();
                }
                return super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            }
        });
        cmbGarcom.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                if (value instanceof Garcom g) {
                    value = g.getGarcomId() + " - " + g.getNome();
                }
                return super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            }
        });
        cmbMesa.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                if (value instanceof Mesa m) {
                    value = "Mesa " + m.getMesaId() + " - " + m.getSetor();
                }
                return super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            }
        });
    }

    private void carregarCombos() {
        DefaultComboBoxModel<Cliente> modelCliente = new DefaultComboBoxModel<>();
        for (Cliente c : clienteController.listar()) modelCliente.addElement(c);
        cmbCliente.setModel(modelCliente);

        DefaultComboBoxModel<Garcom> modelGarcom = new DefaultComboBoxModel<>();
        for (Garcom g : garcomController.listar()) modelGarcom.addElement(g);
        cmbGarcom.setModel(modelGarcom);

        DefaultComboBoxModel<Mesa> modelMesa = new DefaultComboBoxModel<>();
        for (Mesa m : mesaController.listar()) modelMesa.addElement(m);
        cmbMesa.setModel(modelMesa);
    }

    private void onItemTableRowSelected(ListSelectionEvent e) {
    }

    private void onPedidoTableRowSelected(ListSelectionEvent e) {
        if (e.getValueIsAdjusting()) return;
        int row = tblPedidos.getSelectedRow();
        if (row < 0) return;

        int codigo = (int) tblPedidos.getModel().getValueAt(row, 0);
        carregarPedido(codigo);
    }

    private void carregarPedido(int codigo) {
        pedidoAtual = controller.buscarPorCodigo(codigo);
        if (pedidoAtual == null) return;

        txtCodigo.setText(String.valueOf(pedidoAtual.getPedidoId()));
        txtData.setText(pedidoAtual.getData().toString());
        cmbStatus.setSelectedItem(pedidoAtual.getStatus());
        cmbCliente.setSelectedItem(pedidoAtual.getCliente());
        cmbGarcom.setSelectedItem(pedidoAtual.getGarcom());
        cmbMesa.setSelectedItem(pedidoAtual.getMesa());
        atualizarTabelaItens();
    }

    @Override
    public void listar() {
        java.util.List<Pedido> pedidos = controller.listar();
        String[] colunas = {"Código", "Mesa", "Status"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (Pedido p : pedidos) {
            String mesa = "Mesa " + p.getMesa().getMesaId();
            model.addRow(new Object[]{
                    p.getPedidoId(), mesa, p.getStatus().name()
            });
        }
        tblPedidos.setModel(model);
    }

    @Override
    public void salvar() {
        if (cmbCliente.getSelectedItem() == null || cmbGarcom.getSelectedItem() == null || cmbMesa.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(content, "Selecione Cliente, Garçom e Mesa.", "Validação", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Pedido pedido = new Pedido();
        pedido.setData(LocalDate.now());
        pedido.setStatus(StatusPedido.PENDENTE);
        pedido.setCliente((Cliente) cmbCliente.getSelectedItem());
        pedido.setGarcom((Garcom) cmbGarcom.getSelectedItem());
        pedido.setMesa((Mesa) cmbMesa.getSelectedItem());

        int codigo = controller.novoPedido(pedido);
        if (codigo <= 0) {
            JOptionPane.showMessageDialog(content, "Erro ao criar pedido.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        pedidoAtual = controller.buscarPorCodigo(codigo);
        txtCodigo.setText(String.valueOf(pedidoAtual.getPedidoId()));
        txtData.setText(pedidoAtual.getData().toString());
        cmbStatus.setSelectedItem(pedidoAtual.getStatus());
        atualizarTabelaItens();
        listar();
    }

    private void adicionarItem() {
        if (pedidoAtual == null) {
            JOptionPane.showMessageDialog(content, "Crie um novo pedido primeiro.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        java.util.List<Prato> pratos = pratoController.listar();
        if (pratos.isEmpty()) {
            JOptionPane.showMessageDialog(content, "Nenhum prato cadastrado.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        JComboBox<Prato> cmbPrato = new JComboBox<>();
        cmbPrato.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                if (value instanceof Prato p) {
                    value = p.getPratoId() + " - " + p.getNome() + " (R$ " + String.format("%.2f", p.getPreco()) + ")";
                }
                return super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            }
        });
        for (Prato p : pratos) cmbPrato.addItem(p);

        JSpinner spnQuantidade = new JSpinner(new SpinnerNumberModel(1, 1, 999, 1));

        JPanel panel = new JPanel(new GridLayout(2, 2, 5, 5));
        panel.add(new JLabel("Prato:"));
        panel.add(cmbPrato);
        panel.add(new JLabel("Quantidade:"));
        panel.add(spnQuantidade);

        int opcao = JOptionPane.showConfirmDialog(content, panel, "Adicionar Item", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (opcao != JOptionPane.OK_OPTION) return;

        Prato prato = (Prato) cmbPrato.getSelectedItem();
        int quantidade = (int) spnQuantidade.getValue();

        ItemPedido item = new ItemPedido(quantidade, prato);
        controller.adicionarItem(pedidoAtual, item);
        pedidoAtual = controller.buscarPorCodigo(pedidoAtual.getPedidoId());
        atualizarTabelaItens();
    }

    private void removerItem() {
        if (pedidoAtual == null) return;
        int row = tblItensPedido.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(content, "Selecione um item na tabela.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String nomePrato = tblItensPedido.getValueAt(row, 0).toString();
        int confirm = JOptionPane.showConfirmDialog(content, "Remover " + nomePrato + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        ItemPedido item = pedidoAtual.getItens().get(row);
        controller.removerItem(pedidoAtual, item);
        pedidoAtual = controller.buscarPorCodigo(pedidoAtual.getPedidoId());
        atualizarTabelaItens();
    }

    private void atualizarTabelaItens() {
        String[] colunas = {"Prato", "Quantidade", "Preço Unit.", "Subtotal"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        if (pedidoAtual != null && pedidoAtual.getItens() != null) {
            for (ItemPedido item : pedidoAtual.getItens()) {
                model.addRow(new Object[]{
                        item.getPrato().getNome(),
                        item.getQuantidade(),
                        String.format("%.2f", item.getPrecoUnitario()),
                        String.format("%.2f", item.getSubtotal())
                });
            }
        }

        tblItensPedido.setModel(model);
        txtTotalPagar.setText(String.format("%.2f", pedidoAtual != null ? pedidoAtual.calcularTotal() : 0.0));
    }

    @Override
    public void alterar() {
        if (pedidoAtual == null) return;
        if (cmbCliente.getSelectedItem() == null || cmbGarcom.getSelectedItem() == null || cmbMesa.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(content, "Selecione Cliente, Garçom e Mesa.", "Validação", JOptionPane.WARNING_MESSAGE);
            return;
        }
        pedidoAtual.setCliente((Cliente) cmbCliente.getSelectedItem());
        pedidoAtual.setGarcom((Garcom) cmbGarcom.getSelectedItem());
        pedidoAtual.setMesa((Mesa) cmbMesa.getSelectedItem());
        pedidoAtual.setStatus((StatusPedido) cmbStatus.getSelectedItem());
        controller.alterarPedido(pedidoAtual);
        pedidoAtual = controller.buscarPorCodigo(pedidoAtual.getPedidoId());
        listar();
        JOptionPane.showMessageDialog(content, "Pedido alterado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void excluir() {
        if (pedidoAtual == null) return;
        int confirm = JOptionPane.showConfirmDialog(content, "Excluir pedido " + pedidoAtual.getPedidoId() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;
        controller.excluirPedido(pedidoAtual.getPedidoId());
        limparCampos();
    }

    @Override
    public void limparCampos() {
        pedidoAtual = null;
        txtCodigo.setText("");
        txtData.setText("");
        txtTotalPagar.setText("0,00");
        cmbStatus.setSelectedIndex(0);
        if (cmbCliente.getModel().getSize() > 0) cmbCliente.setSelectedIndex(0);
        if (cmbGarcom.getModel().getSize() > 0) cmbGarcom.setSelectedIndex(0);
        if (cmbMesa.getModel().getSize() > 0) cmbMesa.setSelectedIndex(0);
        atualizarTabelaItens();
        listar();
    }

    @Override
    public boolean validarCampos() {
        return true;
    }

    public JPanel getPnlBody() {
        return pnlBody;
    }

    public JPanel getPnlBotoes() {
        return pnlBotoes;
    }
}