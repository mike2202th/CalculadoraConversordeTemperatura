/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadorabasica;

public class CalculadoraBasica {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        double numero1 = 10;
        double numero2 = 5;

        double suma = calculadora.sumar(numero1, numero2);
        System.out.println("Suma: " + suma);


        double resta = calculadora.restar(numero1, numero2);
        System.out.println("Resta: " + resta);
        
        double multiplicacion = calculadora.multiplicar(numero1, numero2);
        System.out.println("Multiplicación: " + multiplicacion);


        double division = calculadora.dividir(numero1, numero2);
        System.out.println("División: " + division);

        double potencia = calculadora.potenciar(numero1, numero2);
        System.out.println("Potencia: " + potencia);


        double raiz = calculadora.radicar(25);
        System.out.println("Raíz cuadrada: " + raiz);


        double fahrenheit = calculadora.celciusFahrenheit(100);
        System.out.println("100 Celsius a Fahrenheit: " + fahrenheit);


        double celsius = calculadora.fahrenheitCelsius(212);
        System.out.println("212 Fahrenheit a Celsius: " + celsius);
    }
}
 
