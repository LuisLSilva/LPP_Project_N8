import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

//Classe CaixaGenerica
class CaixaGenerica<T> {
    private T conteudo;


    public CaixaGenerica(T conteudo) {
        this.conteudo = conteudo;
    }

    public T getConteudo() {
        return conteudo;
    }
}

public class Main {
    public static void main(String[] args) {

        // ArrayList para guardar números inteiros
        ArrayList<Integer> numeros = new ArrayList<>();
        String res;

        // Criação de uma coleção do tipo ArrayList para guardar elementos do tipo CaixaGenerica
        ArrayList<CaixaGenerica<Integer>> caixas = new ArrayList<>();


        do {
            System.out.println("---------           [Projecto Número 8]       ----------------");
            System.out.println("1. Crie e insira números inteiros numa coleção do tipo ArrayList.");
            System.out.println("2. Crie e insira elementos numa coleção do tipo ArrayList para guardar elementos do tipo CaixaGenerica.");
            System.out.println("3. Sair do programa.");
            System.out.println("Seleccione uma das duas opções:");
            Scanner inputA = new Scanner(System.in);
            int choice = inputA.nextInt();

            switch (choice) {

                case 1:

                    do {
                        System.out.println("Insira um número inteiro:");
                        Scanner input = new Scanner(System.in);
                        int num = input.nextInt();

                        //Inserir elemenos na colecção
                        numeros.add(num);

                        System.out.println("Deseja inserir mais números? [Resposta: sim | nao]");
                        Scanner input2 = new Scanner(System.in);
                        res = input2.next().toLowerCase();
                    } while (res.equals("sim"));


                    //Listar os elementos, usando o ciclo "for each"
                    System.out.println("Lista de elementos usando um for each loop:");
                    for (Integer numero : numeros) {
                        System.out.println(numero);
                    }

                    System.out.println();

                    //Em alternativa é usado um iterador
                    System.out.println("Lista de elementos usando um iterator:");
                    Iterator<Integer> iterator = numeros.iterator();
                    while (iterator.hasNext()) {
                        System.out.println(iterator.next());
                    }

                break;

                case 2:

                    do {
                        System.out.println("Insira um número inteiro:");
                        Scanner input = new Scanner(System.in);
                        int num = input.nextInt();

                        //Inserir elemenos na CaixaGenerica
                        caixas.add(new CaixaGenerica<>(num));

                        System.out.println("Deseja inserir mais números? [Resposta: sim | nao]");
                        Scanner input2 = new Scanner(System.in);
                        res = input2.next().toLowerCase();
                    } while (res.equals("sim"));

                    //Listar os elementos, usando o ciclo "for each"
                    System.out.println("Lista de CaixaGenerica elementos usando um for each loop:");
                    for (CaixaGenerica<Integer> caixa : caixas) {
                        System.out.println(caixa.getConteudo());
                    }

                    System.out.println();

                    //Em alternativa é usado um iterador
                    System.out.println("Lista de CaixaGenerica elementos usando um iterator:");
                    Iterator<CaixaGenerica<Integer>> caixaIterator = caixas.iterator();
                    while (caixaIterator.hasNext()) {
                        System.out.println(caixaIterator.next().getConteudo());
                    }

                break;

                case 3:
                    System.out.println("Programa terminado");
                    System.exit(0);
                break;


                default:
                    System.out.println("Necessita de escolher de 1 a 3.");
            }
        }while(true);
    }
}
