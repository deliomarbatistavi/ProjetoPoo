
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

        titulo.setStyle(
                "-fx-font-size: 25px; -fx-text-fill: white;"
        );

        Label total = new Label(
                String.format("Total: R$ %.2f", pedido.getTotal())
        );

        total.setStyle(
                "-fx-font-size: 20px; -fx-text-fill: white;"
        );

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

        troco.setStyle(
                "-fx-font-size: 18px; -fx-text-fill: white;"
        );

        Button finalizar = new Button("Finalizar pagamento");
        Button voltar = new Button("Voltar");

        pagamento.setPrefWidth(280);
        recebido.setMaxWidth(280);

        finalizar.setPrefWidth(280);
        voltar.setPrefWidth(280);

        // Selecionar forma de pagamento
        pagamento.setOnAction(e -> {

            if ("Dinheiro".equals(pagamento.getValue())) {

                recebido.setDisable(false);

            } else {

                recebido.setDisable(true);
                recebido.clear();
                troco.setText("Troco: R$ 0,00");
            }
        });

        // Calcular o troco automaticamente
        recebido.textProperty().addListener((obs, antigo, novo) -> {

            try {

                double valor = Double.parseDouble(
                        novo.replace(",", ".")
                );

                double valorTroco = valor - pedido.getTotal();

                if (!Double.isFinite(valor) || valor < 0) {

                    troco.setText("Valor inválido");

                } else if (valorTroco >= 0) {

                    troco.setText(String.format(
                            "Troco: R$ %.2f", valorTroco
                    ));

                } else {

                    troco.setText("Valor insuficiente");
                }

            } catch (NumberFormatException erro) {

                troco.setText("Troco: R$ 0,00");
            }
        });

        // Finalizar pagamento
        finalizar.setOnAction(e -> {

            try {

                if (pagamento.getValue() == null) {

                    throw new IllegalArgumentException(
                            "Selecione a forma de pagamento."
                    );
                }

                double valorRecebido = pedido.getTotal();

                if ("Dinheiro".equals(pagamento.getValue())) {

                    valorRecebido = Double.parseDouble(
                            recebido.getText().replace(",", ".")
                    );

                    if (!Double.isFinite(valorRecebido) ||
                            valorRecebido < pedido.getTotal()) {

                        throw new IllegalArgumentException(
                                "Valor recebido insuficiente ou inválido."
                        );
                    }
                }

                pedido.finalizar(
                        pagamento.getValue(),
                        valorRecebido
                );

                troco.setText(String.format(
                        "Troco: R$ %.2f",
                        pedido.getTroco()
                ));

                finalizar.setDisable(true);
                recebido.setDisable(true);
                pagamento.setDisable(true);

                Alert alerta = new Alert(
                        Alert.AlertType.INFORMATION
                );

                alerta.setContentText(
                        "Pedido finalizado com sucesso!"
                );

                alerta.showAndWait();

            } catch (Exception erro) {

                Alert alerta = new Alert(
                        Alert.AlertType.WARNING
                );

                alerta.setContentText(
                        "Não foi possível finalizar: " +
                                erro.getMessage()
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
