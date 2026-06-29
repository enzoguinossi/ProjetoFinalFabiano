package com.faetec.projetofinal.view;

import com.faetec.projetofinal.controller.PratoController;
import com.faetec.projetofinal.entity.Prato;
import com.faetec.projetofinal.entity.TiposPrato;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;

public class PratoForm implements FormularioBase {
    private PratoController controller;
    private JPanel pnlBody;
    private JLabel lblCodigo;
    private JTextField txtCodigo;
    private JLabel lblNome;
    private JTextField txtNome;
    private JLabel lblDescricao;
    private JTextField txtDescricao;
    private JLabel lblTipo;
    private JComboBox cmbTipo;
    private JTable tblPratos;
    private JPanel pnlBotoes;
    private JButton btnSalvar;
    private JButton btnAlterar;
    private JButton btnExcluir;
    private JButton btnListar;
    private JPanel content;
    private JLabel lblPreco;
    private JTextField txtPreco;
    private JScrollPane scrlTbl;

    public PratoForm(PratoController controller) {
        this.controller = controller;
        listar();

        cmbTipo.setModel(new DefaultComboBoxModel<>(TiposPrato.values()));

        btnSalvar.addActionListener(e -> salvar());
        btnAlterar.addActionListener(e -> alterar());
        btnExcluir.addActionListener(e -> excluir());
        btnListar.addActionListener(e -> listar());

        tblPratos.getSelectionModel().addListSelectionListener(this::onTableRowSelected);

        txtCodigo.setEditable(false);
    }

    private void onTableRowSelected(ListSelectionEvent e) {
        if (e.getValueIsAdjusting()) return;
        int row = tblPratos.getSelectedRow();
        if (row < 0) return;
        DefaultTableModel model = (DefaultTableModel) tblPratos.getModel();
        txtCodigo.setText(model.getValueAt(row, 0).toString());
        txtNome.setText(model.getValueAt(row, 1).toString());
        txtDescricao.setText(model.getValueAt(row, 2).toString());
        cmbTipo.setSelectedItem(TiposPrato.valueOf(model.getValueAt(row, 3).toString()));
        txtPreco.setText(model.getValueAt(row, 4).toString());
    }

    @Override
    public void salvar() {
        if (!validarCampos()) return;
        Prato prato = new Prato();
        prato.setNome(txtNome.getText().trim());
        prato.setDescricao(txtDescricao.getText().trim());
        prato.setTipo((TiposPrato) cmbTipo.getSelectedItem());
        prato.setPreco(Double.parseDouble(txtPreco.getText().trim()));
        controller.salvar(prato);
        listar();
        limparCampos();
    }

    @Override
    public void alterar() {
        if (txtCodigo.getText().isEmpty()) return;
        if (!validarCampos()) return;
        Prato prato = new Prato();
        prato.setPratoId(Integer.parseInt(txtCodigo.getText()));
        prato.setNome(txtNome.getText().trim());
        prato.setDescricao(txtDescricao.getText().trim());
        prato.setTipo((TiposPrato) cmbTipo.getSelectedItem());
        prato.setPreco(Double.parseDouble(txtPreco.getText().trim()));
        controller.alterar(prato);
        listar();
        limparCampos();
    }

    @Override
    public void excluir() {
        if (txtCodigo.getText().isEmpty()) return;
        int codigo = Integer.parseInt(txtCodigo.getText());
        controller.excluir(codigo);
        listar();
        limparCampos();
    }

    @Override
    public void listar() {
        java.util.List<Prato> lista = controller.listar();
        String[] colunas = {"Código", "Nome", "Descrição", "Tipo", "Preço"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (Prato p : lista) {
            model.addRow(new Object[]{
                    p.getPratoId(), p.getNome(), p.getDescricao(),
                    p.getTipo().name(), p.getPreco()
            });
        }
        tblPratos.setModel(model);
    }

    @Override
    public void limparCampos() {
        txtCodigo.setText("");
        txtNome.setText("");
        txtDescricao.setText("");
        txtPreco.setText("");
        cmbTipo.setSelectedIndex(0);
        txtNome.requestFocusInWindow();
    }

    @Override
    public boolean validarCampos() {
        if (txtNome.getText().isBlank()) {
            JOptionPane.showMessageDialog(content, "Nome é obrigatório.", "Validação", JOptionPane.WARNING_MESSAGE);
            txtNome.requestFocusInWindow();
            return false;
        }
        try {
            if (!txtPreco.getText().isBlank()) {
                Double.parseDouble(txtPreco.getText().trim());
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(content, "Preço deve ser um número válido.", "Validação", JOptionPane.WARNING_MESSAGE);
            txtPreco.requestFocusInWindow();
            return false;
        }
        return true;
    }

    public JPanel getPnlBody() {
        return pnlBody;
    }

    public JPanel getPnlBotoes() {
        return pnlBotoes;
    }
}