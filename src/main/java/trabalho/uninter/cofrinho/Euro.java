package trabalho.uninter.cofrinho;

public class Euro extends Moeda{

    public Euro() { // construtor padrao
        valorCambio = 4.0; // como não vou trabalhar com a flutuação de câmbio, coloquei como imutável o valor aqui no construtor
    }

    public Euro(Double valor){
        this.valor = valor; // esse construtor tambem pode receber o valor do euro
        valorCambio = 4.0; // como não vou trabalhar com a flutuação de câmbio, coloquei como imutável o valor aqui no construtor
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
