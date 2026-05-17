public class Livro {


   String nome;
   String autor;
   String genero;  
   int numeroPaginas;
   String progresso;  


   public Livro(String nome, String autor, String genero, int numeroPaginas){
    this.nome = nome;
    this.autor = autor;
    this.genero = genero;
    this.numeroPaginas = numeroPaginas;
   
}

public String getNome(){
    return nome;
}
 public String getAutor(){
    return autor;
 }
 public String getGenero(){
    return genero;
 }
 public int getNumeroPaginas(){
    return numeroPaginas;
 }
 public String getProgresso(){
    return progresso;
 }





}