import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); //Creo el Scanner
        int a;
        int b;
        int opcion;

        Calculadora calculadora = new Calculadora();

        do {
            mostrarMenu();
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Esta es la opcion suma");
                    a = pedirNumero(sc, "Ingrese el primer número: ");
                    b = pedirNumero(sc, "Ingrese el segundo número: ");
                    System.out.println("Resultado: " + calculadora.sumar(a, b));
                    break;
                case 2:
                    System.out.println("Esta es la opcion resta");

                    a = pedirNumero(sc, "Ingrese el primer número: ");
                    b = pedirNumero(sc, "Ingrese el segundo número: ");
                    System.out.println("Resultado: " + calculadora.restar(a, b));
                    break;
                case 3:
                    System.out.println("Esta es la opcion multiplicar");

                    a = pedirNumero(sc, "Ingrese el primer número: ");
                    b = pedirNumero(sc, "Ingrese el segundo número: ");
                    System.out.println("Resultado: " + calculadora.multiplicar(a, b));
                    break;
                case 4:
                    System.out.println("Esta es la opcion dividir");

                    double c = pedirNumeroDecimal(sc, "Ingrese el primer número: ");
                    double d = pedirNumeroDecimal(sc, "Ingrese el segundo número: ");
                    if(d==0){
                        System.out.println("No se puede dividir por cero");
                    }else {
                        System.out.println("Resultado: " + calculadora.dividir(c, d));
                    }
                    break;
                case 5:
                    System.out.println("Esta es la opcion salir");

                    break;

                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }

        }while(opcion != 5) ;
        sc.close(); //Cierro el Scanner
    }

    public static int pedirNumero(Scanner sc, String mensaje){
        System.out.println(mensaje);
        return sc.nextInt();
    }
    public static double pedirNumeroDecimal(Scanner sc, String mensaje){
        System.out.println(mensaje);
        return sc.nextDouble();
    }
    public static void mostrarMenu(){
        System.out.println("==CALCULADORA==");
        System.out.println("1) Sumar");
        System.out.println("2) Restar");
        System.out.println("3) Multiplicar");
        System.out.println("4) Dividir");
        System.out.println("5) Salir");
        System.out.println();
        System.out.println("Seleccione una opción: ");
    }
}