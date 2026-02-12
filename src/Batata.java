import java.util.Scanner;
public class Batata {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("----== Calculadora do 13° Terceiro ==----");
        System.out.println("=========================================");

        System.out.print("Por Gentileza, informe seu sálario bruto: ");
        double salario = scanner.nextDouble();

        System.out.print("Informe quantos meses trabahou(1 à 12): ");
        int meses = scanner.nextInt();

        System.out.print("Número de dependentes (para o cálculo do IRRF): ");
        int dependentes = scanner.nextInt();
        
        // Calculos infelizmente
        
        double valorBrutoProporcional,primeiraParcela, descontoINSS ,segundaParcela, descontoIRFF , valorDeducaoPorDependente;
        valorBrutoProporcional = (salario / 12) * meses;
        
        primeiraParcela = valorBrutoProporcional / 2;

        if (valorBrutoProporcional <= 1412){

            valorDeducaoPorDependente = 0;
            descontoINSS = (valorBrutoProporcional * 7.5) / 100;
        } else if (valorBrutoProporcional >= 1412 && valorBrutoProporcional <=  2661.29){
            valorDeducaoPorDependente = 21.18;
            descontoINSS = (valorBrutoProporcional * 9.0) / 100 ;
        } else if (valorBrutoProporcional > 2661.29 && valorBrutoProporcional <= 4000){
            valorDeducaoPorDependente = 101.19;
            descontoINSS = (valorBrutoProporcional * 12.0) / 100;
        } else {
            valorDeducaoPorDependente = 181.18;
            descontoINSS = (valorBrutoProporcional * 14.0) / 100;
        }


        double baseCalculoIRRF = valorBrutoProporcional - descontoINSS - (dependentes * valorDeducaoPorDependente);

        if (baseCalculoIRRF < 2259.20) {
            descontoIRFF = 0;
        } else if (baseCalculoIRRF > 2259.20 && baseCalculoIRRF <  2826.65){
            descontoIRFF = (baseCalculoIRRF * 7.5) / 100;
        } else if (baseCalculoIRRF > 2826.65 && baseCalculoIRRF <  3751.05){
            descontoIRFF = (baseCalculoIRRF * 15) / 100;
        } else if (baseCalculoIRRF > 3751.05 && baseCalculoIRRF <  4664.68){
            descontoIRFF = (baseCalculoIRRF * 22.5) / 100;
        } else{
            descontoIRFF = (baseCalculoIRRF * 27.5) / 100;
        }
        segundaParcela = valorBrutoProporcional - primeiraParcela - descontoINSS - descontoIRFF;

        double total = primeiraParcela + segundaParcela;
        System.out.println("---- Relatório do Cálculo do 13° Salário ----");
        System.out.println("Sálario Bruto Base: R$" + salario);
        System.out.println("Meses trabalhados: " + meses);
        System.out.println("------------------------------------------------");
        System.out.println("Valor bruto do 13° salário: R$"+ valorBrutoProporcional);
        System.out.println("------------------------------------------------");
        System.out.println("Adiantamento (1° Parcela): R$"+ primeiraParcela);
        System.out.println("---Descontos da 2° Parcela---");
        System.out.println("(-)INSS: R$" + descontoINSS);
        System.out.println("(-)IRRF: R$" + descontoIRFF);
        System.out.println("------------------------------------------------");
        System.out.println("Valor Líquido da 2° Parcela: R$"+ segundaParcela);
        System.out.println("=================================================");
        System.out.println("Total Líquido a receber (1° + 2°): R$"+total);

        scanner.close();
        
    }
}

