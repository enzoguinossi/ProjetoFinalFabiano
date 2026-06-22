package com.faetec.projetofinal.view;

import com.faetec.projetofinal.controller.PratoController;
import javax.swing.*;

public class PratoForm {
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
    private JPanel pnlTabela;
    private JTable tblPratos;
    private JPanel pnlBotoes;
    private JButton btnSalvar;
    private JButton btnAlterar;
    private JButton btnExcluir;
    private JButton btnListar;
    private JButton btnFechar;
    private JPanel content;
    private JLabel lblPreco;
    private JTextField txtPreco;

    public PratoForm(PratoController controller) {
        this.controller = controller;
    }

    public JPanel getPnlBody(){
        return pnlBody;
    }

    public JPanel getPnlBotoes() {
        return pnlBotoes;
    }
}
