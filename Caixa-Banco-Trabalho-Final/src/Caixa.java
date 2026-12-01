import java.util.Scanner;

import javax.swing.JOptionPane;

public class Caixa {

    public static void main(String[] args) {

        int numeroConta = 0;
        int senha = 0;
        double valorDeposito = 0;
        
        Scanner input = new Scanner(System.in);
    	
    	String interface1 = JOptionPane.showInputDialog(
                "1 - Consultar Saldo\n" +
                "2 - Realizar Saque\n" +
                "3 - Realizar Depósito\n" +
                "0 - Sair"
        );

        int ratatouilles100 =  40;//notas
        int ratatouilles50 =  40;//notas
        int ratatouilles20 =  30;//notas
        int ratatouilles10 =  30;//notas
        int ratatouilles5 = 15;//notas
        int ratatouilles2 = 15;//notas
    	
    	int[][] contas = {
            {1, 1, 4000},
            {2, 2, 2500},
            {3, 3, 1000},
            {4, 4, 500},
            {5, 5, 3000}
        };

        int opcao = Integer.parseInt(interface1);

       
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
        
        if (opcao == 2) {
            System.out.println("Digite sua conta");
            numeroConta = input.nextInt();
        }
         if(opcao == 3) {
        	 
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
                    System.out.println("Digite o valor que ira depositar: ");
                	valorDeposito = input.nextDouble();
                	contas[i][2] += valorDeposito;
                    System.out.println("Seu novo Saldo da sua conta é : R$ " + contas[i][2]);

                    break;
                }
            }

            if (!contaEncontrada) {
                System.out.println("Conta ou senha incorreta!");
                System.out.println("Tente novamente.\n");
            }
          }
        	
        }
         if(opcao == 0) {
            System.out.println("Saindo do Caixa Eletrônico. Até logo!");
            
        }

    }
}
