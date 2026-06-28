package com.faetec.projetofinal.view;

import com.faetec.projetofinal.controller.MesaController;
import com.faetec.projetofinal.entity.Mesa;
import com.faetec.projetofinal.entity.StatusMesa;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;

public class MesaForm implements FormularioBase {
    private static final int MIN_LUGARES = 1;
    private static final int MAX_LUGARES = 999;
    private static final int PASSO_LUGARES = 1;

    private MesaController controller;
    private JPanel pnlBody;
    private JLabel lblCodigo;
    private JTextField txtCodigo;
    private JLabel lblQuantidadeLugares;
    private JSpinner spnQuantidadeLugares;
    private JLabel lblSetor;
    private JTextField txtSetor;
    private JTable tblMesas;
    private JPanel content;
    private JPanel pnlBotoes;
    private JButton btnSalvar;
    private JButton btnAlterar;
    private JButton btnExcluir;
    private JButton btnListar;
    private JLabel lblSituacao;
    private JComboBox cmbSituacao;
    private JScrollPane scrlTbl;

    public MesaForm(MesaController controller) {
        this.controller = controller;
        listar();

        cmbSituacao.setModel(new DefaultComboBoxModel<>(StatusMesa.values()));
        spnQuantidadeLugares.setModel(new SpinnerNumberModel(MIN_LUGARES, MIN_LUGARES, MAX_LUGARES, PASSO_LUGARES));

        btnSalvar.addActionListener(e -> salvar());
        btnAlterar.addActionListener(e -> alterar());
        btnExcluir.addActionListener(e -> excluir());
        btnListar.addActionListener(e -> listar());

        tblMesas.getSelectionModel().addListSelectionListener(this::onTableRowSelected);

        txtCodigo.setEditable(false);
    }

    private void onTableRowSelected(ListSelectionEvent e) {
        if (e.getValueIsAdjusting()) return;
        int row = tblMesas.getSelectedRow();
        if (row < 0) return;
        DefaultTableModel model = (DefaultTableModel) tblMesas.getModel();
        txtCodigo.setText(model.getValueAt(row, 0).toString());
        spnQuantidadeLugares.setValue(model.getValueAt(row, 1));
        txtSetor.setText(model.getValueAt(row, 2).toString());
        cmbSituacao.setSelectedItem(StatusMesa.valueOf(model.getValueAt(row, 3).toString()));
    }

    @Override
    public void salvar() {
        if (!validarCampos()) return;
        Mesa mesa = new Mesa();
        mesa.setQuantidadeLugares((int) spnQuantidadeLugares.getValue());
        mesa.setSetor(txtSetor.getText().trim());
        mesa.setStatus((StatusMesa) cmbSituacao.getSelectedItem());
        controller.salvar(mesa);
        listar();
        limparCampos();
    }

    @Override
    public void alterar() {
        if (txtCodigo.getText().isEmpty()) return;
        if (!validarCampos()) return;
        Mesa mesa = new Mesa();
        mesa.setCodigo(Integer.parseInt(txtCodigo.getText()));
        mesa.setQuantidadeLugares((int) spnQuantidadeLugares.getValue());
        mesa.setSetor(txtSetor.getText().trim());
        mesa.setStatus((StatusMesa) cmbSituacao.getSelectedItem());
        controller.alterar(mesa);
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
        java.util.List<Mesa> lista = controller.listar();
        String[] colunas = {"Código", "Lugares", "Setor", "Situação"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (Mesa m : lista) {
            model.addRow(new Object[]{
                    m.getCodigo(), m.getQuantidadeLugares(),
                    m.getSetor(), m.getStatus().name()
            });
        }
        tblMesas.setModel(model);
    }

    @Override
    public void limparCampos() {
        txtCodigo.setText("");
        spnQuantidadeLugares.setValue(MIN_LUGARES);
        txtSetor.setText("");
        cmbSituacao.setSelectedIndex(0);
        spnQuantidadeLugares.requestFocusInWindow();
    }

    @Override
    public boolean validarCampos() {
        int lugares = (int) spnQuantidadeLugares.getValue();
        if (lugares < MIN_LUGARES) {
            JOptionPane.showMessageDialog(content, "Quantidade de lugares deve ser no mínimo " + MIN_LUGARES + ".", "Validação", JOptionPane.WARNING_MESSAGE);
            spnQuantidadeLugares.requestFocusInWindow();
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