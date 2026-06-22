package com.faetec.projetofinal.view;

import com.faetec.projetofinal.controller.ClienteController;
import javax.swing.*;

public class ClienteForm {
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
    private JPanel pnlTabela;
    private JLabel lblCodigo;
    private JLabel lblNome;
    private JTextField txtNome;
    private JLabel lblCidade;
    private JTextField txtCidade;
    private JLabel lblCelular;
    private JTextField txtCelular;
    private JLabel lblEmail;
    private JTextField txtEmail;

    public ClienteForm(ClienteController controller) {
        this.controller = controller;
    }

    public JPanel getPnlBody(){
        return pnlBody;
    }

    public JPanel getPnlBotoes() {
        return pnlBotoes;
    }
}
