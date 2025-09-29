package app;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("App converting Fahrenheit to Celsius");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Please enter temperature in Fahrenheit: ");

        double fahrenheitGrad = scanner.nextDouble();

        double celsiusResult = convertFahrenheitToCelsius(fahrenheitGrad);

        System.out.printf("Result ist %.2f°C which is equals %.2f°F \n", celsiusResult, fahrenheitGrad);

        scanner.close();
    }

    private static double convertFahrenheitToCelsius(double fahrenheit) {
        return ((fahrenheit - 32) * 5) / 9;
    }
}
