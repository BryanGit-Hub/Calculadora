package calculadora;

public class Calculadora {
    
	//Funcion de suma
    public int sumar(int a, int b) {
        return a + b;
    }
    
    //Funcion de resta
    public int restar(int a, int b) {
        return a - b;
    }

    //Funcion de multiplicacion
    public int multiplicar(int a, int b) {
        return a * b;
    }

    //Funcion de division
    public double dividir(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("No se puede dividir entre cero");
        }
        return (double) a / b;
    }
}