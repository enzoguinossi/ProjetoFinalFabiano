package com.faetec.projetofinal.view;

import com.faetec.projetofinal.controller.GarcomController;
import javax.swing.*;

public class GarcomForm {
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
    private JPanel pnlTabela;
    private JTable tblGarcons;
    private JPanel content;
    private JPanel pnlBotoes;
    private JButton btnSalvar;
    private JButton btnAlterar;
    private JButton btnExcluir;
    private JButton btnListar;
    private JButton btnFechar;
    private JLabel lblTurno;
    private JComboBox cmbTurno;

    public GarcomForm(GarcomController controller) {
        this.controller = controller;
    }

    public JPanel getPnlBody(){
        return pnlBody;
    }

    public JPanel getPnlBotoes() {
        return pnlBotoes;
    }
}
