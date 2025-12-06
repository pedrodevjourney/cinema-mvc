package br.com.cinema.views;

import br.com.cinema.controller.FilmeController;
import br.com.cinema.model.Filme;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FilmeView extends JFrame {
    private FilmeController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtTitulo, txtGenero, txtDuracao, txtClassificacao, txtSinopse;
    private JTextField txtDataEstreia;
    private JButton btnSalvar, btnEditar, btnExcluir, btnLimpar;
    private Integer filmeEditando;

    public FilmeView() {
        controller = new FilmeController();
        filmeEditando = null;

        setTitle("Cadastro de Filmes");
        setSize(900, 600);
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
        panelForm.add(new JLabel("Título *:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtTitulo = new JTextField(20);
        panelForm.add(txtTitulo, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panelForm.add(new JLabel("Gênero:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtGenero = new JTextField(20);
        panelForm.add(txtGenero, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panelForm.add(new JLabel("Duração (min) *:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtDuracao = new JTextField(20);
        panelForm.add(txtDuracao, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panelForm.add(new JLabel("Classificação:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtClassificacao = new JTextField(20);
        panelForm.add(txtClassificacao, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panelForm.add(new JLabel("Sinopse:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        txtSinopse = new JTextField(20);
        panelForm.add(txtSinopse, gbc);

        gbc.gridx = 0; gbc.gridy = 5;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        gbc.weighty = 0;
        panelForm.add(new JLabel("Data Estreia:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtDataEstreia = new JTextField(20);
        panelForm.add(txtDataEstreia, gbc);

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
        panelFormCompleto.setBorder(BorderFactory.createTitledBorder("Dados do Filme"));

        String[] colunas = {"ID", "Título", "Gênero", "Duração", "Classificação"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Lista de Filmes"));

        add(panelFormCompleto, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void salvar() {
        try {
            if (txtTitulo.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Título é obrigatório!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int duracao;
            try {
                duracao = Integer.parseInt(txtDuracao.getText().trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Duração deve ser um número válido!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Filme filme = new Filme();
            if (filmeEditando != null) {
                filme.setIdFilme(filmeEditando);
            }
            filme.setTitulo(txtTitulo.getText().trim());
            filme.setGenero(txtGenero.getText().trim());
            filme.setDuracaoMin(duracao);
            filme.setClassificacao(txtClassificacao.getText().trim());
            filme.setSinopse(txtSinopse.getText().trim());

            if (!txtDataEstreia.getText().trim().isEmpty()) {
                try {
                    filme.setDataEstreia(LocalDate.parse(txtDataEstreia.getText().trim()));
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Data inválida! Use o formato YYYY-MM-DD", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            if (filmeEditando != null) {
                controller.update(filme);
                JOptionPane.showMessageDialog(this, "Filme atualizado com sucesso!");
            } else {
                controller.create(filme);
                JOptionPane.showMessageDialog(this, "Filme cadastrado com sucesso!");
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
            JOptionPane.showMessageDialog(this, "Selecione um filme para editar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Integer id = (Integer) tableModel.getValueAt(linhaSelecionada, 0);
        Filme filme = controller.read(id);

        if (filme != null) {
            filmeEditando = filme.getIdFilme();
            txtTitulo.setText(filme.getTitulo() != null ? filme.getTitulo() : "");
            txtGenero.setText(filme.getGenero() != null ? filme.getGenero() : "");
            txtDuracao.setText(filme.getDuracaoMin() != null ? filme.getDuracaoMin().toString() : "");
            txtClassificacao.setText(filme.getClassificacao() != null ? filme.getClassificacao() : "");
            txtSinopse.setText(filme.getSinopse() != null ? filme.getSinopse() : "");
            if (filme.getDataEstreia() != null) {
                txtDataEstreia.setText(filme.getDataEstreia().toString());
            } else {
                txtDataEstreia.setText("");
            }
        }
    }

    private void excluir() {
        int linhaSelecionada = table.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um filme para excluir!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Integer id = (Integer) tableModel.getValueAt(linhaSelecionada, 0);

        // Verifica se há sessões relacionadas
        int numSessoes = controller.countSessoesRelacionadas(id);

        if (numSessoes > 0) {
            // Se houver sessões, pergunta se quer deletar em cascata
            String mensagem = "Este filme possui " + numSessoes + " sessão(ões) associada(s).\n\n" +
                    "Deseja excluir o filme e todas as sessões relacionadas?\n\n" +
                    "ATENÇÃO: Esta ação não pode ser desfeita!";

            int confirmacao = JOptionPane.showConfirmDialog(this,
                mensagem,
                "Confirmar Exclusão em Cascata",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

            if (confirmacao == JOptionPane.YES_OPTION) {
                try {
                    controller.deleteCascade(id);
                    JOptionPane.showMessageDialog(this,
                        "Filme e " + numSessoes + " sessão(ões) excluída(s) com sucesso!",
                        "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE);
                    carregarTabela();
                    limpar();
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this,
                        "Erro ao excluir: " + e.getMessage(),
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            // Se não houver sessões, deleta normalmente
        int confirmacao = JOptionPane.showConfirmDialog(this,
            "Tem certeza que deseja excluir este filme?",
            "Confirmar Exclusão",
            JOptionPane.YES_NO_OPTION);

        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                controller.delete(id);
                JOptionPane.showMessageDialog(this, "Filme excluído com sucesso!");
                carregarTabela();
                limpar();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    private void limpar() {
        filmeEditando = null;
        txtTitulo.setText("");
        txtGenero.setText("");
        txtDuracao.setText("");
        txtClassificacao.setText("");
        txtSinopse.setText("");
        txtDataEstreia.setText("");
        table.clearSelection();
    }

    private void carregarTabela() {
        try {
            tableModel.setRowCount(0);
            List<Filme> filmes = controller.listAll();
            for (Filme filme : filmes) {
                Object[] row = {
                    filme.getIdFilme(),
                    filme.getTitulo(),
                    filme.getGenero(),
                    filme.getDuracaoMin(),
                    filme.getClassificacao()
                };
                tableModel.addRow(row);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar filmes: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}

