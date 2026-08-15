import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void main(String[] args) {
        int a;
        int b = 0;
        double resultado = 0;
        double resultRaiz;
        String operacion;

        Calculadora calculadora = new Calculadora();
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingrese la operación:");
        System.out.println("SUMA");
        System.out.println("RESTA");
        System.out.println("MULTIPLICACION");
        System.out.println("DIVISION");
        System.out.println("RAIZCUADRADA");

        operacion = entrada.next();

        if (operacion.equals("RAIZCUADRADA"))
        {
            System.out.println("Ingrese valor para calcular la Raiz cuadrada:");
            a = entrada.nextInt();
        } else {
            System.out.print("Ingrese valor A:");
            a = entrada.nextInt();
            System.out.print("Ingrese valor B:");
            b = entrada.nextInt();
        }

        switch (operacion)
        {
            case "SUMA":
                resultado = calculadora.sumar(a,b);
                break;

            case "RESTA":
                resultado = calculadora.restar(a,b);
                break;

            case "MULTIPLICACION":
                resultado = calculadora.multiplicar(a,b);
                break;

            case "DIVISION":
                resultado = calculadora.dividir(a,b);
                break;

            case "RAIZCUADRADA":
                resultado = calculadora.raizCuadrada(a);
                break;

            default:
                System.out.println("No existe esa operación");
                break;
        }

        System.out.println("El resultado es:" + resultado);
    }

}
