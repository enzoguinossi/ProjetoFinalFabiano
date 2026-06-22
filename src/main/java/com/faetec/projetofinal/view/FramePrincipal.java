package com.faetec.projetofinal.view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JPanel;

public class FramePrincipal extends JFrame {

    private JPanel pnlConteudo;
    private JPanel pnlBotoesContainer;
    private JMenuBar menuBar;
    private CardLayout cardConteudo;
    private CardLayout cardBotoes;

    public FramePrincipal() {
        setTitle("Sistema de Gerenciamento de Restaurante");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        cardConteudo = new CardLayout();
        cardBotoes = new CardLayout();

        pnlConteudo = new JPanel(cardConteudo);
        pnlConteudo.setPreferredSize(new Dimension(780, 500));

        pnlBotoesContainer = new JPanel(cardBotoes);

        setLayout(new BorderLayout());
        add(pnlConteudo, BorderLayout.CENTER);
        add(pnlBotoesContainer, BorderLayout.SOUTH);
    }

    public void adicionarFormulario(String chave, JPanel pnlBody, JPanel pnlBotoes) {
        pnlConteudo.add(pnlBody, chave);
        pnlBotoesContainer.add(pnlBotoes, chave);
    }

    public void exibirFormulario(String chave) {
        cardConteudo.show(pnlConteudo, chave);
        cardBotoes.show(pnlBotoesContainer, chave);
    }

    public JMenuBar getJMenuBar() {
        return menuBar;
    }
}