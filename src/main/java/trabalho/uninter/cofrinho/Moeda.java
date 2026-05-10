package trabalho.uninter.cofrinho;

public abstract class Moeda { // classe abstrata

    Double valor = 0.0; // valor inicial para cada moeda

    public Double valorCambio; // faço atribuição manual de cada valor de cambio em sua moeda respectiva

    public abstract Double info(); // metodo para falar a quantidade

    public abstract Double converter(); // metodo para converter a moeda

    public Double getValor() { // metodo responsavel por pegar o valor da moeda
        return valor;
    }

    public void setValor(Double valor) { // metodo responsavel para fazer o set da moeda (redefinir o valor)
        this.valor = valor;
    }

    public Double getValorCambio() { // metodo responsavel para pegar o valor cambio
        return valorCambio;
    }
}
