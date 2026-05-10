package trabalho.uninter.cofrinho;

import java.util.ArrayList;
import java.util.List;

public class Cofrinho {

    //criamos a lista de moedas
    List<Moeda> listaMoedas;

    public Cofrinho() { // crio no construtor uma lista com cada moeda, respectivamente Real na posição 0, Dolar na posição 1 e Euro na posição 2
        this.listaMoedas = new ArrayList<>();
        listaMoedas.add(new Real());
        listaMoedas.add(new Dolar());
        listaMoedas.add(new Euro());
    }

    public void adicionarMoeda(Moeda moeda) { // metodo para adicionar uma quantia para uma determinada moeda
        if(moeda instanceof Real){ // verificação para saber se a moeda que desejo adicionar pertence ao tipo Real (validação TRUE segue dentro do if, senã́o sai para o else)
            Moeda real = listaMoedas.getFirst(); //pego o primeiro elemento da listaMoedas e coloco na variavel real do tipo Moeda (se já tiver um elemento anterior, irá somar os valores anteriores)
            Double valorTotal = real.getValor() + moeda.getValor(); // soma o valor anterior da moeda e o atual da moeda e atribui na variavel valorTotal
            real.setValor(valorTotal); // faz um set o valor do real para o resultado da soma acima
            listaMoedas.set(0,real); // faz um set do real na lista de moedas
        }else if(moeda instanceof Dolar){ // verificação para saber se a moeda que desejo adicionar pertence ao tipo Dolar (validação TRUE segue dentro do if, senã́o sai para o else)
            Moeda dolar = listaMoedas.get(1);
            Double valorTotal = dolar.getValor() + moeda.getValor(); // segue o mesmo exemplo da moeda acima
            dolar.setValor(valorTotal);
            listaMoedas.set(1, dolar);
        } else if(moeda instanceof Euro){ // verificação para saber se a moeda que desejo adicionar pertence ao tipo Euro (validação TRUE segue dentro do if, senã́o sai para o else)
            Moeda euro = listaMoedas.get(2);
            Double valorTotal = euro.getValor() + moeda.getValor(); // segue o mesmo exemplo da moeda acima
            euro.setValor(valorTotal);
            listaMoedas.set(2, euro);
        } else { System.out.println("Não foi selecionada nenhuma moeda válida!");} // senão for selecionado nenhum dos 3 tipos de moedas pré-definidos, cai nessa condição de alerta
    }

    public void removerMoeda(Moeda moeda){ // metodo para remover uma quantia de uma determinada moeda
        if(moeda instanceof Real){ // assim como o metodo acima, verifica se a moeda é correspondente ao tipo Real
            if(moeda.getValor() > (listaMoedas.getFirst().getValor())){ // verifica se o valor a ser retirado é maior do que o valor já contido
                System.out.println("Não tem como retirar, pois o valor no cofrinho é menor que o valor a ser removido");
            } else{
            Moeda real = listaMoedas.getFirst(); //pega o primeiro elemento da lista moedas (Real)
            Double valorTotal = real.getValor() - moeda.getValor(); //faz a subtração do valor da moeda com o valor contido na lista (real)
            real.setValor(valorTotal); // faz um set no valor do real para o resultado da subtração acima
            listaMoedas.set(0, real);} // faz um set do real na lista de moedas
        } else if(moeda instanceof Dolar){ // verifica se a moeda é do tipo Dolar
            if(moeda.getValor() > (listaMoedas.get(1).getValor())){ // verifica se o valor a ser retirado é maior do que o valor já contido
                System.out.println("Não tem como retirar, pois o valor no cofrinho é menor que o valor a ser removido");
            } else {
                Moeda dolar = listaMoedas.get(1); //pega o segundo elemento da lista moedas (Dolar)
                Double valorTotal = dolar.getValor() - moeda.getValor(); // faz o mesmo esquema que acima
                dolar.setValor(valorTotal); // faz um set no valor do dolar para o resultado da subtração acima
                listaMoedas.set(1, dolar); // faz um set do dolar na lista de moedas
            }
        } else if (moeda instanceof Euro){ // verifica se a moeda é do tipo Euro
            if(moeda.getValor() > (listaMoedas.get(2).getValor())){ // verifica se o valor a ser retirado é maior do que o valor já contido
                System.out.println("Não tem como retirar, pois o valor no cofrinho é menor que o valor a ser removido");
            } else {
                Moeda euro = listaMoedas.get(2); //pega o terceiro elemento da lista moedas (Euro)
                Double valorTotal = euro.getValor() - moeda.getValor(); // faz o mesmo esquema que acima
                euro.setValor(valorTotal); // faz um set no valor do dolar para o resultado da subtração acima
                listaMoedas.set(2, euro); // faz um set do euro na lista de moedas
            }
        } else {System.out.println("Não foi selecionada nenhuma moeda válida!"); } // senão for de nenhum dos 3 tipos pré-definidos, cai nessa condição de alerta
    }

    public void listagemMoedas(){ // metodo para listar quanto há em cada moeda e seu valor de cambio
        System.out.println( "Total de cada moeda e seu valor de câmbio: \n"+ // imprimir
                // pego a lista de moedas, faço um get em cada elemento correspondente e chamo o metodo info pra pegar a quantidade armazenada
                // depois, refaço o processo de pegar cada elemento correspondente na lista e faço um get no valor de cambio previamente inserido em cada uma delas
                "Real: " + listaMoedas.getFirst().info() + ", valor de câmbio: " + listaMoedas.getFirst().getValorCambio() + "\n" +
                "Dolar: " + listaMoedas.get(1).info() + ", valor de câmbio: " + listaMoedas.get(1).getValorCambio() + "\n" +
                "Euro: " + listaMoedas.get(2).info() + ", valor de câmbio: " + listaMoedas.get(2).getValorCambio() + "\n");
    }

    public void totalConvertido(){ // metodo para mostrar o valor convertido das moedas (de cada moeda sozinha (exceto real pq não tem pq converter) e também da sua soma em conjunto com o real)
        // pegar valor convertido de dolar e euro
        Double dolar = listaMoedas.get(1).converter(); //crio a variavel dolar do tipo Double e atribuo a ela o elemento 1(Dolar) e pego o metodo converter
        Double euro = listaMoedas.get(2).converter(); //crio a variavel euro do tipo Double e atribuo a ela o elemento 2(Euro) e pego o metodo converter
        // imprimir os valores convertidos de dolar e euro
        System.out.println("O dolar convertido totaliza: " + dolar + "\nO euro convertido totaliza: " + euro);
        // somar nos reais
        Double real = listaMoedas.getFirst().valor; // crio a variavel real e atribuo a ela o valor do primeiro elemento da lista moedas (Real)
        Double total = real + euro + dolar; // crio a variavel total e atribuo a ela o resultado da soma do real, euro e dolar
        // limpar dolar e euro do cofrinho, já que foram convertidos pra real
        listaMoedas.set(1, new Dolar()); // fazendo um new ele vai criar o valor que está no construtor moeda(0.0)
        listaMoedas.set(2, new Euro()); // fazendo um new ele vai criar o valor que está no construtor moeda(0.0)
        listaMoedas.getFirst().setValor(total); //pego o primeiro elemento (Real) e faço um set da soma de todas as moedas convertidas para real
        // retornar valor total
        System.out.println("O resultado da soma de todas as moedas convertidas em conjunto com o real foi de: "+ total);
    }
}
