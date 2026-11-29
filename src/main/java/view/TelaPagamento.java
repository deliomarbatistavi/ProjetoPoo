
package view;

import Pepeu.pedido.Pedido;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TelaPagamento {

    public void abrir() {

        Pedido pedido = TelaPedido.pedidoAtual;

        if (pedido.getItens().isEmpty() ||
                pedido.getTipoPedido() == null ||
                pedido.isFinalizado()) {

            Alert alerta = new Alert(Alert.AlertType.WARNING);

            alerta.setContentText("Crie um novo pedido primeiro.");

            alerta.showAndWait();

            return;
        }

        Stage janela = new Stage();

        Label titulo = new Label("Pagamento do pedido");

        titulo.setStyle("-fx-font-size: 25px; -fx-text-fill: white;");

        Label total = new Label(
                String.format("Total: R$ %.2f", pedido.getTotal())
        );

        total.setStyle("-fx-font-size: 20px; -fx-text-fill: white;");

        ComboBox<String> pagamento = new ComboBox<>();

        pagamento.getItems().addAll(
                "Dinheiro",
                "Pix",
                "Cartão"
        );

        pagamento.setPromptText("Forma de pagamento");

        TextField recebido = new TextField();

        recebido.setPromptText("Valor recebido");
        recebido.setDisable(true);

        Label troco = new Label("Troco: R$ 0,00");

        troco.setStyle("-fx-font-size: 18px; -fx-text-fill: white;");

        Button finalizar = new Button("Finalizar pagamento");
        Button voltar = new Button("Voltar");

        pagamento.setPrefWidth(280);
        recebido.setMaxWidth(280);

        finalizar.setPrefWidth(280);
        voltar.setPrefWidth(280);

        pagamento.setOnAction(e -> {

            recebido.setDisable(
                    !"Dinheiro".equals(pagamento.getValue())
            );
        });

        finalizar.setOnAction(e -> {

            try {

                double valorRecebido = 0;

                if ("Dinheiro".equals(pagamento.getValue())) {

                    valorRecebido = Double.parseDouble(
                            recebido.getText().replace(",", ".")
                    );
                }

                pedido.finalizar(
                        pagamento.getValue(),
                        valorRecebido
                );

                troco.setText(String.format(
                        "Troco: R$ %.2f",
                        pedido.getTroco()
                ));

                Alert alerta = new Alert(Alert.AlertType.INFORMATION);

                alerta.setContentText(
                        "Pedido finalizado com sucesso!"
                );

                alerta.showAndWait();

                finalizar.setDisable(true);

            } catch (Exception erro) {

                Alert alerta = new Alert(Alert.AlertType.WARNING);

                alerta.setContentText(
                        "Não foi possível finalizar: " + erro.getMessage()
                );

                alerta.showAndWait();
            }
        });

        voltar.setOnAction(e -> janela.close());

        VBox layout = new VBox(15);

        layout.setAlignment(Pos.CENTER);

        layout.setStyle("-fx-background-color: #20252d;");

        layout.getChildren().addAll(
                titulo,
                total,
                pagamento,
                recebido,
                troco,
                finalizar,
                voltar
        );

        janela.setTitle("Pagamento");

        janela.setScene(new Scene(layout, 600, 450));

        janela.show();
    }
}
