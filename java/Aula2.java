import java.util.Scanner;
public class Aula2


public static void main(String[] args){     
    Scanner entrada = new Scanner(System.in);
    System.out.println("Bem vindo a Escola! Digite o que você quer fazer [1]Cadastrar notas... [2]Ver média... [3] Ver situação... [4]Sair");
    while(entrada != 4);
    int dia = entrada.nextInt();
    switch(dia)
    {
        case 1:
        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite sua primeira nota: ");
        double nota1 = entrada.nextDouble();
        System.out.print("Digite sua segunda nota: ");
        double nota2 = entrada.nextDouble();
        System.out.print("Digite sua terceira nota: ");
        double nota3 = entrada.nextDouble();
        break;
}




    //     Scanner entrada = new Scanner(System.in);
    //     System.out.print("Digite sua primeira nota: ");
    //     double nota1 = entrada.nextDouble();
    //     System.out.print("Digite sua segunda nota: ");
    //     double nota2 = entrada.nextDouble();
    //     System.out.print("Digite sua terceira nota: ");
    //     double nota3 = entrada.nextDouble();
    //     double media = (nota1 + nota2 + nota3)/3;
    //     System.out.println("Sua média é " + media);
    //     if(media>=7)
    //         System.out.println("Aprovado");
        
    //     else
    //         System.out.println("Reprovado");

    // }
}

