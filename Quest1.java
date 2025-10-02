import java.util.Scanner;

public class Quest1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Nota do primeiro mes: ");
        double mes1 = input.nextDouble();

        System.out.print("Nota do segundo mes: ");
        double mes2 = input.nextDouble();

        System.out.print("Nota do terceiro mes: ");
        double mes3 = input.nextDouble();

        System.out.print("Nota do quarto mes: ");
        double mes4 = input.nextDouble();

        double medBimestre1 = (mes1 + mes2) / 2;
        double medBimestre2 = (mes3 + mes4) / 2;
        double medSemestre1 = (medBimestre1 + medBimestre2) / 2;

        System.out.print("Nota do quinto mes: " );
        double mes5 = input.nextDouble();

        System.out.print("Nota do sexto mes: " );
        double mes6 = input.nextDouble();

        System.out.print("Nota do sétimo mes: ");
        double mes7 = input.nextDouble();

        System.out.print("Nota do oitavo mes: " );
        double mes8 = input.nextDouble();

        double medBimestre3 = (mes5 + mes6) / 2;
        double medBimestre4 = (mes7 + mes8) / 2;
        double medSemestre2 = (medBimestre3 + medBimestre4) / 2;

        double medAnual = (medSemestre1 + medSemestre2) / 2;

        System.out.println("Média do primeiro bimestre: " + medBimestre1);
        System.out.println("Média do segundo bimestre: " + medBimestre2);
        System.out.println("Média do primeiro semestre: " + medSemestre1);
        System.out.println("====================================");
        System.out.println("Média do terceiro bimestre: " + medBimestre3);
        System.out.println("Média do quarto bimestre: " + medBimestre4);
        System.out.println("Média do segundo semestre: " + medSemestre2);
        System.out.println("====================================");
        System.out.println("Média Anual: " + medAnual);
    }
}
