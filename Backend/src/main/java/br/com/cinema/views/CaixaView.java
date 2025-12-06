package br.com.cinema.views;

import br.com.cinema.controller.CaixaController;
import br.com.cinema.model.Caixa;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class CaixaView extends JFrame {
    private CaixaController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<String> comboTipo, comboOrigem;
    private JTextField txtDescricao, txtValor;
    private JButton btnSalvar, btnEditar, btnExcluir, btnLimpar;
    private Integer caixaEditando;

    public CaixaView() {
        controller = new CaixaController();
        caixaEditando = null;

        setTitle("Movimentações de Caixa");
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
        panelForm.add(new JLabel("Tipo *:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        comboTipo = new JComboBox<>(new String[]{"ENTRADA", "SAIDA"});
        panelForm.add(comboTipo, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panelForm.add(new JLabel("Descrição:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtDescricao = new JTextField(20);
        panelForm.add(txtDescricao, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panelForm.add(new JLabel("Valor *:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtValor = new JTextField(20);
        panelForm.add(txtValor, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panelForm.add(new JLabel("Origem *:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        comboOrigem = new JComboBox<>(new String[]{"INGRESSO", "PRODUTO", "AJUSTE"});
        panelForm.add(comboOrigem, gbc);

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
        panelFormCompleto.setBorder(BorderFactory.createTitledBorder("Dados da Movimentação"));

        String[] colunas = {"ID", "Tipo", "Descrição", "Valor", "Origem", "Data"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Lista de Movimentações"));

        add(panelFormCompleto, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void salvar() {
        try {
            BigDecimal valor;
            try {
                valor = new BigDecimal(txtValor.getText().trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Valor deve ser um número válido!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Caixa caixa = new Caixa();
            if (caixaEditando != null) {
                caixa.setIdMov(caixaEditando);
            }
            caixa.setTipo((String) comboTipo.getSelectedItem());
            caixa.setDescricao(txtDescricao.getText().trim());
            caixa.setValor(valor);
            caixa.setOrigem((String) comboOrigem.getSelectedItem());

            if (caixaEditando != null) {
                controller.update(caixa);
                JOptionPane.showMessageDialog(this, "Movimentação atualizada com sucesso!");
            } else {
                controller.create(caixa);
                JOptionPane.showMessageDialog(this, "Movimentação cadastrada com sucesso!");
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
            JOptionPane.showMessageDialog(this, "Selecione uma movimentação para editar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Integer id = (Integer) tableModel.getValueAt(linhaSelecionada, 0);
        Caixa caixa = controller.read(id);

        if (caixa != null) {
            caixaEditando = caixa.getIdMov();
            comboTipo.setSelectedItem(caixa.getTipo());
            txtDescricao.setText(caixa.getDescricao() != null ? caixa.getDescricao() : "");
            txtValor.setText(caixa.getValor() != null ? caixa.getValor().toString() : "");
            comboOrigem.setSelectedItem(caixa.getOrigem());
        }
    }

    private void excluir() {
        int linhaSelecionada = table.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma movimentação para excluir!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(this,
            "Tem certeza que deseja excluir esta movimentação?",
            "Confirmar Exclusão",
            JOptionPane.YES_NO_OPTION);

        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                Integer id = (Integer) tableModel.getValueAt(linhaSelecionada, 0);
                controller.delete(id);
                JOptionPane.showMessageDialog(this, "Movimentação excluída com sucesso!");
                carregarTabela();
                limpar();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limpar() {
        caixaEditando = null;
        comboTipo.setSelectedIndex(0);
        txtDescricao.setText("");
        txtValor.setText("");
        comboOrigem.setSelectedIndex(0);
        table.clearSelection();
    }

    private void carregarTabela() {
        try {
            tableModel.setRowCount(0);
            List<Caixa> movimentacoes = controller.listAll();
            for (Caixa caixa : movimentacoes) {
                Object[] row = {
                    caixa.getIdMov(),
                    caixa.getTipo(),
                    caixa.getDescricao(),
                    caixa.getValor(),
                    caixa.getOrigem(),
                    caixa.getDataMov() != null ? caixa.getDataMov().toString() : ""
                };
                tableModel.addRow(row);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar movimentações: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}

