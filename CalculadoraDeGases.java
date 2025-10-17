package calculadora;
import java.util.Scanner;
public class CalculadoraDeGases {

    
    public static void main (String[] args){
        CalculadoraDeGases cal =new CalculadoraDeGases();
        cal.menu();
    }

    //Atributos

    private double p1, v1, t1;
    private double p2, v2, t2;

    Scanner sc = new Scanner(System.in);

    //Isotermica p1*v1=p2*v2

    public void isotermica() {
        System.out.println("Digite o valor de p1: ");
        p1 = sc.nextDouble();
        System.out.println("Digite o valor de v1: ");
        v1 = sc.nextDouble();
        System.out.println("Digite o valor de p2: ");
        p2 = sc.nextDouble();
        v2 = (p1 * v1) / p2;
        System.out.println("V2 = " + v2);
    }

    //Isobarica v1/t1=v2/t2

    public void isobarica() {
        System.out.println("Digite o valor de v1: ");
        p1 = sc.nextDouble();
        System.out.println("Digite o valor de t1 (em Kelvin): ");
        v1 = sc.nextDouble();
        System.out.println("Digite o valor de t2 (em Kelvin): ");
        p2 = sc.nextDouble();
        v2 = (v1 * t2) / t1;
        System.out.println("V2 = " + v2);
    }

    //Isovolumetrica  P1 / T1 = P2 / T2

    public void Isovolumetrica() {
        System.out.println("Digite o valor de p1: ");
        p1 = sc.nextDouble();
        System.out.println("Digite o valor de t1 (em Kelvin): ");
        v1 = sc.nextDouble();
        System.out.println("Digite o valor de t2 (em Kelvin): ");
        p2 = sc.nextDouble();
        v2 = (p1 * t2) / t1;
        System.out.println("p2 = " + p2);
    }

     // Equação geral: p1*v1/t1=P2*V2/T2

    public void equacaoGeral() {
         int escolha;
        System.out.println("O que você deseja calcular?");
        System.out.println("1 - volume ");
        System.out.println("2 - pressaõ");
        System.out.println("3 - tmperatura");
        System.out.print("Escolha: ");
        escolha = sc.nextInt();
 
        switch (escolha) {
            case 1:
                System.out.println("Digite p1:");
                p1 = sc.nextDouble();
                System.out.println("Digite v1:");
                v1 = sc.nextDouble();
                System.out.println("Digite t1:");
                t1 = sc.nextDouble();
                System.out.println("Digite p2:");
                p2 = sc.nextDouble();
                System.out.println("Digite t2:");
                t2 = sc.nextDouble();
                v2 = (p1 * v1 * t2) / (p2 * t1);
                System.out.println("O valor de V2 eh: " + v2);
                break;
            case 2:
                System.out.println("Digite p1:");
                p1 = sc.nextDouble();
                System.out.println("Digite v1:");
                v1 = sc.nextDouble();
                System.out.println("Digite t1:");
                t1 = sc.nextDouble();
                System.out.println("Digite v2:");
                v2 = sc.nextDouble();
                System.out.println("Digite t2:");
                t2 = sc.nextDouble();
                p2 = (p1 * v1 * t2) / (v2 * t1);
                System.out.println("O valor de P2 eh: " + p2);
                break;
            case 3:
                System.out.println("Digite p1:");
                p1 = sc.nextDouble();
                System.out.println("Digite v1:");
                v1 = sc.nextDouble();
                System.out.println("Digite t1:");
                t1 = sc.nextDouble();
                System.out.println("Digite p2:");
                p2 = sc.nextDouble();
                System.out.println("Digite v2:");
                v2 = sc.nextDouble();
                t2 = (p2 * v2 * t1) / (p1 * v1);
                System.out.println("O valor de T2 eh: " + t2);
                break;
            default:
                System.out.println("Opcao invalida!");
        }
    }

    //Menu

    public void menu() {
        int opcao;
        do {
            System.out.println("\n=== Calculadora de Gases ===\n");
            System.out.println("1 - Transformação Isotérmica");
            System.out.println("2 - Transformação Isobárica");
            System.out.println("3 - Transformação Isovolumétrica");
            System.out.println("4 - Equação Geral dos Gases");
            System.out.println("0 - Sair\n");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> isotermica();
                case 2 -> isobarica();
                case 3 -> Isovolumetrica();
                case 4 -> equacaoGeral();
                case 0 -> System.out.println("Fim");
                default -> System.out.println("Opção inexistente!");
            }
        } while (opcao != 0);
    }
 }

