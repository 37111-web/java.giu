package app;

import java.util.Scanner;

import modelo.Gato;
import util.Validacoes;

public class Main{

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);    
        Gato gato = new Gato ("Teste", 2, "raça");

        int opcao;

        do {

            imprimirMenu();
            
            opcao = recebeOp(sc);

            switch (opcao) {
                case 1:
                    System.out.println(gato.toString());
                    break;
                case 2:
                    alterarNome(gato, sc);
                    break;
                case 3:
                    alterarIdade(gato, sc);
                    break;
                case 4:
                    gato.emitirSom();
                    break;
                case 5:
                    alterarRaça(gato, sc);
                    break;
                case 0:
                    System.out.println("Programa finalizado!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }

    public static void imprimirMenu() {
        System.out.println("\n=== Menu de Acesso ===");
        System.out.println("1. Mostrar dados da gato");
        System.out.println("2. Alterar nome");
        System.out.println("3. Alterar idade");
        System.out.println("4. Mostrar emitirSom");
        System.out.println("5. Alterar Raça");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static int recebeOp(Scanner scanner){
        int opcao;
        try {
            opcao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite um número válido!");
            opcao = -1;
        }
        return opcao;
    }

    public static void alterarNome(Gato gato, Scanner scanner) {
        System.out.print("Digite o novo nome: ");
        String novoNome = scanner.nextLine();
        if (Validacoes.nomeValido(novoNome)) {
            gato.setNome(novoNome);
            System.out.println("Nome alterado com sucesso!");
        } else {
            System.out.println(Validacoes.mensagemErroNome(novoNome));
        }
    }

    public static void alterarIdade(Gato gato, Scanner scanner) {
        System.out.print("Digite a nova idade: ");
        try {
            int novaIdade = Integer.parseInt(scanner.nextLine());
            if (Validacoes.idadeValida(novaIdade)) {
                gato.setIdade(novaIdade);
                System.out.println("Idade alterada com sucesso!");
            } else {
                System.out.println(Validacoes.mensagemErroIdade(novaIdade));
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: Por favor, digite um número inteiro válido!");
        }
    }

    public static void alterarRaça(Gato gato, Scanner scanner) {
        System.out.print("Digite a nova Raça (em metros, ex: 1.75): ");
        try {
            double novaRaça = Double.parseDouble(scanner.nextLine());
            if (Validacoes.RaçaValida(novaRaça)) {
                gato.SetRaça(novaRaça);
                System.out.println("Raça alterada com sucesso!");
            } else {
                System.out.println(Validacoes.mensagemErroRaça(novaRaça));
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: Por favor, digite um número válido para a Raça!");
        }
    }