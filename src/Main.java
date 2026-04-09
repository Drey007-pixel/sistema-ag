import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static List<Produto> lista = new ArrayList<>();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch(opcao){
                case 1:
                    cadastrar();
                    break;
                case 2:
                    listar();
                    break;
                case 3:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while(opcao != 3);
    }

    public static void cadastrar(){
        try {
            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Preço: ");
            double preco = sc.nextDouble();

            System.out.print("Quantidade: ");
            int quantidade = sc.nextInt();
            sc.nextLine();

            Produto p = new Produto(nome, preco, quantidade, true);
            lista.add(p);

            System.out.println("Produto cadastrado!");
        } catch(Exception e){
            System.out.println("Erro nos dados!");
            sc.nextLine();
        }
    }

    public static void listar(){
        if(lista.isEmpty()){
            System.out.println("Nenhum produto cadastrado.");
        } else {
            for(Produto p : lista){
                System.out.println(p);
            }
        }
    }
}
