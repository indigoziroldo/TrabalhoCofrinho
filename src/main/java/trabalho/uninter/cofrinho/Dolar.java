package trabalho.uninter.cofrinho;

public class Dolar extends Moeda{ // moeda do tipo DOLAR

    public Dolar() { // construtor padrao
        valorCambio = 2.5; // como não vou trabalhar com a flutuação de câmbio, coloquei como imutável o valor aqui no construtor
    }

    public Dolar(Double valor){
        this.valor = valor;
        valorCambio = 2.5;// como não vou trabalhar com a flutuação de câmbio, coloquei como imutável o valor aqui no construtor
    }

    @Override
    public Double info() {//metodo responsavel por retornar o valor/quantidade inserida dentro desta moeda
        return valor;
    }

    @Override
    public Double converter() {//metodo responsavel por fazer a conversao da moeda (multiplicando ela pelo seu valor de cambio)
        return valor * valorCambio;
    }

}
