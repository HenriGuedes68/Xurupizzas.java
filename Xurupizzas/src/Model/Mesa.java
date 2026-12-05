/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author henri
 */
import java.util.ArrayList;


public class Mesa {

    private int numero;
    private ArrayList<Produto> produtos;

    public Mesa(int numero) {
        this.numero = numero;
        produtos = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public double calcularTotal() {

        double total = 0;

        for (Produto p : produtos) {
            total += p.getPreco();
        }

        return total;
    }

    public int getNumero() {
        return numero;
    }
}
