package main.java.map.Pesquisa;

import java.util.HashMap;
import java.util.Map;

public class EstoqueProdutos {
    //atributo
    private Map<Long, Produto> estoqueProdutosMap;

    public EstoqueProdutos() {
        this.estoqueProdutosMap = new HashMap<>();
    }

    public void adicionarProduto(long cod, String nome, int quantidade, double preco) {
        estoqueProdutosMap.put(cod,new Produto(nome,preco,quantidade));
    }

    public void exibirProdutos() {
        System.out.println(estoqueProdutosMap);
    }

    public double calcularValorToalEstoque(){
        double valorTotalEstoque = 0d;
        if(!estoqueProdutosMap.isEmpty()){
            for(Produto p : estoqueProdutosMap.values()){
                valorTotalEstoque += p.getQuantidade() * p.getPreco();
            }
        }
        return valorTotalEstoque;
    }

    public Produto obterProdutoMaisCaro() {
        Produto produtoMaiscaro = null;
        double maiorPreco = Double.MIN_VALUE;
        if(!estoqueProdutosMap.isEmpty()){
            for(Produto p : estoqueProdutosMap.values()){
               if(p.getPreco() > maiorPreco){
                   produtoMaiscaro = p;
               }
            }

        }
        return produtoMaiscaro;

    }

    public Produto obterProdutoMaisBarato(){
        Produto produtoMaisbarato = null;
        double menorPreco = Double.MAX_VALUE;
        if(!estoqueProdutosMap.isEmpty()){
            for(Produto p : estoqueProdutosMap.values()){
                if(p.getPreco() < menorPreco){
                    produtoMaisbarato = p;
                }
            }
        }
        return produtoMaisbarato;
    }


     public static void main(String[] args) {
         EstoqueProdutos estoqueProdutos = new EstoqueProdutos();

         estoqueProdutos.adicionarProduto(1l,"produto A",50,10);
         estoqueProdutos.adicionarProduto(2l,"produto B",40,20);
         estoqueProdutos.adicionarProduto(3l,"produto C",30,30);
         estoqueProdutos.adicionarProduto(4l,"produto D",20,40);

         estoqueProdutos.exibirProdutos();

         System.out.println("Valor total do Estoque: R$"+estoqueProdutos.calcularValorToalEstoque());

         System.out.println("Produto mais Caro: "+estoqueProdutos.obterProdutoMaisCaro());

         System.out.println("Produto mais Barato: "+estoqueProdutos.obterProdutoMaisBarato());




     }


}
