package app;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("App converting Fahrenheit to Celsius and Celsius to Fahrenheit");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Please enter temperature in Fahrenheit: ");
        double fahrenheitGrad = scanner.nextDouble();

        System.out.print("Please enter temperature in Celsius: ");
        double celsiusGrad = scanner.nextDouble();

        double celsiusResult = convertFahrenheitToCelsius(fahrenheitGrad);
        double fahrenheitResult = convertCelsiusToFahrenheit(celsiusGrad);

        System.out.printf("Result ist %.2f°C which is equals %.2f°F \n", celsiusResult, fahrenheitGrad);
        System.out.printf("Result ist %.2f°F which is equals %.2f°C \n", fahrenheitResult, celsiusGrad);

        scanner.close();
    }

    private static double convertFahrenheitToCelsius(double fahrenheit) {
        return ((fahrenheit - 32) * 5) / 9;
    }

    private static double convertCelsiusToFahrenheit(double celsius) {
        return (celsius * 9) / 5 + 32;
    }
}
