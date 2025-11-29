package br.icev.vendas;

import java.util.HashMap;
import java.util.Map;

import br.icev.vendas.excecoes.QuantidadeInvalidaException;
import br.icev.vendas.excecoes.SemEstoqueException;

public class Estoque {
    private Map<String, Integer> itens = new HashMap<>();
    public void adicionarEstoque(String codigo, int quantidade) throws QuantidadeInvalidaException {
         if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade inválida");
        }

        int atual = 0;
        if (itens.containsKey(codigo)) {
            atual = itens.get(codigo);
        }
        itens.put(codigo, atual + quantidade);
    }


    public int getDisponivel(String codigo) {
         if (!itens.containsKey(codigo)) {
            return 0;
        }
        return itens.get(codigo);
    }
    

    public void reservar(String codigo, int quantidade)
            throws SemEstoqueException, QuantidadeInvalidaException {

        if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade inválida");
        }

        int disponivel = getDisponivel(codigo);

        
        if (quantidade > disponivel) {
            throw new SemEstoqueException("Sem estoque suficiente");
        }

        itens.put(codigo, disponivel - quantidade);
    }
}

