package org.example;

import java.util.Scanner;

public class Principal {
 public static void main(String[] args) {
  Scanner scan = new Scanner(System.in);


  Biblioteca biblioteca = new Biblioteca(); // criando objeto da classe bibli...


  // criando livro
  Livro livro1 = new Livro(
          "Dom Casmurro", "Machado de Assis", "9788535910663", true
  );

  Livro livro2 = new Livro(
          "O Pequeno Príncipe", "Antoine de Saint-Exupéry", "9788522031445", true
  );

  Livro livro3 = new Livro(
          "Harry Potter e a Pedra Filosofal", "J.K. Rowling", "9788532511010", false
  );

  Livro livro4 = new Livro(
          "A Culpa é das Estrelas", "John Green", "9788580572261", true
  );

  Livro livro5 = new Livro(
          "O Hobbit", "J.R.R. Tolkien", "9788595084742", false
  );

  Livro livro6 = new Livro(
          "1984", "George Orwell", "9788535914849", true
  );

  Livro livro7 = new Livro(
          "Orgulho e Preconceito", "Jane Austen", "\t9788544001820", true
  );

  Livro livro8 = new Livro(
          "A Revolução dos Bichos", "George Orwell", "9788535909555", true
  );


  // adicionando livro
  biblioteca.adicionarLivro(livro1);
  biblioteca.adicionarLivro(livro2);
  biblioteca.adicionarLivro(livro3);
  biblioteca.adicionarLivro(livro4);
  biblioteca.adicionarLivro(livro5);
  biblioteca.adicionarLivro(livro6);
  biblioteca.adicionarLivro(livro7);
  biblioteca.adicionarLivro(livro8);

  boolean rodando = true;

  while (rodando) {

       
   System.out.println("==== SELECIONE UMA OPÇÃO ====");
   System.out.println("1- Lista de livros");
   System.out.println("2- Pegar livro emprestado");
   System.out.println("3- Devolver livro");
   System.out.println("0- Sair.");
   String opcao = scan.nextLine();
   

   switch (opcao) {
    case "1":
     biblioteca.listarLivros();
     break;

    case "2":
     System.out.println("==================");
     System.out.println("Digite o nome do livro: ");
     String nome = scan.nextLine();

     System.out.println("Busquei: [" + nome + "]");
     Livro encontrado = biblioteca.buscarLivro(nome);

     if (encontrado == null) {
      System.out.println("Livro não encontrado");
     } else {
      System.out.println("Deseja pegar emprestado (Sim/Não?");
      System.out.println("=====================");


      String pegar = scan.nextLine();
      if (pegar.equalsIgnoreCase("Sim")) {
        encontrado.emprestarLivro();
        System.out.println("Livro emprestado com sucesso!");
              } else {
        System.out.println("Livro não emprestado");
        
      }
      
     }

     break;
    case "3":
     System.out.println("Digite o nome do livro:");
     String devolver = scan.nextLine();
     Livro l = biblioteca.buscarLivro(devolver);

     if (l == null) {
      System.out.println("Livro não encontrado");
     } else {
      l.devolverLivro();
     }
     break;

    case "0":
     System.out.printf("Encerrando...");
     rodando = false;
     break;

    default:
     System.out.println("Opção inválida");
   }


  }
 }
}
