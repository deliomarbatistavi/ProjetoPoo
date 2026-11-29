
package view;

import Pepeu.pedido.Pedido;
import Pepeu.pedido.ItemPedido;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TelaPedido {

    public static Pedido pedidoAtual = new Pedido();

    public void abrir() {

        Stage janela = new Stage();

        Label titulo = new Label("Novo pedido");
        titulo.setStyle("-fx-font-size: 25px; -fx-text-fill: white;");

        TextField cliente = new TextField();
        cliente.setPromptText("Nome do cliente");

        ComboBox<String> produto = new ComboBox<>();

        produto.getItems().addAll(
                "X-Burger",
                "X-Salada",
                "X-Bacon",
                "Batata frita",
                "Refrigerante",
                "Suco"
        );

        produto.setPromptText("Selecione o produto");

        TextField quantidade = new TextField();
        quantidade.setPromptText("Quantidade");

        ComboBox<String> tipo = new ComboBox<>();

        tipo.getItems().addAll("Balcão", "Mesa", "Delivery");
        tipo.setPromptText("Tipo de pedido");

        TextField mesa = new TextField();
        mesa.setPromptText("Número da mesa");

        TextField endereco = new TextField();
        endereco.setPromptText("Endereço de entrega");

        TextField taxa = new TextField();
        taxa.setPromptText("Taxa de entrega");

        TextField observacao = new TextField();
        observacao.setPromptText("Observação");

        mesa.setDisable(true);
        endereco.setDisable(true);
        taxa.setDisable(true);

        tipo.setOnAction(e -> {

            mesa.setDisable(!"Mesa".equals(tipo.getValue()));

            endereco.setDisable(!"Delivery".equals(tipo.getValue()));

            taxa.setDisable(!"Delivery".equals(tipo.getValue()));
        });

        ListView<String> itens = new ListView<>();

        itens.setPrefHeight(120);
        itens.setMaxWidth(300);

        Label total = new Label("Total: R$ 0,00");

        total.setStyle("-fx-text-fill: white; -fx-font-size: 18px;");

        Button adicionar = new Button("Adicionar item");
        Button remover = new Button("Remover item");
        Button finalizar = new Button("Ir para pagamento");
        Button voltar = new Button("Voltar");

        if (pedidoAtual.isFinalizado()) {
            pedidoAtual = new Pedido();
        }

        for (ItemPedido item : pedidoAtual.getItens()) {
            itens.getItems().add(
                    item.getQuantidade() + "x " + item.getNome()
            );
        }

        total.setText(String.format(
                "Subtotal: R$ %.2f",
                pedidoAtual.calcularSubtotal()
        ));

        adicionar.setOnAction(e -> {

            try {

                String nomeProduto = produto.getValue();

                int qtd = Integer.parseInt(quantidade.getText());

                double preco = obterPreco(nomeProduto);

                ItemPedido item = new ItemPedido(
                        nomeProduto,
                        preco,
                        qtd,
                        observacao.getText()
                );

                pedidoAtual.adicionarItem(item);

                itens.getItems().add(qtd + "x " + nomeProduto);

                total.setText(String.format(
                        "Subtotal: R$ %.2f",
                        pedidoAtual.calcularSubtotal()
                ));

                quantidade.clear();
                observacao.clear();

            } catch (Exception erro) {

                mostrarAviso("Selecione um produto e uma quantidade válida.");
            }
        });

        remover.setOnAction(e -> {

            int indice = itens.getSelectionModel().getSelectedIndex();

            if (indice >= 0) {

                pedidoAtual.removerItem(indice);

                itens.getItems().remove(indice);

                total.setText(String.format(
                        "Subtotal: R$ %.2f",
                        pedidoAtual.calcularSubtotal()
                ));
            }
        });

        finalizar.setOnAction(e -> {

            try {

                if (pedidoAtual.getItens().isEmpty()) {
                    mostrarAviso("Adicione pelo menos um produto.");
                    return;
                }

                pedidoAtual.setCliente(cliente.getText());

                pedidoAtual.setTipoPedido(tipo.getValue());

                if ("Mesa".equals(tipo.getValue())) {

                    pedidoAtual.setNumeroMesa(
                            Integer.parseInt(mesa.getText())
                    );
                }

                if ("Delivery".equals(tipo.getValue())) {

                    pedidoAtual.setEnderecoEntrega(endereco.getText());

                    pedidoAtual.setTaxaEntrega(
                            Double.parseDouble(
                                    taxa.getText().replace(",", ".")
                            )
                    );
                }

                new TelaPagamento().abrir();

                janela.close();

            } catch (Exception erro) {

                mostrarAviso("Verifique os dados do pedido.");
            }
        });

        voltar.setOnAction(e -> janela.close());

        cliente.setMaxWidth(300);
        produto.setPrefWidth(300);
        quantidade.setMaxWidth(300);
        tipo.setPrefWidth(300);
        mesa.setMaxWidth(300);
        endereco.setMaxWidth(300);
        taxa.setMaxWidth(300);
        observacao.setMaxWidth(300);

        adicionar.setPrefWidth(300);
        remover.setPrefWidth(300);
        finalizar.setPrefWidth(300);
        voltar.setPrefWidth(300);

        VBox layout = new VBox(10);

        layout.setAlignment(Pos.CENTER);

        layout.setStyle("-fx-background-color: #20252d;");

        layout.getChildren().addAll(
                titulo,
                cliente,
                produto,
                quantidade,
                tipo,
                mesa,
                endereco,
                taxa,
                observacao,
                adicionar,
                itens,
                remover,
                total,
                finalizar,
                voltar
        );

        janela.setTitle("Pedidos");

        janela.setScene(new Scene(layout, 600, 720));

        janela.show();
    }

    private double obterPreco(String produto) {

        if ("X-Burger".equals(produto)) {
            return 18.00;
        } else if ("X-Salada".equals(produto)) {
            return 20.00;
        } else if ("X-Bacon".equals(produto)) {
            return 24.00;
        } else if ("Batata frita".equals(produto)) {
            return 15.00;
        } else if ("Refrigerante".equals(produto)) {
            return 6.00;
        } else if ("Suco".equals(produto)) {
            return 8.00;
        }

        throw new IllegalArgumentException("Produto inválido");
    }

    private void mostrarAviso(String mensagem) {

        Alert alerta = new Alert(Alert.AlertType.WARNING);

        alerta.setContentText(mensagem);

        alerta.showAndWait();
    }
}
