package org.example;
import java.util.ArrayList;


public class Biblioteca {
    private ArrayList <Livro> livros;



    public Biblioteca(){
        livros = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);

    }

    public void listarLivros() {
        System.out.println("Entrou no método listarLivros");

        for (Livro livro : livros) {
            livro.apresentar();
        }
    }

        public Livro buscarLivro(String titulo){
            for (Livro livro : livros) {
                if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                    return livro;
                }
            }
            return null;
        }











    }




