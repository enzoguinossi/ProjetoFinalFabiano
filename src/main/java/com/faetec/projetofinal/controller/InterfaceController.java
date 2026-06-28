package com.faetec.projetofinal.controller;

import com.faetec.projetofinal.data.SQLController;
import com.faetec.projetofinal.view.ClienteForm;
import com.faetec.projetofinal.view.FramePrincipal;
import com.faetec.projetofinal.view.GarcomForm;
import com.faetec.projetofinal.view.MesaForm;
import com.faetec.projetofinal.view.PedidoForm;
import com.faetec.projetofinal.view.PratoForm;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

public class InterfaceController {

    public static void main(String[] args) {
        SQLController sql = SQLController.getInstance();

        ClienteController clienteController = new ClienteController(sql);
        GarcomController garcomController = new GarcomController(sql);
        MesaController mesaController = new MesaController(sql);
        PratoController pratoController = new PratoController(sql);
        PedidoController pedidoController = new PedidoController(sql,
                clienteController, garcomController, mesaController, pratoController);

        FramePrincipal frame = new FramePrincipal();
        configurarMenu(frame.getJMenuBar(), frame);
        inicializarFormularios(frame, clienteController, garcomController,
                mesaController, pratoController, pedidoController);

        frame.pack();
        frame.setResizable(false);
        frame.setVisible(true);
    }

    private static void configurarMenu(JMenuBar menuBar, FramePrincipal frame) {
        JMenu arquivo = new JMenu("Arquivo");
        JMenuItem sair = new JMenuItem("Sair");
        sair.addActionListener(e -> System.exit(0));
        arquivo.add(sair);
        menuBar.add(arquivo);

        JMenu cadastros = new JMenu("Cadastros");
        JMenuItem itemClientes = new JMenuItem("Clientes");
        itemClientes.addActionListener(e -> frame.exibirFormulario("clientes"));
        cadastros.add(itemClientes);

        JMenuItem itemGarcons = new JMenuItem("Garçons");
        itemGarcons.addActionListener(e -> frame.exibirFormulario("garcons"));
        cadastros.add(itemGarcons);

        JMenuItem itemMesas = new JMenuItem("Mesas");
        itemMesas.addActionListener(e -> frame.exibirFormulario("mesas"));
        cadastros.add(itemMesas);

        JMenuItem itemPratos = new JMenuItem("Pratos");
        itemPratos.addActionListener(e -> frame.exibirFormulario("pratos"));
        cadastros.add(itemPratos);

        menuBar.add(cadastros);

        JMenu pedido = new JMenu("Pedidos");
        JMenuItem efetuarPedido = new JMenuItem("Efetuar Pedido");
        efetuarPedido.addActionListener(e -> frame.exibirFormulario("pedidos"));
        pedido.add(efetuarPedido);
        menuBar.add(pedido);

        JMenu ajuda = new JMenu("Ajuda");
        JMenuItem sobre = new JMenuItem("Sobre...");
        sobre.addActionListener(e -> JOptionPane.showMessageDialog(frame,
                "Software Gerenciamento Restaurante\nVersão 1.0"));
        ajuda.add(sobre);
        menuBar.add(ajuda);
    }

    private static void inicializarFormularios(FramePrincipal frame,
                                                ClienteController clienteController,
                                                GarcomController garcomController,
                                                MesaController mesaController,
                                                PratoController pratoController,
                                                PedidoController pedidoController) {
        ClienteForm clienteForm = new ClienteForm(clienteController);
        frame.adicionarFormulario("clientes", clienteForm.getPnlBody(), clienteForm.getPnlBotoes());

        GarcomForm garcomForm = new GarcomForm(garcomController);
        frame.adicionarFormulario("garcons", garcomForm.getPnlBody(), garcomForm.getPnlBotoes());

        MesaForm mesaForm = new MesaForm(mesaController);
        frame.adicionarFormulario("mesas", mesaForm.getPnlBody(), mesaForm.getPnlBotoes());

        PratoForm pratoForm = new PratoForm(pratoController);
        frame.adicionarFormulario("pratos", pratoForm.getPnlBody(), pratoForm.getPnlBotoes());

        PedidoForm pedidoForm = new PedidoForm(pedidoController, clienteController,
                garcomController, mesaController, pratoController);
        frame.adicionarFormulario("pedidos", pedidoForm.getPnlBody(), pedidoForm.getPnlBotoes());
    }
}