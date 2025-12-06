package br.com.cinema.views;

import br.com.cinema.controller.IngressoController;
import br.com.cinema.controller.SessaoController;
import br.com.cinema.model.Ingresso;
import br.com.cinema.model.Sessao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class IngressoView extends JFrame {
    private IngressoController controller;
    private SessaoController sessaoController;
    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<String> comboSessao;
    private JTextField txtAssento, txtValorPago;
    private JButton btnSalvar, btnEditar, btnExcluir, btnLimpar;
    private Integer ingressoEditando;

    public IngressoView() {
        controller = new IngressoController();
        sessaoController = new SessaoController();
        ingressoEditando = null;

        setTitle("Cadastro de Ingressos");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        criarComponentes();
        carregarTabela();
        carregarComboSessao();
    }

    private void criarComponentes() {
        setLayout(new BorderLayout());

        JPanel panelForm = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        panelForm.add(new JLabel("Sessão *:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        comboSessao = new JComboBox<>();
        panelForm.add(comboSessao, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panelForm.add(new JLabel("Assento:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtAssento = new JTextField(20);
        panelForm.add(txtAssento, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panelForm.add(new JLabel("Valor Pago *:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtValorPago = new JTextField(20);
        panelForm.add(txtValorPago, gbc);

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
        panelFormCompleto.setBorder(BorderFactory.createTitledBorder("Dados do Ingresso"));

        String[] colunas = {"ID", "Sessão", "Assento", "Valor Pago", "Data Venda"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Lista de Ingressos"));

        add(panelFormCompleto, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void carregarComboSessao() {
        try {
            comboSessao.removeAllItems();
            comboSessao.addItem("Selecione...");
            List<Sessao> sessoes = sessaoController.listAll();
            for (Sessao sessao : sessoes) {
                comboSessao.addItem(sessao.getIdSessao() + " - " + sessao.getHorario());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar sessões: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void salvar() {
        try {
            if (comboSessao.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Selecione uma sessão!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            BigDecimal valor;
            try {
                valor = new BigDecimal(txtValorPago.getText().trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Valor deve ser um número válido!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String sessaoStr = (String) comboSessao.getSelectedItem();
            Integer idSessao = Integer.parseInt(sessaoStr.split(" - ")[0]);

            Ingresso ingresso = new Ingresso();
            if (ingressoEditando != null) {
                ingresso.setIdIngresso(ingressoEditando);
            }
            ingresso.setIdSessao(idSessao);
            ingresso.setAssento(txtAssento.getText().trim());
            ingresso.setValorPago(valor);

            if (ingressoEditando != null) {
                controller.update(ingresso);
                JOptionPane.showMessageDialog(this, "Ingresso atualizado com sucesso!");
            } else {
                controller.create(ingresso);
                JOptionPane.showMessageDialog(this, "Ingresso cadastrado com sucesso!");
            }

            limpar();
            carregarTabela();
            carregarComboSessao();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void editar() {
        int linhaSelecionada = table.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um ingresso para editar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Integer id = (Integer) tableModel.getValueAt(linhaSelecionada, 0);
        Ingresso ingresso = controller.read(id);

        if (ingresso != null) {
            ingressoEditando = ingresso.getIdIngresso();

            for (int i = 0; i < comboSessao.getItemCount(); i++) {
                if (comboSessao.getItemAt(i).startsWith(ingresso.getIdSessao() + " - ")) {
                    comboSessao.setSelectedIndex(i);
                    break;
                }
            }

            txtAssento.setText(ingresso.getAssento() != null ? ingresso.getAssento() : "");
            txtValorPago.setText(ingresso.getValorPago() != null ? ingresso.getValorPago().toString() : "");
        }
    }

    private void excluir() {
        int linhaSelecionada = table.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um ingresso para excluir!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(this,
            "Tem certeza que deseja excluir este ingresso?",
            "Confirmar Exclusão",
            JOptionPane.YES_NO_OPTION);

        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                Integer id = (Integer) tableModel.getValueAt(linhaSelecionada, 0);
                controller.delete(id);
                JOptionPane.showMessageDialog(this, "Ingresso excluído com sucesso!");
                carregarTabela();
                limpar();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limpar() {
        ingressoEditando = null;
        comboSessao.setSelectedIndex(0);
        txtAssento.setText("");
        txtValorPago.setText("");
        table.clearSelection();
    }

    private void carregarTabela() {
        try {
            tableModel.setRowCount(0);
            List<Ingresso> ingressos = controller.listAll();
            for (Ingresso ingresso : ingressos) {
                Object[] row = {
                    ingresso.getIdIngresso(),
                    "Sessão " + ingresso.getIdSessao(),
                    ingresso.getAssento(),
                    ingresso.getValorPago(),
                    ingresso.getDataVenda() != null ? ingresso.getDataVenda().toString() : ""
                };
                tableModel.addRow(row);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar ingressos: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}

