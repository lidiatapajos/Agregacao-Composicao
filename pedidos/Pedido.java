package pedidos;

import java.util.ArrayList;

public class Pedido {

    public class ItemPedido {
        private String nomeProduto;
        private int quantidade;
        private double precoUnitario;

        public ItemPedido(String nomeProduto, int quantidade, double precoUnitario) {
            this.nomeProduto = nomeProduto;
            this.quantidade = quantidade;
            this.precoUnitario = precoUnitario;
        }

        public double subtotal() {
            return quantidade * precoUnitario;
        }
    }

    private ArrayList<ItemPedido> itens = new ArrayList<>();

    public void adicionarItem(String nome, int quantidade, double preco) {
        ItemPedido item = new ItemPedido(nome, quantidade, preco);
        itens.add(item);
    }

    public double valorTotal() {
        double total = 0;

        for (ItemPedido item : itens) {
            total += item.subtotal();
        }

        return total;
    }
}
