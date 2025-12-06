package br.com.cinema.views;

import br.com.cinema.controller.SalaController;
import br.com.cinema.model.Sala;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SalaView extends JFrame {
    private SalaController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtNomeSala, txtCapacidade, txtTipo;
    private JButton btnSalvar, btnEditar, btnExcluir, btnLimpar;
    private Integer salaEditando;

    public SalaView() {
        controller = new SalaController();
        salaEditando = null;

        setTitle("Cadastro de Salas");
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
        panelForm.add(new JLabel("Nome da Sala *:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtNomeSala = new JTextField(20);
        panelForm.add(txtNomeSala, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panelForm.add(new JLabel("Capacidade *:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtCapacidade = new JTextField(20);
        panelForm.add(txtCapacidade, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panelForm.add(new JLabel("Tipo:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtTipo = new JTextField(20);
        panelForm.add(txtTipo, gbc);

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
        panelFormCompleto.setBorder(BorderFactory.createTitledBorder("Dados da Sala"));

        String[] colunas = {"ID", "Nome", "Capacidade", "Tipo"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Lista de Salas"));

        add(panelFormCompleto, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void salvar() {
        try {
            if (txtNomeSala.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome da sala é obrigatório!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int capacidade;
            try {
                capacidade = Integer.parseInt(txtCapacidade.getText().trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Capacidade deve ser um número válido!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Sala sala = new Sala();
            if (salaEditando != null) {
                sala.setIdSala(salaEditando);
            }
            sala.setNomeSala(txtNomeSala.getText().trim());
            sala.setCapacidade(capacidade);
            sala.setTipo(txtTipo.getText().trim());

            if (salaEditando != null) {
                controller.update(sala);
                JOptionPane.showMessageDialog(this, "Sala atualizada com sucesso!");
            } else {
                controller.create(sala);
                JOptionPane.showMessageDialog(this, "Sala cadastrada com sucesso!");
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
            JOptionPane.showMessageDialog(this, "Selecione uma sala para editar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Integer id = (Integer) tableModel.getValueAt(linhaSelecionada, 0);
        Sala sala = controller.read(id);

        if (sala != null) {
            salaEditando = sala.getIdSala();
            txtNomeSala.setText(sala.getNomeSala() != null ? sala.getNomeSala() : "");
            txtCapacidade.setText(sala.getCapacidade() != null ? sala.getCapacidade().toString() : "");
            txtTipo.setText(sala.getTipo() != null ? sala.getTipo() : "");
        }
    }

    private void excluir() {
        int linhaSelecionada = table.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma sala para excluir!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(this,
            "Tem certeza que deseja excluir esta sala?",
            "Confirmar Exclusão",
            JOptionPane.YES_NO_OPTION);

        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                Integer id = (Integer) tableModel.getValueAt(linhaSelecionada, 0);
                controller.delete(id);
                JOptionPane.showMessageDialog(this, "Sala excluída com sucesso!");
                carregarTabela();
                limpar();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limpar() {
        salaEditando = null;
        txtNomeSala.setText("");
        txtCapacidade.setText("");
        txtTipo.setText("");
        table.clearSelection();
    }

    private void carregarTabela() {
        try {
            tableModel.setRowCount(0);
            List<Sala> salas = controller.listAll();
            for (Sala sala : salas) {
                Object[] row = {
                    sala.getIdSala(),
                    sala.getNomeSala(),
                    sala.getCapacidade(),
                    sala.getTipo()
                };
                tableModel.addRow(row);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar salas: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}

