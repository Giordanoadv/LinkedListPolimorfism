import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        /*
         * A variável é do tipo List (interface)
         * O objeto criado é um ArrayList (implementação)
         * Isso permite trocar a implementação depois sem quebrar o código
         */
        List<String> listaArrayList = new ArrayList<>();

        // Usamos métodos definidos pela interface List
        listaArrayList.add("Elemento 1");
        listaArrayList.add("Elemento 2");

        /*
         * Mesma ideia, mas agora a implementação é LinkedList
         * Repare que o tipo da variável CONTINUA sendo List
         */
        List<String> listaLinkedList = new LinkedList<>();

        listaLinkedList.add("Elemento A");
        listaLinkedList.add("Elemento B");

        // As duas listas funcionam da mesma forma para quem usa List
        System.out.println("ArrayList: " + listaArrayList);
        System.out.println("LinkedList: " + listaLinkedList);

        /*
         * Aqui começa o polimorfismo de forma clara
         * A variável listaPolimorfica é do tipo List
         * Ela pode apontar para diferentes implementações
         */
        List<String> listaPolimorfica;

        /*
         * Agora listaPolimorfica aponta para um ArrayList
         * O código que usa a lista NÃO precisa saber disso
         */
        listaPolimorfica = new ArrayList<>();
        listaPolimorfica.add("Elemento 1");
        listaPolimorfica.add("Elemento 2");
        System.out.println("Lista usando ArrayList: " + listaPolimorfica);

        /*
         * Agora a mesma variável aponta para um LinkedList
         * Nenhum método muda, só a implementação interna
         * Isso é polimorfismo
         */
        listaPolimorfica = new LinkedList<>();
        listaPolimorfica.add("Elemento A");
        listaPolimorfica.add("Elemento B");
        System.out.println("Lista usando LinkedList: " + listaPolimorfica);
    }
}