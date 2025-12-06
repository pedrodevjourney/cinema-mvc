package br.com.cinema.views;

import br.com.cinema.controller.VendaProdutoController;
import br.com.cinema.model.VendaProduto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class VendaProdutoView extends JFrame {
    private VendaProdutoController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtValorTotal;
    private JButton btnSalvar, btnEditar, btnExcluir, btnLimpar;
    private Integer vendaEditando;

    public VendaProdutoView() {
        controller = new VendaProdutoController();
        vendaEditando = null;

        setTitle("Vendas de Produtos");
        setSize(800, 500);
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
        panelForm.add(new JLabel("Valor Total *:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtValorTotal = new JTextField(20);
        panelForm.add(txtValorTotal, gbc);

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
        panelFormCompleto.setBorder(BorderFactory.createTitledBorder("Dados da Venda"));

        String[] colunas = {"ID", "Data Venda", "Valor Total"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Lista de Vendas"));

        add(panelFormCompleto, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void salvar() {
        try {
            BigDecimal valor;
            try {
                valor = new BigDecimal(txtValorTotal.getText().trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Valor deve ser um número válido!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            VendaProduto venda = new VendaProduto();
            if (vendaEditando != null) {
                venda.setIdVenda(vendaEditando);
            }
            venda.setValorTotal(valor);

            if (vendaEditando != null) {
                controller.update(venda);
                JOptionPane.showMessageDialog(this, "Venda atualizada com sucesso!");
            } else {
                controller.create(venda);
                JOptionPane.showMessageDialog(this, "Venda cadastrada com sucesso!");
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
            JOptionPane.showMessageDialog(this, "Selecione uma venda para editar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Integer id = (Integer) tableModel.getValueAt(linhaSelecionada, 0);
        VendaProduto venda = controller.read(id);

        if (venda != null) {
            vendaEditando = venda.getIdVenda();
            txtValorTotal.setText(venda.getValorTotal() != null ? venda.getValorTotal().toString() : "");
        }
    }

    private void excluir() {
        int linhaSelecionada = table.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma venda para excluir!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(this,
            "Tem certeza que deseja excluir esta venda?",
            "Confirmar Exclusão",
            JOptionPane.YES_NO_OPTION);

        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                Integer id = (Integer) tableModel.getValueAt(linhaSelecionada, 0);
                controller.delete(id);
                JOptionPane.showMessageDialog(this, "Venda excluída com sucesso!");
                carregarTabela();
                limpar();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limpar() {
        vendaEditando = null;
        txtValorTotal.setText("");
        table.clearSelection();
    }

    private void carregarTabela() {
        try {
            tableModel.setRowCount(0);
            List<VendaProduto> vendas = controller.listAll();
            for (VendaProduto venda : vendas) {
                Object[] row = {
                    venda.getIdVenda(),
                    venda.getDataVenda() != null ? venda.getDataVenda().toString() : "",
                    venda.getValorTotal()
                };
                tableModel.addRow(row);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar vendas: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}

