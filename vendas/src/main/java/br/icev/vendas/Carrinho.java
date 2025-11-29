package br.icev.vendas;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import br.icev.vendas.excecoes.QuantidadeInvalidaException;

public class Carrinho {
    private Map<Produto, Integer> itens = new HashMap<>();
    public void adicionar(Produto produto, int quantidade) throws QuantidadeInvalidaException {
        if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade deve ser positiva.");
        }
        int atual = itens.getOrDefault(produto, 0);
        itens.put(produto, atual + quantidade);
    }
    

    public BigDecimal getSubtotal() {
        
        BigDecimal soma = BigDecimal.ZERO;

    for (Produto p : itens.keySet()) {

        int qtd = itens.get(p);
        BigDecimal preco = p.getPrecoUnitario(); 

        BigDecimal parcial = preco.multiply(new BigDecimal(qtd));

        soma = soma.add(parcial);
    }

    return soma.setScale(2, BigDecimal.ROUND_HALF_UP);

        
    }

    public BigDecimal getTotalCom(PoliticaDesconto politica) {

        BigDecimal subtotal = getSubtotal();

        BigDecimal total = politica.aplicar(subtotal);

        if (total.compareTo(BigDecimal.ZERO) < 0) {
            return new BigDecimal("0.00");
        }

        return total.setScale(2, BigDecimal.ROUND_HALF_UP);
    }
    

    public int getTotalItens() {

        int total = 0;
        for (int qtd : itens.values()) {
            total = total + qtd;
        }

        return total;

    }

}