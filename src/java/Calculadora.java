
package modelo;

public class Calculadora {

    public double calcular(double n1, double n2, String operacion) {

        double resultado = 0;

        if (operacion.equals("suma")) {
            resultado = n1 + n2;
        } else if (operacion.equals("resta")) {
            resultado = n1 - n2;
        } else if (operacion.equals("multiplicar")) {
            resultado = n1 * n2;
        } else if (operacion.equals("dividir")) {
            resultado = n1 / n2;
        }

        return resultado;
    }
}

