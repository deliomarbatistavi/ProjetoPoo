
package view;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TelaPrincipal extends Application {

    @Override
    public void start(Stage stage) {

        Label titulo = new Label("Sistema Restaurante");
        titulo.setStyle("-fx-font-size: 28px; -fx-text-fill: white; -fx-font-weight: bold;");

        Label subtitulo = new Label("Selecione uma opção");
        subtitulo.setStyle("-fx-text-fill: #b0b7c3; -fx-font-size: 14px;");

        Button clientes = criarBotao("Clientes");
        Button cardapio = criarBotao("Cardápio");
        Button pedidos = criarBotao("Pedidos");
        Button pagamento = criarBotao("Pagamento");
        Button sair = criarBotao("Sair");

        sair.setStyle("-fx-background-color: #b83e3e; -fx-text-fill: white; -fx-font-size: 16px;");

        clientes.setOnAction(e -> new TelaCliente().abrir());

        cardapio.setOnAction(e -> new TelaCardapio().abrir());

        pedidos.setOnAction(e -> new TelaPedido().abrir());

        pagamento.setOnAction(e -> new TelaPagamento().abrir());

        sair.setOnAction(e -> stage.close());

        VBox layout = new VBox(15);

        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: #20252d;");

        layout.getChildren().addAll(
                titulo,
                subtitulo,
                clientes,
                cardapio,
                pedidos,
                pagamento,
                sair
        );

        Scene cena = new Scene(layout, 700, 500);

        stage.setTitle("Sistema Restaurante");
        stage.setScene(cena);
        stage.show();
    }

    private Button criarBotao(String texto) {

        Button botao = new Button(texto);

        botao.setPrefWidth(250);
        botao.setPrefHeight(40);

        botao.setStyle(
                "-fx-background-color: #354353;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-background-radius: 6px;"
        );

        return botao;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
