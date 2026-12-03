import java.util.Scanner;
import javax.swing.JOptionPane;

public class Caixa {

    public static void main(String[] args) {

        int numeroConta = 0;
        int senha = 0;
        int valorDeposito = 0;

        Scanner input = new Scanner(System.in);

        String interface1 = JOptionPane.showInputDialog(
            "1 - Consultar Saldo\n" +
            "2 - Realizar Saque\n" +
            "3 - Realizar Depósito\n" +
            "0 - Sair"
        );

        // Estoque de notas
        int ratatouilles100 = 40;
        int ratatouilles50 = 40;
        int ratatouilles20 = 30;
        int ratatouilles10 = 30;
        int ratatouilles5 = 15;
        int ratatouilles2 = 15;

        // Contas: número, senha e saldo
        int[][] contas = {
            {1, 1, 4000},
            {2, 2, 2500},
            {3, 3, 1000},
            {4, 4, 500},
            {5, 5, 3000}
        };

        int opcao = Integer.parseInt(interface1);

        // Opção 1 - Consulta o saldo
        if (opcao == 1) {

            boolean contaEncontrada = false;

            while (!contaEncontrada) {

                System.out.println("Digite sua conta:");
                numeroConta = input.nextInt();

                System.out.println("Digite sua senha:");
                senha = input.nextInt();

                for (int i = 0; i < contas.length; i++) {

                    if (numeroConta == contas[i][0] &&
                        senha == contas[i][1]) {

                        contaEncontrada = true;

                        System.out.println("Login realizado com sucesso!");
                        System.out.println("Saldo da sua conta: R$ " + contas[i][2]);

                        break;
                    }
                }

                if (!contaEncontrada) {
                    System.out.println("Conta ou senha incorreta!");
                    System.out.println("Tente novamente.\n");
                }
            }
        }

        // Opção 2 - Realiza o saque
        if (opcao == 2) {

            boolean contaEncontrada = false;

            while (!contaEncontrada) {

                System.out.println("Digite sua conta:");
                numeroConta = input.nextInt();

                System.out.println("Digite sua senha:");
                senha = input.nextInt();

                for (int i = 0; i < contas.length; i++) {

                    if (numeroConta == contas[i][0] &&
                        senha == contas[i][1]) {

                        contaEncontrada = true;

                        System.out.println("Login realizado com sucesso!");

                        System.out.println("Digite o valor que irá sacar:");
                        int saque = input.nextInt();

                        // Verificando o saldo
                        if (saque <= 0) {

                            System.out.println("Valor de saque inválido!");

                        } else if (saque > contas[i][2]) {

                            System.out.println("Saldo insuficiente!");

                        } else {

                            int restante = saque;

                            int notas100 = 0;
                            int notas50 = 0;
                            int notas20 = 0;
                            int notas10 = 0;
                            int notas5 = 0;
                            int notas2 = 0;

                            // Calculando as notas disponíveis
                            //100 → 50 → 20 → 10 → 5 → 2
                            
                            //O Math.min() compara dois valores e retorna o menor deles.
                            //restante / 100: quantas notas de 100 serao necessárias.
                            notas100 = Math.min(restante / 100, ratatouilles100);
                            restante -= notas100 * 100;
                            //^restante = restante - (notas100 * 100);^

                            notas50 = Math.min(restante / 50, ratatouilles50);
                            restante -= notas50 * 50;

                            notas20 = Math.min(restante / 20, ratatouilles20);
                            restante -= notas20 * 20;

                            notas10 = Math.min(restante / 10, ratatouilles10);
                            restante -= notas10 * 10;
                            
                         // Verificando se podemos utilizar notas de 5
                            int quantidade5 = Math.min(restante / 5, ratatouilles5);
                            
                            if ((restante - (quantidade5 * 5)) % 2 == 0) {
                                notas5 = quantidade5;
                            } else if (quantidade5 > 0 && (restante - ((quantidade5 - 1) * 5)) % 2 == 0) {
                                notas5 = quantidade5 - 1;
                            }
                            
                            restante -= notas5 * 5;

                            notas2 = Math.min(restante / 2, ratatouilles2);
                            restante -= notas2 * 2;

                            // Verificando se o caixa consegue realizar o saque

                            if (restante > 0) {

                                System.out.println("Não foi possível realizar o saque.");
                                System.out.println("O caixa não possui notas suficientes para esse valor.");

                            } else {

                                // Atualiza o estoque das notas

                                ratatouilles100 -= notas100;
                                ratatouilles50 -= notas50;
                                ratatouilles20 -= notas20;
                                ratatouilles10 -= notas10;
                                ratatouilles5 -= notas5;
                                ratatouilles2 -= notas2;

                                // Atualizando o saldo da conta

                                contas[i][2] -= saque;

                                // Exibindo o resultado

                                System.out.println("\nSaque de " + saque + " ratatouilles realizado com sucesso!");
                                
                            
                                System.out.println("\nNotas entregues:");
                                //Quantidade de notas entregues ao usuario
                                System.out.println("100 ratatouilles: " + notas100);
                                System.out.println("50 ratatouilles: " + notas50);
                                System.out.println("20 ratatouilles: " + notas20);
                                System.out.println("10 ratatouilles: " + notas10);
                                System.out.println("5 ratatouilles: " + notas5);
                                System.out.println("2 ratatouilles: " + notas2);
                                
                                //exibe ao usuário o seu saldo atualizado
                                System.out.println("\nSeu novo saldo é: R$ " + contas[i][2]);

                                // exibe ao usuário o estoque atualizado

                                System.out.println("\nEsse é o saldo de notas atualizado do caixa:");

                                System.out.println("Notas de 100: " + ratatouilles100);
                                System.out.println("Notas de 50: " + ratatouilles50);
                                System.out.println("Notas de 20: " + ratatouilles20);
                                System.out.println("Notas de 10: " + ratatouilles10);
                                System.out.println("Notas de 5: " + ratatouilles5);
                                System.out.println("Notas de 2: " + ratatouilles2);
                            }
                        }

                        break;
                    }
                }

                if (!contaEncontrada) {
                    System.out.println("Conta ou senha incorreta!");
                    System.out.println("Tente novamente.\n");
                }
            }
        }

        // Opção 3 - Aqui é o código do depósito 
        if (opcao == 3) {

            boolean contaEncontrada = false;

            while (!contaEncontrada) {

                System.out.println("Digite sua conta:");
                numeroConta = input.nextInt();

                System.out.println("Digite sua senha:");
                senha = input.nextInt();

                for (int i = 0; i < contas.length; i++) {

                    if (numeroConta == contas[i][0] &&
                        senha == contas[i][1]) {

                        contaEncontrada = true;

                        System.out.println("Login realizado com sucesso!");

                        System.out.println("Digite o valor que irá depositar:");
                        valorDeposito = input.nextInt();

                        // Loop para validar o depósito
                        while (valorDeposito <= 0) {

                            System.out.println("Valor de depósito inválido!");
                            System.out.println("Digite um valor maior que zero:");

                            valorDeposito = input.nextInt();
                        }

                        // Realiza o depósito
                        contas[i][2] += valorDeposito;

                        System.out.println("Depósito realizado com sucesso!");
                        System.out.println("Seu novo saldo é: R$ " + contas[i][2]);

                        break;
                    }
                }

                if (!contaEncontrada) {

                    System.out.println("Conta ou senha incorreta!");
                    System.out.println("Tente novamente.\n");
                }
            }
        }

        // Opção 0 - SAIR
        if (opcao == 0) {

            System.out.println("Saindo do Caixa Eletrônico. Até logo!");

        }

        input.close();
    }
}
