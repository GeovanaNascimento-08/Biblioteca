package org.example;



public class Livro {


    //atributos
    private String titulo;
   private String autor;
   private String isbn;
   private boolean disponivel;


    //Construtores
    public Livro(String titulo, String autor, String isbn, boolean disponivel ) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponivel = disponivel;
    }



    //Getters > consulta ou obtem o valor de um atributo privado
    public String getTitulo(){
        return titulo;
    }

    public String getAutor(){
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean getDisponivel(){
        return disponivel;
    }


    // Setters > alterar o valor de um atributo privado
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public void setAutor(String autor){
        this.autor = autor;
    }

    public void setIsbn(String isbn){
        this.isbn = isbn;
    }

    public void setDisponivel(boolean disponivel){
        this.disponivel = disponivel;
    }


    // metodo emprestar livro
    public void emprestarLivro() {
        if (disponivel == true) {
           disponivel = false;
            System.out.println("Livro pronto para emprestar");
        } else {
            System.out.println("Livro já emprestado");
        }
    }


    // metodo devolver livro
    public void devolverLivro(){
        if(disponivel == false){
            disponivel = true;
            System.out.println("Livro devolvido! ");
        } else{
            System.out.println("Livro disponível.");
        }
    }

    public void apresentar(){
        System.out.println("=========================");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("ISBN: " + isbn);
        System.out.println("Disponível: " + disponivel);
    }


}