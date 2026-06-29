package com.faetec.projetofinal.view;

import com.faetec.projetofinal.controller.ClienteController;
import com.faetec.projetofinal.entity.Cliente;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ClienteForm implements FormularioBase {
    private ClienteController controller;
    private JPanel content;
    private JPanel pnlBotoes;
    private JPanel pnlBody;
    private JButton btnSalvar;
    private JButton btnAlterar;
    private JButton btnExcluir;
    private JButton btnListar;
    private JButton btnFechar;
    private JTextField txtCodigo;
    private JTable tblClientes;
    private JLabel lblCodigo;
    private JLabel lblNome;
    private JTextField txtNome;
    private JLabel lblCidade;
    private JTextField txtCidade;
    private JLabel lblCelular;
    private JTextField txtCelular;
    private JLabel lblEmail;
    private JTextField txtEmail;
    private JScrollPane scrlTbl;

    public ClienteForm(ClienteController controller) {
        this.controller = controller;
        listar();

        btnSalvar.addActionListener(e -> salvar());
        btnAlterar.addActionListener(e -> alterar());
        btnExcluir.addActionListener(e -> excluir());
        btnListar.addActionListener(e -> listar());

        tblClientes.getSelectionModel().addListSelectionListener(this::onTableRowSelected);

        txtCodigo.setEditable(false);
    }

    private void onTableRowSelected(ListSelectionEvent e) {
        if (e.getValueIsAdjusting()) return;
        int row = tblClientes.getSelectedRow();
        if (row < 0) return;
        DefaultTableModel model = (DefaultTableModel) tblClientes.getModel();
        txtCodigo.setText(model.getValueAt(row, 0).toString());
        txtNome.setText(model.getValueAt(row, 1).toString());
        txtCidade.setText(model.getValueAt(row, 2).toString());
        txtCelular.setText(model.getValueAt(row, 3).toString());
        txtEmail.setText(model.getValueAt(row, 4).toString());
    }

    @Override
    public void salvar() {
        if (!validarCampos()) return;
        Cliente cliente = new Cliente();
        cliente.setNome(txtNome.getText().trim());
        cliente.setCidade(txtCidade.getText().trim());
        cliente.setCelular(txtCelular.getText().trim());
        cliente.setEmail(txtEmail.getText().trim());
        controller.salvar(cliente);
        listar();
        limparCampos();
    }

    @Override
    public void alterar() {
        if (txtCodigo.getText().isEmpty()) return;
        if (!validarCampos()) return;
        Cliente cliente = new Cliente();
        cliente.setClienteId(Integer.parseInt(txtCodigo.getText()));
        cliente.setNome(txtNome.getText().trim());
        cliente.setCidade(txtCidade.getText().trim());
        cliente.setCelular(txtCelular.getText().trim());
        cliente.setEmail(txtEmail.getText().trim());
        controller.alterar(cliente);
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
        java.util.List<Cliente> lista = controller.listar();
        String[] colunas = {"Código", "Nome", "Cidade", "Celular", "Email"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (Cliente c : lista) {
            model.addRow(new Object[]{
                    c.getClienteId(), c.getNome(), c.getCidade(),
                    c.getCelular(), c.getEmail()
            });
        }
        tblClientes.setModel(model);
    }

    @Override
    public void limparCampos() {
        txtCodigo.setText("");
        txtNome.setText("");
        txtCidade.setText("");
        txtCelular.setText("");
        txtEmail.setText("");
        txtNome.requestFocusInWindow();
    }

    @Override
    public boolean validarCampos() {
        if (txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(content, "Nome é obrigatório.", "Validação", JOptionPane.WARNING_MESSAGE);
            txtNome.requestFocusInWindow();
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