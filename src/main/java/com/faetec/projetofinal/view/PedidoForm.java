package com.faetec.projetofinal.view;

import com.faetec.projetofinal.controller.PedidoController;
import javax.swing.*;

public class PedidoForm {
    private PedidoController controller;
    private JPanel pnlBody;
    private JLabel lblCodigo;
    private JTextField txtCodigo;
    private JLabel lblData;
    private JTextField txtData;
    private JLabel lblGarcom;
    private JComboBox cmbGarcom;
    private JLabel lblCliente;
    private JComboBox cmbCliente;
    private JPanel pnlTabela;
    private JTable Código;
    private JPanel pnlBotoes;
    private JButton btnNovoPedido;
    private JButton btnFechar;
    private JButton btnAdicionarItem;
    private JButton btnRemoverItem;
    private JButton btnEncerrarPedido;
    private JPanel content;
    private JLabel lblMesa;
    private JComboBox cmbMesa;
    private JLabel lblStatus;
    private JComboBox cmbStatus;
    private JTextField txtTotalPagar;
    private JLabel lblTotalPagar;

    public PedidoForm(PedidoController controller) {
        this.controller = controller;
    }

    public JPanel getPnlBody(){
        return pnlBody;
    }

    public JPanel getPnlBotoes() {
        return pnlBotoes;
    }

}
