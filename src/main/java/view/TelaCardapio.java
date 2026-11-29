package view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TelaCardapio {

    public void abrir() {

        Stage janela = new Stage();

        Label titulo = new Label("Cardápio do restaurante");

        titulo.setStyle(
                "-fx-font-size: 25px;" +
                        "-fx-text-fill: white;"
        );

        ListView<String> produtos = new ListView<>();

        produtos.getItems().addAll(
                "X-Burger - R$ 18,00",
                "X-Salada - R$ 20,00",
                "X-Bacon - R$ 24,00",
                "Batata frita - R$ 15,00",
                "Refrigerante - R$ 6,00",
                "Suco - R$ 8,00"
        );

        produtos.setMaxWidth(350);
        produtos.setPrefHeight(200);

        Button voltar = new Button("Voltar");

        voltar.setPrefWidth(350);
        voltar.setOnAction(e -> janela.close());

        VBox layout = new VBox(20);

        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: #20252d;");

        layout.getChildren().addAll(
                titulo,
                produtos,
                voltar
        );

        janela.setTitle("Cardápio");
        janela.setScene(new Scene(layout, 600, 450));
        janela.show();
    }
}