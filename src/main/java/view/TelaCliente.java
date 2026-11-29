package view;

import dados.Dados;
import model.Cliente;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TelaCliente {

    public void abrir() {

        Stage janela = new Stage();

        Label titulo = new Label("Cadastro de clientes");
        titulo.setStyle("-fx-font-size: 25px; -fx-text-fill: white;");

        TextField nome = new TextField();
        nome.setPromptText("Nome");

        TextField cpf = new TextField();
        cpf.setPromptText("CPF");

        TextField email = new TextField();
        email.setPromptText("E-mail");

        TextField telefone = new TextField();
        telefone.setPromptText("Telefone");

        TextField endereco = new TextField();
        endereco.setPromptText("Endereço");

        ListView<Cliente> lista = new ListView<>();

        lista.getItems().addAll(Dados.getClientes());
        lista.setMaxWidth(300);
        lista.setPrefHeight(130);

        Button cadastrar = new Button("Cadastrar");
        Button remover = new Button("Remover cliente");
        Button voltar = new Button("Voltar");

        cadastrar.setOnAction(e -> {

            if (nome.getText().isBlank() ||
                    cpf.getText().isBlank() ||
                    email.getText().isBlank() ||
                    telefone.getText().isBlank() ||
                    endereco.getText().isBlank()) {

                mostrarAviso("Preencha todos os campos!");
                return;
            }

            if (Dados.buscarClientePorCpf(cpf.getText()) != null) {

                mostrarAviso("CPF já cadastrado!");
                return;
            }

            Cliente cliente = new Cliente(
                    nome.getText(),
                    cpf.getText(),
                    telefone.getText(),
                    email.getText(),
                    endereco.getText()
            );

            Dados.adicionarCliente(cliente);

            lista.getItems().add(cliente);

            nome.clear();
            cpf.clear();
            email.clear();
            telefone.clear();
            endereco.clear();

            mostrarAviso("Cliente cadastrado com sucesso!");
        });

        remover.setOnAction(e -> {

            Cliente cliente = lista.getSelectionModel().getSelectedItem();

            if (cliente != null) {

                Dados.removerCliente(cliente);
                lista.getItems().remove(cliente);

                mostrarAviso("Cliente removido!");

            } else {

                mostrarAviso("Selecione um cliente.");
            }
        });

        voltar.setOnAction(e -> janela.close());

        nome.setMaxWidth(300);
        cpf.setMaxWidth(300);
        email.setMaxWidth(300);
        telefone.setMaxWidth(300);
        endereco.setMaxWidth(300);

        cadastrar.setPrefWidth(300);
        remover.setPrefWidth(300);
        voltar.setPrefWidth(300);

        VBox layout = new VBox(12);

        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: #20252d;");

        layout.getChildren().addAll(
                titulo,
                nome,
                cpf,
                email,
                telefone,
                endereco,
                cadastrar,
                lista,
                remover,
                voltar
        );

        janela.setTitle("Clientes");
        janela.setScene(new Scene(layout, 600, 600));
        janela.show();
    }

    private void mostrarAviso(String mensagem) {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}