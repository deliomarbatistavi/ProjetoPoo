package view;

import dados.Dados;
import model.Cliente;
import model.Produto;
import Pepeu.pedido.Pedido;
import Pepeu.pedido.ItemPedido;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.Modality;

public class TelaPedido {

    public static Pedido pedidoAtual = new Pedido();

    public void abrir() {

        if (pedidoAtual.isFinalizado()) {
            pedidoAtual = new Pedido();
        }

        Stage janela = new Stage();
        janela.initModality(Modality.APPLICATION_MODAL);

        Label titulo = new Label("Novo pedido");
        titulo.setStyle("-fx-font-size: 25px; -fx-text-fill: white;");

        ComboBox<Cliente> cliente = new ComboBox<>();

        cliente.getItems().addAll(Dados.getClientesParaPedido());
        cliente.setValue(Dados.CONSUMIDOR);

        ComboBox<Produto> produto = new ComboBox<>();

        produto.getItems().addAll(Dados.getProdutosDisponiveis());
        produto.setPromptText("Selecione o produto");

        TextField quantidade = new TextField();
        quantidade.setPromptText("Quantidade");

        ComboBox<String> tipo = new ComboBox<>();

        tipo.getItems().addAll("Balcão", "Mesa", "Delivery");
        tipo.setValue("Balcão");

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

        cliente.setOnAction(e -> {

            if (cliente.getValue() != null) {
                endereco.setText(cliente.getValue().getEndereco());
            }
        });

        tipo.setOnAction(e -> {

            mesa.setDisable(!"Mesa".equals(tipo.getValue()));
            endereco.setDisable(!"Delivery".equals(tipo.getValue()));
            taxa.setDisable(!"Delivery".equals(tipo.getValue()));
        });

        ListView<String> itens = new ListView<>();

        itens.setPrefHeight(120);
        itens.setMaxWidth(300);

        Label total = new Label();
        total.setStyle("-fx-text-fill: white; -fx-font-size: 18px;");

        atualizarItens(itens, total);

        Button adicionar = new Button("Adicionar item");
        Button remover = new Button("Remover item");
        Button finalizar = new Button("Ir para pagamento");
        Button voltar = new Button("Voltar");

        adicionar.setOnAction(e -> {

            try {

                Produto selecionado = produto.getValue();

                if (selecionado == null) {

                    mostrarAviso("Selecione um produto.");
                    return;
                }

                int qtd = Integer.parseInt(quantidade.getText());

                if (qtd <= 0) {

                    mostrarAviso("Quantidade inválida.");
                    return;
                }

                ItemPedido item = new ItemPedido(
                        selecionado.getNome(),
                        selecionado.getPreco(),
                        qtd,
                        observacao.getText()
                );

                pedidoAtual.adicionarItem(item);

                atualizarItens(itens, total);

                quantidade.clear();
                observacao.clear();

            } catch (Exception erro) {

                mostrarAviso("Verifique os dados do produto.");
            }
        });

        remover.setOnAction(e -> {

            int indice = itens.getSelectionModel().getSelectedIndex();

            if (indice >= 0) {

                pedidoAtual.removerItem(indice);

                atualizarItens(itens, total);

            } else {

                mostrarAviso("Selecione um item.");
            }
        });

        finalizar.setOnAction(e -> {

            try {

                if (pedidoAtual.getItens().isEmpty()) {

                    mostrarAviso("Adicione pelo menos um produto.");
                    return;
                }

                int numeroMesa = 0;
                double valorTaxa = 0;

                if ("Mesa".equals(tipo.getValue())) {

                    numeroMesa = Integer.parseInt(mesa.getText());

                    if (numeroMesa <= 0) {

                        mostrarAviso("Número da mesa inválido.");
                        return;
                    }
                }

                if ("Delivery".equals(tipo.getValue())) {

                    if (endereco.getText().isBlank()) {

                        mostrarAviso("Informe o endereço.");
                        return;
                    }

                    valorTaxa = Double.parseDouble(
                            taxa.getText().replace(",", ".")
                    );

                    if (!Double.isFinite(valorTaxa) || valorTaxa < 0) {

                        mostrarAviso("Taxa inválida.");
                        return;
                    }
                }

                pedidoAtual.setCliente(cliente.getValue().getNome());
                pedidoAtual.setTipoPedido(tipo.getValue());

                if ("Mesa".equals(tipo.getValue())) {

                    pedidoAtual.setNumeroMesa(numeroMesa);
                }

                if ("Delivery".equals(tipo.getValue())) {

                    pedidoAtual.setEnderecoEntrega(endereco.getText());
                    pedidoAtual.setTaxaEntrega(valorTaxa);
                }

                janela.close();

                new TelaPagamento().abrir();

            } catch (Exception erro) {

                mostrarAviso("Verifique os dados do pedido.");
            }
        });

        voltar.setOnAction(e -> janela.close());

        cliente.setPrefWidth(300);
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

    private void atualizarItens(ListView<String> itens, Label total) {

        itens.getItems().clear();

        for (ItemPedido item : pedidoAtual.getItens()) {

            itens.getItems().add(
                    item.getQuantidade() + "x " +
                            item.getNome() + " - R$ " +
                            String.format("%.2f", item.getSubtotal())
            );
        }

        total.setText(String.format(
                "Subtotal: R$ %.2f",
                pedidoAtual.calcularSubtotal()
        ));
    }

    private void mostrarAviso(String mensagem) {

        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}