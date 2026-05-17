import java.util.ArrayList;

public class Biblioteca {
    
    private ArrayList<Livro> livros;

public Biblioteca(){
    livros = new ArrayList<>();
}

public void cadastrarLivro(Livro livro){
    livros.add(livro);
    System.out.println("livro cadastrado com sucesso");
}
public void listarLivros(){
    if (livros.isEmpty()){
        System.out.println("nenhum livro cadatrado");
        return;
    }
    for (int i = 0; i < livros.size(); i++){
        System.out.println((i + 1) + " - " + livros.get(i).getNome());
    }
}
public void mostrarDetalhes(int indice){
    if (indice < 0 || indice >= livros.size()){
        System.out.println("Indice invalido");
        return;
    }

Livro livro = livros.get(indice);
System.out.println("nome:" + livro.getNome());
System.out.println("autor:" + livro.getAutor());
System.out.println("Paginas:"+ livro.getNumeroPaginas());
System.out.println("Genero:" + livro.getGenero());
System.out.println("Progresso" + livro.getProgresso());
}
}

