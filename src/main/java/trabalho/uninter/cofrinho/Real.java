package trabalho.uninter.cofrinho;

public class Real extends Moeda{

    public Real() { // construtor padrao
        valorCambio = 1.0; // como não vou trabalhar com a flutuação de câmbio, coloquei como imutável o valor aqui no construtor
    }

    public Real (Double valor){ // esse construtor também pode receber o valor do real
        this.valor = valor;
        valorCambio = 1.0; // como não vou trabalhar com a flutuação de câmbio, coloquei como imutável o valor aqui no construtor
    }

    @Override
    public Double info() { //metodo responsavel por retornar o valor/quantidade inserida dentro desta moeda
        return valor;
    }

    @Override
    public Double converter() {//metodo responsavel por fazer a conversao da moeda (multiplicando ela pelo seu valor de cambio)
        return valor * valorCambio;
    }

}
