import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        int opcao = -1;
            while(opcao != 0) {
                System.out.println("===Menu===");
                System.out.println("1 - Meus Livros");
                System.out.println("2 - Cadastrar Livros");
                System.out.println("3 - Sair");

                
            
                opcao = scanner.nextInt();
                scanner.nextLine();

    switch(opcao){
        case 1:
            System.out.println( "Livros lidos:");
            biblioteca.listarLivros(); 
            break;
        case 2: 
        System.out.println("Cadastrar Livro:");
        System.out.println("Nome do Livro:");
        String nome = scanner.nextLine();
        System.out.println("Autor");
        String autor = scanner.nextLine();
        System.out.println("Numero de Paginas");
        int numeroPaginas =  scanner.nextInt();
        scanner.nextLine();
        System.out.println("genero");
        String genero = scanner.nextLine();

        Livro livro = new Livro(nome, autor, genero, numeroPaginas);
        biblioteca.cadastrarLivro(livro);
        break;
    
        case 3:
            System.out.println("Saindo...");
            break;

            default:
                System.out.println("Opcao Invalida");

    }
}
scanner.close();

    }
}
