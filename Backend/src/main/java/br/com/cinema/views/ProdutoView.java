package br.com.cinema.views;

import br.com.cinema.controller.ProdutoController;
import br.com.cinema.model.Produto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class ProdutoView extends JFrame {
    private ProdutoController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtNome, txtPreco, txtEstoque, txtCategoria;
    private JButton btnSalvar, btnEditar, btnExcluir, btnLimpar;
    private Integer produtoEditando;

    public ProdutoView() {
        controller = new ProdutoController();
        produtoEditando = null;

        setTitle("Cadastro de Produtos");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        criarComponentes();
        carregarTabela();
    }

    private void criarComponentes() {
        setLayout(new BorderLayout());

        JPanel panelForm = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        panelForm.add(new JLabel("Nome *:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtNome = new JTextField(20);
        panelForm.add(txtNome, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panelForm.add(new JLabel("Preço *:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtPreco = new JTextField(20);
        panelForm.add(txtPreco, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panelForm.add(new JLabel("Estoque:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtEstoque = new JTextField(20);
        panelForm.add(txtEstoque, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panelForm.add(new JLabel("Categoria:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtCategoria = new JTextField(20);
        panelForm.add(txtCategoria, gbc);

        JPanel panelBotoes = new JPanel(new FlowLayout());
        btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(e -> salvar());
        panelBotoes.add(btnSalvar);

        btnEditar = new JButton("Editar");
        btnEditar.addActionListener(e -> editar());
        panelBotoes.add(btnEditar);

        btnExcluir = new JButton("Excluir");
        btnExcluir.addActionListener(e -> excluir());
        panelBotoes.add(btnExcluir);

        btnLimpar = new JButton("Limpar");
        btnLimpar.addActionListener(e -> limpar());
        panelBotoes.add(btnLimpar);

        JPanel panelFormCompleto = new JPanel(new BorderLayout());
        panelFormCompleto.add(panelForm, BorderLayout.CENTER);
        panelFormCompleto.add(panelBotoes, BorderLayout.SOUTH);
        panelFormCompleto.setBorder(BorderFactory.createTitledBorder("Dados do Produto"));

        String[] colunas = {"ID", "Nome", "Preço", "Estoque", "Categoria"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Lista de Produtos"));

        add(panelFormCompleto, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void salvar() {
        try {
            if (txtNome.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome é obrigatório!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            BigDecimal preco;
            try {
                preco = new BigDecimal(txtPreco.getText().trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Preço deve ser um número válido!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Integer estoque = 0;
            if (!txtEstoque.getText().trim().isEmpty()) {
                try {
                    estoque = Integer.parseInt(txtEstoque.getText().trim());
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Estoque deve ser um número válido!", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            Produto produto = new Produto();
            if (produtoEditando != null) {
                produto.setIdProduto(produtoEditando);
            }
            produto.setNome(txtNome.getText().trim());
            produto.setPreco(preco);
            produto.setEstoque(estoque);
            produto.setCategoria(txtCategoria.getText().trim());

            if (produtoEditando != null) {
                controller.update(produto);
                JOptionPane.showMessageDialog(this, "Produto atualizado com sucesso!");
            } else {
                controller.create(produto);
                JOptionPane.showMessageDialog(this, "Produto cadastrado com sucesso!");
            }

            limpar();
            carregarTabela();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void editar() {
        int linhaSelecionada = table.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto para editar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Integer id = (Integer) tableModel.getValueAt(linhaSelecionada, 0);
        Produto produto = controller.read(id);

        if (produto != null) {
            produtoEditando = produto.getIdProduto();
            txtNome.setText(produto.getNome() != null ? produto.getNome() : "");
            txtPreco.setText(produto.getPreco() != null ? produto.getPreco().toString() : "");
            txtEstoque.setText(produto.getEstoque() != null ? produto.getEstoque().toString() : "");
            txtCategoria.setText(produto.getCategoria() != null ? produto.getCategoria() : "");
        }
    }

    private void excluir() {
        int linhaSelecionada = table.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto para excluir!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(this,
            "Tem certeza que deseja excluir este produto?",
            "Confirmar Exclusão",
            JOptionPane.YES_NO_OPTION);

        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                Integer id = (Integer) tableModel.getValueAt(linhaSelecionada, 0);
                controller.delete(id);
                JOptionPane.showMessageDialog(this, "Produto excluído com sucesso!");
                carregarTabela();
                limpar();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limpar() {
        produtoEditando = null;
        txtNome.setText("");
        txtPreco.setText("");
        txtEstoque.setText("");
        txtCategoria.setText("");
        table.clearSelection();
    }

    private void carregarTabela() {
        try {
            tableModel.setRowCount(0);
            List<Produto> produtos = controller.listAll();
            for (Produto produto : produtos) {
                Object[] row = {
                    produto.getIdProduto(),
                    produto.getNome(),
                    produto.getPreco(),
                    produto.getEstoque(),
                    produto.getCategoria()
                };
                tableModel.addRow(row);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar produtos: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}

