package main;

/**
 * Программа для перевода температуры по Цельсию в температуру по Фаренгейту и обратно.
 */
public class TemperatureConverter {

    public static final double ABSOLUTE_ZERO_CELSIUS = -273.15;
    public static final double BOILING_POINT_CELSIUS = 100.0;

    public static void main(String[] args) {

        boolean isAboveBoiling = true;
        System.out.println("Температура абсолютного нуля по Фаренгейту равна = " + celsiusToFahrenheit(ABSOLUTE_ZERO_CELSIUS));
        System.out.println("Температура закипания воды по Фаренгейту равна = " + celsiusToFahrenheit(BOILING_POINT_CELSIUS));
        System.out.println("Если температура больше " + BOILING_POINT_CELSIUS + " по Цельсию. " +
                "Или большьше " + celsiusToFahrenheit(BOILING_POINT_CELSIUS) + " по  Фаренгейту вывести " + isAboveBoiling);
        System.out.println("Температура человека 98F по Цельсию равна = " + fahrenheitToCelsius(98));
    }

    public static double celsiusToFahrenheit(double celsius) {
        double fahrenheit = 9 * celsius / 5 + 32;
        return fahrenheit;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        double celsius = 5 * (fahrenheit - 32) / 9;
        return celsius;
    }
}
