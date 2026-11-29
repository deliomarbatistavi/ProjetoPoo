
package view;

import model.Cliente;

import java.util.ArrayList;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TelaCliente {

    private static ArrayList<Cliente> clientes = new ArrayList<>();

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

        ListView<String> lista = new ListView<>();

        lista.setMaxWidth(300);
        lista.setPrefHeight(130);

        for (Cliente cliente : clientes) {

            lista.getItems().add(
                    cliente.getNome() + " - " + cliente.getCpf()
            );
        }

        Button cadastrar = new Button("Cadastrar");
        Button remover = new Button("Remover cliente");
        Button voltar = new Button("Voltar");

        cadastrar.setOnAction(e -> {

            if (nome.getText().isEmpty() ||
                    cpf.getText().isEmpty() ||
                    email.getText().isEmpty() ||
                    telefone.getText().isEmpty()) {

                Alert alerta = new Alert(Alert.AlertType.WARNING);

                alerta.setContentText("Preencha todos os campos!");

                alerta.showAndWait();

            } else {

                Cliente cliente = new Cliente(
                        nome.getText(),
                        cpf.getText(),
                        email.getText(),
                        telefone.getText()
                );

                clientes.add(cliente);

                lista.getItems().add(
                        cliente.getNome() + " - " + cliente.getCpf()
                );

                nome.clear();
                cpf.clear();
                email.clear();
                telefone.clear();

                Alert alerta = new Alert(Alert.AlertType.INFORMATION);

                alerta.setContentText("Cliente cadastrado!");

                alerta.showAndWait();
            }
        });

        remover.setOnAction(e -> {

            int indice = lista.getSelectionModel().getSelectedIndex();

            if (indice >= 0) {

                clientes.remove(indice);

                lista.getItems().remove(indice);
            }
        });

        voltar.setOnAction(e -> janela.close());

        nome.setMaxWidth(300);
        cpf.setMaxWidth(300);
        email.setMaxWidth(300);
        telefone.setMaxWidth(300);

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
                cadastrar,
                lista,
                remover,
                voltar
        );

        janela.setTitle("Clientes");

        janela.setScene(new Scene(layout, 600, 550));

        janela.show();
    }
}
