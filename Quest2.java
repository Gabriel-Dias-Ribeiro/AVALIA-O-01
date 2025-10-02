import java.util.Scanner;

public class Quest2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe a temperatura em Celsius(°C): ");
        double tempCelsius = input.nextDouble();

        double tempFahrenheit = (tempCelsius * 9/5) + 32;
        double tempKelvin = tempCelsius + 273.15;

        System.out.println("Temperatura em Celsius (°C): " + tempCelsius);
        System.out.println("Temperatura em Fahrenheit (°F): " + tempFahrenheit);
        System.out.println("Temperatura em Kelvin (K): " + tempKelvin);
    }
}
