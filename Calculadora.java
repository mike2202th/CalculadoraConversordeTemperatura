/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculadorabasica;

public class Calculadora {
    
    public double sumar (double valor1, double valor2){
    return valor1 + valor2;}
    
    public double restar (double valor1, double valor2){
    return valor1 - valor2;}
    
    public double multiplicar (double valor1, double valor2){
    return valor1 * valor2;}
    
    public double dividir (double valor1, double valor2){
    return valor1 / valor2;
    }
    
    public double potenciar (double valor1, double valor2){
        return Math.pow(valor1, valor2);
    }
    public double radicar (double valor1){
        return  Math.sqrt(valor1);
    }
    public double celciusFahrenheit (double temperatura){
        double cel = (temperatura - 32) * (5/9);
        return cel;
    }
    public double fahrenheitCelsius (double temperatura){
        double fah = (temperatura * 9/5) + 32 ;
        return fah;
    }
}
