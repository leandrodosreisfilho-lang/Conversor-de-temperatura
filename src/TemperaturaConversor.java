import java.util.Scanner;

public class TemperaturaConversor {

    double celsius;
    double fahrenheit;
    double kelvin;

    public void coletarTemperaturaEmCelsius(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("----------------------");

        System.out.print("Temperatura em celsius:");
        celsius = leitor.nextDouble();

        System.out.println("-----------------------");

        converterCelsiusParaFahrenheitKelvin();

    }

    public void converterCelsiusParaFahrenheitKelvin(){

        fahrenheit = (celsius * 1.8) + 32;
        kelvin = celsius + 273.15;

        exibirResultadoDeConversao();
    }

    public void exibirResultadoDeConversao(){

        System.out.println(celsius + "Cº equivalem a: ");
        System.out.println(fahrenheit+ "Fº (Fahrenheit)");
        System.out.println(kelvin + "Kº (Kelvin)");
        System.out.println("------------------");
    }
}
