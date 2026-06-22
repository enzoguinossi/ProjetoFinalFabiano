package com.faetec.projetofinal.view;

import com.faetec.projetofinal.controller.MesaController;
import javax.swing.*;

public class MesaForm {
    private MesaController controller;
    private JPanel pnlBody;
    private JLabel lblCodigo;
    private JTextField txtCodigo;
    private JLabel lblQuantidadeLugares;
    private JTextField txtQuantidadeLugares;
    private JLabel lblSetor;
    private JTextField txtSetor;
    private JPanel pnlTabela;
    private JTable tblMesas;
    private JPanel content;
    private JPanel pnlBotoes;
    private JButton btnSalvar;
    private JButton btnAlterar;
    private JButton btnExcluir;
    private JButton btnListar;
    private JButton btnFechar;
    private JLabel lblSituacao;
    private JComboBox cmbSituacao;

    public MesaForm(MesaController controller) {
        this.controller = controller;
    }

    public JPanel getPnlBody(){
        return pnlBody;
    }

    public JPanel getPnlBotoes() {
        return pnlBotoes;
    }
}
