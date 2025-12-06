package br.com.cinema.views;

import java.awt.*;
import javax.swing.*;

public class MainView extends JFrame {

    public MainView() {
        setTitle("Sistema de Cinema");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();

        JMenu menuCadastros = new JMenu("Cadastros");

        JMenuItem itemFilmes = new JMenuItem("Filmes");
        itemFilmes.addActionListener(e -> abrirView(new FilmeView()));
        menuCadastros.add(itemFilmes);

        JMenuItem itemSalas = new JMenuItem("Salas");
        itemSalas.addActionListener(e -> abrirView(new SalaView()));
        menuCadastros.add(itemSalas);

        JMenuItem itemSessoes = new JMenuItem("Sessões");
        itemSessoes.addActionListener(e -> abrirView(new SessaoView()));
        menuCadastros.add(itemSessoes);

        JMenuItem itemIngressos = new JMenuItem("Ingressos");
        itemIngressos.addActionListener(e -> abrirView(new IngressoView()));
        menuCadastros.add(itemIngressos);

        JMenuItem itemProdutos = new JMenuItem("Produtos");
        itemProdutos.addActionListener(e -> abrirView(new ProdutoView()));
        menuCadastros.add(itemProdutos);

        JMenuItem itemVendas = new JMenuItem("Vendas de Produtos");
        itemVendas.addActionListener(e -> abrirView(new VendaProdutoView()));
        menuCadastros.add(itemVendas);

        JMenuItem itemCaixa = new JMenuItem("Caixa");
        itemCaixa.addActionListener(e -> abrirView(new CaixaView()));
        menuCadastros.add(itemCaixa);

        menuBar.add(menuCadastros);
        setJMenuBar(menuBar);

        JLabel labelBemVindo = new JLabel("Bem-vindo ao Sistema de Cinema", JLabel.CENTER);
        labelBemVindo.setFont(new Font("Arial", Font.BOLD, 24));
        add(labelBemVindo, BorderLayout.CENTER);

        JLabel labelInstrucao = new JLabel("Use o menu acima para acessar os módulos", JLabel.CENTER);
        add(labelInstrucao, BorderLayout.SOUTH);
    }

    private void abrirView(JFrame view) {
        view.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException e) {
                System.err.println("Erro ao definir Look and Feel: " + e.getMessage());
            }
            new MainView().setVisible(true);
        });
    }
}

