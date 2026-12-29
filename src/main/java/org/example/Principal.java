package org.example;

import java.util.Scanner;

public class Principal {
 public static void main(String[] args) {
  Scanner scan = new Scanner(System.in);
  Biblioteca biblioteca = new Biblioteca(); // criando objeto da classe bibli...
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
        biblioteca.diagnostico(nome);
        if (biblioteca.emprestarNoBanco(nome)) {
            System.out.println("Livro emprestado com sucesso!");
        } else {
            System.out.println("Livro não encontrado ou indisponível.");
        }
        break;
    case "3":
     System.out.println("Digite o nome do livro:");
        if (biblioteca.devolverNoBanco(scan.nextLine())){
           System.out.println("Livro devolvido com sucesso!");
                   } else {
           System.out.println("Livro não encontrado ou indisponível.");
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
