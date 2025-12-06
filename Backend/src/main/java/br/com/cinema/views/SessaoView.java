package br.com.cinema.views;

import br.com.cinema.controller.FilmeController;
import br.com.cinema.controller.SalaController;
import br.com.cinema.controller.SessaoController;
import br.com.cinema.model.Filme;
import br.com.cinema.model.Sala;
import br.com.cinema.model.Sessao;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class SessaoView extends JFrame {
    private SessaoController controller;
    private FilmeController filmeController;
    private SalaController salaController;
    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<String> comboFilme, comboSala;
    private JTextField txtHorario, txtValorIngresso;
    private JButton btnSalvar, btnEditar, btnExcluir, btnLimpar;
    private Integer sessaoEditando;

    public SessaoView() {
        controller = new SessaoController();
        filmeController = new FilmeController();
        salaController = new SalaController();
        sessaoEditando = null;

        setTitle("Cadastro de Sessões");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        criarComponentes();
        carregarTabela();
        carregarCombos();
    }

    private void criarComponentes() {
        setLayout(new BorderLayout());

        JPanel panelForm = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        panelForm.add(new JLabel("Filme *:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        comboFilme = new JComboBox<>();
        panelForm.add(comboFilme, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panelForm.add(new JLabel("Sala *:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        comboSala = new JComboBox<>();
        panelForm.add(comboSala, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panelForm.add(new JLabel("Horário * (HH:mm):"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtHorario = new JTextField(20);
        panelForm.add(txtHorario, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panelForm.add(new JLabel("Valor Ingresso *:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtValorIngresso = new JTextField(20);
        panelForm.add(txtValorIngresso, gbc);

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
        panelFormCompleto.setBorder(BorderFactory.createTitledBorder("Dados da Sessão"));

        String[] colunas = {"ID", "Filme", "Sala", "Horário", "Valor"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Lista de Sessões"));

        add(panelFormCompleto, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void carregarCombos() {
        try {
            comboFilme.removeAllItems();
            comboFilme.addItem("Selecione...");
            List<Filme> filmes = filmeController.listAll();
            for (Filme filme : filmes) {
                comboFilme.addItem(filme.getIdFilme() + " - " + filme.getTitulo());
            }

            comboSala.removeAllItems();
            comboSala.addItem("Selecione...");
            List<Sala> salas = salaController.listAll();
            for (Sala sala : salas) {
                comboSala.addItem(sala.getIdSala() + " - " + sala.getNomeSala());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void salvar() {
        try {
            if (comboFilme.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Selecione um filme!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (comboSala.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Selecione uma sala!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (txtHorario.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Horário é obrigatório!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            BigDecimal valor;
            try {
                valor = new BigDecimal(txtValorIngresso.getText().trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Valor deve ser um número válido!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String filmeStr = (String) comboFilme.getSelectedItem();
            Integer idFilme = Integer.parseInt(filmeStr.split(" - ")[0]);

            String salaStr = (String) comboSala.getSelectedItem();
            Integer idSala = Integer.parseInt(salaStr.split(" - ")[0]);

            LocalDateTime horario;
            try {
                String horarioStr = txtHorario.getText().trim();
                // Aceita apenas formato HH:mm
                LocalTime time = LocalTime.parse(horarioStr, DateTimeFormatter.ofPattern("HH:mm"));
                // Combina com a data atual
                horario = LocalDateTime.of(LocalDate.now(), time);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Formato de horário inválido! Use HH:mm (ex: 08:00)", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Sessao sessao = new Sessao();
            if (sessaoEditando != null) {
                sessao.setIdSessao(sessaoEditando);
            }
            sessao.setIdFilme(idFilme);
            sessao.setIdSala(idSala);
            sessao.setHorario(horario);
            sessao.setValorIngresso(valor);

            if (sessaoEditando != null) {
                controller.update(sessao);
                JOptionPane.showMessageDialog(this, "Sessão atualizada com sucesso!");
            } else {
                controller.create(sessao);
                JOptionPane.showMessageDialog(this, "Sessão cadastrada com sucesso!");
            }

            limpar();
            carregarTabela();
            carregarCombos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void editar() {
        int linhaSelecionada = table.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma sessão para editar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Integer id = (Integer) tableModel.getValueAt(linhaSelecionada, 0);
        Sessao sessao = controller.read(id);

        if (sessao != null) {
            sessaoEditando = sessao.getIdSessao();

            for (int i = 0; i < comboFilme.getItemCount(); i++) {
                if (comboFilme.getItemAt(i).startsWith(sessao.getIdFilme() + " - ")) {
                    comboFilme.setSelectedIndex(i);
                    break;
                }
            }

            for (int i = 0; i < comboSala.getItemCount(); i++) {
                if (comboSala.getItemAt(i).startsWith(sessao.getIdSala() + " - ")) {
                    comboSala.setSelectedIndex(i);
                    break;
                }
            }

            if (sessao.getHorario() != null) {
                txtHorario.setText(sessao.getHorario().format(DateTimeFormatter.ofPattern("HH:mm")));
            }
            txtValorIngresso.setText(sessao.getValorIngresso() != null ? sessao.getValorIngresso().toString() : "");
        }
    }

    private void excluir() {
        int linhaSelecionada = table.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma sessão para excluir!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(this,
            "Tem certeza que deseja excluir esta sessão?",
            "Confirmar Exclusão",
            JOptionPane.YES_NO_OPTION);

        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                Integer id = (Integer) tableModel.getValueAt(linhaSelecionada, 0);
                controller.delete(id);
                JOptionPane.showMessageDialog(this, "Sessão excluída com sucesso!");
                carregarTabela();
                limpar();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limpar() {
        sessaoEditando = null;
        comboFilme.setSelectedIndex(0);
        comboSala.setSelectedIndex(0);
        txtHorario.setText("");
        txtValorIngresso.setText("");
        table.clearSelection();
    }

    private void carregarTabela() {
        try {
            tableModel.setRowCount(0);
            List<Sessao> sessoes = controller.listAll();
            List<Filme> filmes = filmeController.listAll();
            List<Sala> salas = salaController.listAll();

            for (Sessao sessao : sessoes) {
                String nomeFilme = filmes.stream()
                    .filter(f -> f.getIdFilme().equals(sessao.getIdFilme()))
                    .findFirst()
                    .map(Filme::getTitulo)
                    .orElse("ID " + sessao.getIdFilme());

                String nomeSala = salas.stream()
                    .filter(s -> s.getIdSala().equals(sessao.getIdSala()))
                    .findFirst()
                    .map(Sala::getNomeSala)
                    .orElse("ID " + sessao.getIdSala());

                Object[] row = {
                    sessao.getIdSessao(),
                    nomeFilme,
                    nomeSala,
                    sessao.getHorario() != null ? sessao.getHorario().format(DateTimeFormatter.ofPattern("HH:mm")) : "",
                    sessao.getValorIngresso()
                };
                tableModel.addRow(row);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar sessões: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}

