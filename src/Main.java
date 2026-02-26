import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Criando clientes
        Cliente cliente1 = new Cliente("Arlimar", "111.222.333-44");
        Cliente cliente2 = new Cliente("Tarso", "999.888.777-66");

        // Criando contas
        Conta conta1 = new ContaCorrente(cliente1);
        Conta conta2 = new ContaPoupanca(cliente2);

        // Depositando valores iniciais
        conta1.depositar(1500);
        conta2.depositar(1000000);

        // Criando chaves PIX para as contas
        Pix pix1 = new Pix("arlimar@email.com");
        Pix pix2 = new Pix("11999999999");

        // Podemos guardar as chaves nas contas (se tiver atributo) ou em um mapa

        Conta[] contasDoBanco = {conta1, conta2};
        Conta contaAtiva = contasDoBanco[0];

        int op = 0;

        while (op != 9) {
            System.out.println("\n=== CAIXA ELETRÔNICO SENAI BANK ===");
            System.out.println("Bem vindo(a), " + contaAtiva.getNomeTitular() +
                    " | Conta: " + contaAtiva.getClass().getSimpleName() +
                    " | Nº: " + contaAtiva.getNumero());
            System.out.println("1 - Consultar Saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Transferir");
            System.out.println("5 - Trocar de Conta (Login)");
            System.out.println("6 - PIX");

            // --- OPÇÕES ESPECÍFICAS DE CADA CONTA ---
            if (contaAtiva instanceof ContaCorrente) {
                System.out.println("7 - Cobrar Taxa de Manutenção");
            }

            if (contaAtiva instanceof ContaPoupanca) {
                System.out.println("8 - Render Juros");
            }

            System.out.println("9 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                op = scanner.nextInt();

                switch (op) {

                    case 1:
                        contaAtiva.exibirDados();
                        break;

                    case 2:
                        System.out.print("Digite o valor para depositar: ");
                        double valorDeposito = scanner.nextDouble();
                        contaAtiva.depositar(valorDeposito);
                        break;

                    case 3:
                        System.out.print("Digite o valor para sacar: ");
                        double valorSaque = scanner.nextDouble();
                        contaAtiva.sacar(valorSaque);
                        break;

                    case 4: // Transferência normal
                        System.out.print("Digite o número da conta destino: ");
                        int numContaDestino = scanner.nextInt();

                        Conta contaDestino = null;

                        for (Conta c : contasDoBanco) {
                            if (c.getNumero() == numContaDestino) {
                                contaDestino = c;
                                break;
                            }
                        }

                        if (contaDestino != null && contaDestino != contaAtiva) {
                            System.out.print("Digite o valor para transferir: ");
                            double valorTransferencia = scanner.nextDouble();
                            contaAtiva.transferir(contaDestino, valorTransferencia);
                        } else {
                            System.out.println("Conta destino inválida ou igual à origem.");
                        }
                        break;

                    case 5: // Trocar de conta
                        System.out.println("\n--- CONTAS DISPONÍVEIS ---");

                        for (Conta c : contasDoBanco) {
                            System.out.println(
                                    "Nº: " + c.getNumero() +
                                            " | Titular: " + c.getNomeTitular() +
                                            " | Tipo: " + c.getClass().getSimpleName() +
                                            " | Saldo: R$ " + String.format("%.2f", c.getSaldo())
                            );
                        }

                        System.out.print("\nDigite o número da conta para login: ");
                        int numContaLogin = scanner.nextInt();

                        boolean encontrada = false;

                        for (Conta c : contasDoBanco) {
                            if (c.getNumero() == numContaLogin) {
                                contaAtiva = c;
                                encontrada = true;
                                break;
                            }
                        }

                        if (encontrada) {
                            System.out.println("Login efetuado com sucesso para " +
                                    contaAtiva.getNomeTitular());
                        } else {
                            System.out.println("Conta não encontrada.");
                        }
                        break;

                    case 6: // PIX
                        menuPix(scanner, contaAtiva, contasDoBanco);
                        break;

                    case 7: // Taxa (só para ContaCorrente)
                        if (contaAtiva instanceof ContaCorrente) {
                            ((ContaCorrente) contaAtiva).cobrarTaxa();
                        } else {
                            System.out.println("Opção válida apenas para Contas Correntes.");
                        }
                        break;

                    case 8: // Juros (só para ContaPoupanca)
                        if (contaAtiva instanceof ContaPoupanca) {
                            ((ContaPoupanca) contaAtiva).renderJuros();
                        } else {
                            System.out.println("Opção válida apenas para Contas Poupança.");
                        }
                        break;

                    case 9:
                        System.out.println("\nObrigado por usar o SENAI BANK. Volte sempre!");
                        break;

                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                        break;
                }

            } catch (InputMismatchException e) {
                System.out.println("Erro: Por favor, digite apenas números.");
                scanner.next(); 
            }
        }

        scanner.close();
    }


    public static void menuPix(Scanner scanner, Conta contaAtiva, Conta[] contasDoBanco) {
        System.out.println("\n--- MENU PIX ---");
        System.out.println("1 - PIX usando número da conta");
        System.out.println("2 - PIX usando chave (email/telefone)");
        System.out.println("3 - Voltar");
        System.out.print("Escolha: ");

        int opcaoPix = scanner.nextInt();

        switch (opcaoPix) {
            case 1:
                // PIX por número da conta
                System.out.print("Digite o número da conta destino: ");
                int numContaDestino = scanner.nextInt();

                Conta contaDestino = null;
                for (Conta c : contasDoBanco) {
                    if (c.getNumero() == numContaDestino) {
                        contaDestino = c;
                        break;
                    }
                }

                if (contaDestino != null && contaDestino != contaAtiva) {
                    System.out.print("Digite o valor do PIX: ");
                    double valorPix = scanner.nextDouble();

                    // Criando um PIX temporário para a transferência
                    Pix pixTemp = new Pix("transferencia");
                    pixTemp.transferir(contaAtiva, contaDestino, valorPix);

                } else {
                    System.out.println("Conta destino inválida ou igual à origem.");
                }
                break;

            case 2:
                // PIX por chave (simulado)
                System.out.println("\nChaves PIX disponíveis:");
                System.out.println("1 - arlimar@email.com (Arlimar)");
                System.out.println("2 - 11999999999 (Tarso)");
                System.out.print("Escolha a chave destino: ");

                int chaveEscolhida = scanner.nextInt();

                Conta destinoPorChave = null;
                String chaveUsada = "";

                if (chaveEscolhida == 1) {
                    destinoPorChave = contasDoBanco[0]; // Conta do Arlimar
                    chaveUsada = "arlimar@email.com";
                } else if (chaveEscolhida == 2) {
                    destinoPorChave = contasDoBanco[1]; // Conta do Tarso
                    chaveUsada = "11999999999";
                } else {
                    System.out.println("Chave inválida!");
                    return;
                }

                if (destinoPorChave != contaAtiva) {
                    System.out.print("Digite o valor do PIX: ");
                    double valorPix = scanner.nextDouble();

                    // Criando PIX com a chave escolhida
                    Pix pixComChave = new Pix(chaveUsada);
                    pixComChave.transferir(contaAtiva, destinoPorChave, valorPix);

                } else {
                    System.out.println("Não é possível fazer PIX para a própria conta!");
                }
                break;

            case 3:
                System.out.println("Voltando ao menu principal...");
                break;

            default:
                System.out.println("Opção PIX inválida!");
                break;
        }
    }
}