package com.faetec.projetofinal.view;

import com.faetec.projetofinal.controller.GarcomController;
import com.faetec.projetofinal.entity.Garcom;
import com.faetec.projetofinal.entity.TurnosTrabalho;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;

public class GarcomForm implements FormularioBase {
    private GarcomController controller;
    private JPanel pnlBody;
    private JLabel lblCodigo;
    private JTextField txtCodigo;
    private JLabel lblNome;
    private JTextField txtNome;
    private JLabel lblTelefone;
    private JTextField txtTelefone;
    private JLabel lblSalario;
    private JTextField txtSalario;
    private JLabel lblCPF;
    private JTextField txtCPF;
    private JTable tblGarcons;
    private JPanel content;
    private JPanel pnlBotoes;
    private JButton btnSalvar;
    private JButton btnAlterar;
    private JButton btnExcluir;
    private JButton btnListar;
    private JLabel lblTurno;
    private JComboBox cmbTurno;
    private JScrollPane scrlTbl;

    public GarcomForm(GarcomController controller) {
        this.controller = controller;
        listar();

        cmbTurno.setModel(new DefaultComboBoxModel<>(TurnosTrabalho.values()));

        btnSalvar.addActionListener(e -> salvar());
        btnAlterar.addActionListener(e -> alterar());
        btnExcluir.addActionListener(e -> excluir());
        btnListar.addActionListener(e -> listar());

        tblGarcons.getSelectionModel().addListSelectionListener(this::onTableRowSelected);

        txtCodigo.setEditable(false);
    }

    private void onTableRowSelected(ListSelectionEvent e) {
        if (e.getValueIsAdjusting()) return;
        int row = tblGarcons.getSelectedRow();
        if (row < 0) return;
        DefaultTableModel model = (DefaultTableModel) tblGarcons.getModel();
        txtCodigo.setText(model.getValueAt(row, 0).toString());
        txtNome.setText(model.getValueAt(row, 1).toString());
        txtTelefone.setText(model.getValueAt(row, 2).toString());
        txtCPF.setText(model.getValueAt(row, 3).toString());
        txtSalario.setText(model.getValueAt(row, 4).toString());
        cmbTurno.setSelectedItem(TurnosTrabalho.valueOf(model.getValueAt(row, 5).toString()));
    }

    @Override
    public void salvar() {
        if (!validarCampos()) return;
        Garcom garcom = new Garcom();
        garcom.setNome(txtNome.getText().trim());
        garcom.setTelefone(txtTelefone.getText().trim());
        garcom.setCpf(txtCPF.getText().trim());
        garcom.setSalario(Double.parseDouble(txtSalario.getText().trim()));
        garcom.setTurno((TurnosTrabalho) cmbTurno.getSelectedItem());
        controller.salvar(garcom);
        listar();
        limparCampos();
    }

    @Override
    public void alterar() {
        if (txtCodigo.getText().isEmpty()) return;
        if (!validarCampos()) return;
        Garcom garcom = new Garcom();
        garcom.setGarcomId(Integer.parseInt(txtCodigo.getText()));
        garcom.setNome(txtNome.getText().trim());
        garcom.setTelefone(txtTelefone.getText().trim());
        garcom.setCpf(txtCPF.getText().trim());
        garcom.setSalario(Double.parseDouble(txtSalario.getText().trim()));
        garcom.setTurno((TurnosTrabalho) cmbTurno.getSelectedItem());
        controller.alterar(garcom);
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
        java.util.List<Garcom> lista = controller.listar();
        String[] colunas = {"Código", "Nome", "Telefone", "CPF", "Salário", "Turno"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (Garcom g : lista) {
            model.addRow(new Object[]{
                    g.getGarcomId(), g.getNome(), g.getTelefone(),
                    g.getCpf(), g.getSalario(), g.getTurno().name()
            });
        }
        tblGarcons.setModel(model);
    }

    @Override
    public void limparCampos() {
        txtCodigo.setText("");
        txtNome.setText("");
        txtTelefone.setText("");
        txtCPF.setText("");
        txtSalario.setText("");
        cmbTurno.setSelectedIndex(0);
        txtNome.requestFocusInWindow();
    }

    @Override
    public boolean validarCampos() {
        if (txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(content, "Nome é obrigatório.", "Validação", JOptionPane.WARNING_MESSAGE);
            txtNome.requestFocusInWindow();
            return false;
        }
        try {
            if (!txtSalario.getText().trim().isEmpty()) {
                Double.parseDouble(txtSalario.getText().trim());
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(content, "Salário deve ser um número válido.", "Validação", JOptionPane.WARNING_MESSAGE);
            txtSalario.requestFocusInWindow();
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