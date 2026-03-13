package app;

import java.util.Scanner;
import util.Validacoes;
import model.Filme;

public class Main {
   
    public static void main(String[] args) {

        //declaração do objeto
        Filme filme = new Filme("Teste", "comédia",  120);

        Scanner scanner = new Scanner(System.in);
        int opcao;

        //Menu 
         do {
            imprimirMenu();
            opcao = recebeOpcao(scanner);

            //Opções
            switch (opcao) {
                case 1:
                    System.out.println(filme.toString());
                    break;
                case 2:
                    alterarTitulo(filme, scanner);
                    break;
                case 3:
                    alterarGenero(filme, scanner);
                    break;
                case 4:
                    alterarDuracao(filme, scanner);
                    break;
                case 5:
                    filme.identificacao();
                    break;
                
                case 0:
                    System.out.println("Programa finalizado!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }

    //Menu pro usuário
    public static void imprimirMenu() {
        System.out.println("\n=== Menu de Acesso ===");
        System.out.println("1. Mostrar dados do filme");
        System.out.println("2. Alterar título");
        System.out.println("3. Alterar gênero");
        System.out.println("4. Alterar  duração");
        System.out.println("5. Mostrar informações");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static int recebeOpcao(Scanner scanner) {
        int opcao;
        try {
            opcao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite um número válido!");
            opcao = -1;
        }
        return opcao;
    }

    //Alteração do titulo e ver se ele é válido ou não
    public static void alterarTitulo(Filme filme, Scanner scanner) {
        System.out.print("Digite o novo título: ");
        String novoTitulo = scanner.nextLine();
        if (Validacoes.tituloValido(novoTitulo)) {
            filme.setTitulo(novoTitulo);
            System.out.println("Título alterado com sucesso!");
        } else {
            System.out.println(Validacoes.mensagemErroTitulo(novoTitulo));
        }
    }

    //Alteração do gênero e ver se ele é válido ou não
    public static void alterarGenero(Filme filme, Scanner scanner) {
        System.out.print("Digite o novo gênero: ");
        String novoGenero = scanner.nextLine();
        if (Validacoes.generoValido(novoGenero)) {
            filme.setGenero(novoGenero);
            System.out.println("Gênero alterado com sucesso!");
        } else {
            System.out.println(Validacoes.mensagemErroGenero(novoGenero));
        }
    }

    //Alteração da duração e ver se ela é válida ou não
    public static void alterarDuracao(Filme filme, Scanner scanner) {
        System.out.print("Digite a nova duração: ");
        try {
            int novaDuracao = Integer.parseInt(scanner.nextLine());
            if (Validacoes.duracaoValida(novaDuracao)) {
                filme.setDuracao(novaDuracao);
                System.out.println("Duração alterada com sucesso!");
            } else {
                System.out.println(Validacoes.mensagemErroDuracao(novaDuracao));
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: Por favor, digite um número inteiro válido!");
        }
    }

}