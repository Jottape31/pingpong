import java.util.Scanner;
public class DecimoTerSalario {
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

        double valorBrutoProporcional,primeiraParcela;
        valorBrutoProporcional = (salario / 12) * meses;
        
        primeiraParcela = valorBrutoProporcional / 2;
 
        // CALCULAR DESCONTO INSS
        
        double Inss = 0,valorDeducaoPorDependente = 0,descontoIRRF = 0, desontoINSS = 0;

        if(valorBrutoProporcional <= 1412){
            valorDeducaoPorDependente = 0;
            Inss =  7.5 / 100;
            desontoINSS = valorBrutoProporcional - valorBrutoProporcional - Inss;
        } else if (valorBrutoProporcional > 1412 && valorBrutoProporcional <=2666){
            valorDeducaoPorDependente = 21.18;
            Inss = 9 / 100;
            desontoINSS = valorBrutoProporcional - valorBrutoProporcional - Inss;
        } else if (valorBrutoProporcional > 2666 && valorBrutoProporcional <= 4000){
            
            valorDeducaoPorDependente = 101.18;
            Inss = 12 / 100;
            desontoINSS = valorBrutoProporcional - valorBrutoProporcional - Inss;

        } else if(valorBrutoProporcional > 4000){

            valorDeducaoPorDependente = 181.18;
            Inss = 14 /100;
            desontoINSS = valorBrutoProporcional - valorBrutoProporcional - Inss;
            
        }


        // CALCULO IRRF

        double baseCalculoIRRF = valorBrutoProporcional - Inss - (dependentes * valorDeducaoPorDependente);
        double segundaParcela = valorBrutoProporcional - primeiraParcela - Inss - descontoIRRF;

        segundaParcela = valorBrutoProporcional - primeiraParcela - Inss - descontoIRRF;
        double total = primeiraParcela + segundaParcela;
        // MOSTRAR
        
        if(baseCalculoIRRF <= 2259.20){
            descontoIRRF = 0;
        } else if (baseCalculoIRRF > 2259.20 && baseCalculoIRRF <= 2828.65) {
            descontoIRRF = 7.50 / 100;
        } else if (baseCalculoIRRF > 2826.66 && baseCalculoIRRF <=  3751.05) {
            descontoIRRF = 15 / 100;
        } else if (baseCalculoIRRF > 3751 && baseCalculoIRRF <= 4664.68){
            descontoIRRF = 22.5 / 100;
        } else if (baseCalculoIRRF > 4664.68){
            descontoIRRF = 27.5 / 100;
        }

        System.out.println("---- Relatório do Cálculo do 13° Salário ----");
        System.out.println("Sálario Bruto Base: " + salario);
        System.out.println("Meses trabalhados" + meses);
        System.out.println("------------------------------------------------");
        System.out.println("Valor bruto do 13° salário: " + salario );
        System.out.println("------------------------------------------------");
        System.out.println("Adiantamento (1° Parcela): " + primeiraParcela);
        System.out.println("---Descontos da 2° Parcela---");
        System.out.println("(-)INSS: " + desontoINSS);
        System.out.println("(-)IRRF: " + descontoIRRF);
        System.out.println("------------------------------------------------");
        System.out.println("Valor Líquido da 2° Parcela: " + segundaParcela);
        System.out.println("=================================================");
        System.out.println("Total Líquido a receber (1° + 2°): " + total);
 
        

          scanner.close();
    }
}
