import java.util.Scanner;
class Conta {
    
    String conta;
    double saldo= 0.0;

    void depositarDinheiro(double valor){
        saldo= saldo+valor;
    }

    void sacarDinheiro(double valor){
        if (valor<= saldo) {
            saldo= saldo-valor;
        } else{
            System.out.println("Saldo insuficiente");
        }
    }

    double consultarSaldo(){
        return saldo;
    }

    public static void main(String[] args) {
        Conta c1 = new Conta();

        c1.saldo= 0.0;
        c1.conta= "123456";

        System.out.println("Conta: " + c1.conta);

        Scanner scanner= new Scanner(System.in);

        int opcao= 0;
        
        while (opcao !=4) {
            
            System.out.println("\n====================");
            System.out.println("    MENU BANCO");
            System.out.println("====================");
            System.out.println("1- Depositar");
            System.out.println("2- Sacar");
            System.out.println("3- Consultar saldo");
            System.out.println("4- Sair");
            System.out.println("====================");
            
            opcao= scanner.nextInt();

            if (opcao==1) {
                System.out.println("Digite quanto você quer depositar:");
                double valor= scanner.nextDouble();
                c1.depositarDinheiro(valor);}

            else if (opcao==2) {
            System.out.println("Digite quanto você quer sacar:");
            double valorSaque = scanner.nextDouble();
            c1.sacarDinheiro(valorSaque);}
        
            
            else if (opcao==3) {
            System.out.println("Saldo atual: " + c1.consultarSaldo()+ " reais");
            }

            else if (opcao== 4) {
                System.out.println("Encerrando o sistema...");
            }
            else{
                System.out.println("Opção inválida, tente novamente:");
            }
    }
    scanner.close();
    }
}