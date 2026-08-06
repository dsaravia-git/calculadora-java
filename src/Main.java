import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void main(String[] args) {
        int a;
        int b;
        int resultado = 0;
        int operacion;

        Calculadora calculadora = new Calculadora();

        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingrese la operación:");
        System.out.println("1-SUMA");
        System.out.println("2-RESTA");
        System.out.println("3-MULTIPLICACION");
        System.out.println("4-DIVISION");

        operacion = entrada.nextInt();

        System.out.print("Ingrese valor A:");
        a = entrada.nextInt();
        System.out.print("Ingrese valor B:");
        b = entrada.nextInt();

        switch (operacion)
        {
            case 1:
                resultado = calculadora.sumar(a,b);
                break;

            case 2:
                resultado = calculadora.restar(a,b);
                break;

            case 3:
                resultado = calculadora.multiplicar(a,b);
                break;

            case 4:
                resultado = calculadora.dividir(a,b);
                break;

            default:
                System.out.println("No existe esa operación");
                break;
        }

        System.out.println("El resultado es:" + resultado);

        System.out.println("String.valueOf: "+ String.valueOf(45) );

        String persona= "Alfredo Leal";
        System.out.println(persona.substring(8));

    }

}
