package tareas8;

import java.util.Scanner;

public class Tareas8 {

    public static void main(String[] args) {

        Scanner lector = new Scanner(System.in);

        System.out.println("******BIENVENIDO A MI PROGRAMA DE FORMULAS UMG******\n\n");

        int resultado;
        String pregunta;
        do {
            System.out.println("INGRESE UNA OPCION :\n");
            System.out.println("-_-_-_1. CALCULADORA MATEMATICA-_-_-_");
            System.out.println("-_-_-_2. MES ANUAL-_-_-_");
            System.out.println("-_-_-_3. CALCULAR DESCUENTO DE UN PRODUCTO-_-_-_");
            System.out.println("-_-_-_4. CACLCULADORA DE GEOOMETRIA-_-_-_");
            System.out.println("-_-_-_5. SALIR-_-_-_");
            resultado = lector.nextInt();

            switch (resultado) {
                case 1: {
                    Calculadora();
                }
                break;
                case 2: {
                    MesesAño();
                }
                break;
                case 3: {
                    DescuentoDeUnProducto();
                }
                break;
                case 4: {
                    FigurasGeometricas();
                }
                break;
                case 5: {
                    System.exit(0);
                }
                break;
                default:
                    System.out.println("LO SENTIMOS ESA OPSCOION NO LA TENEMOS EN EL MENU );");
            }
            System.out.println("DESEA CONTINUAL EN NUESTRO MENU (SI/NO)");
            pregunta = lector.next().toUpperCase();
        } while (pregunta.equals("SI"));
    }

    public static void Calculadora() {
        int resultadoCalculadora;
        String pregunta;
        Scanner lector = new Scanner(System.in);
        do {

            System.out.println("Que deseas calcular hoy !!(:\n");
            System.out.println("1.Suma");
            System.out.println("2.Resta");
            System.out.println("3.Multiplicacion");
            System.out.println("4.Divicion");
            System.out.println("5.Potencia");
            System.out.println("Regresar al menu principal");
            resultadoCalculadora = lector.nextInt();
            switch (resultadoCalculadora) {
                case 1:
                    suma();

                    break;
                case 2:
                    resta();

                    break;
                case 3:
                    multiplicacion();

                    break;
                case 4:
                    divicion();

                    break;
                case 5:
                    potencia();
                    break;

                default:
                    System.out.println("Opsion no valida );");
                    break;
            }
            if (resultadoCalculadora != 6) {
                System.out.println("¿Desea continuar en la calculadora? (SI/NO)");
                pregunta = lector.next().toUpperCase();
            } else {
                pregunta = "NO";
            }

        } while (pregunta.equals("SI"));
    }

    public static void suma() {
        int num1, num2, suma;
        String pregunta;
        Scanner lectura = new Scanner(System.in);
        do {

            System.out.println("Ingrese el primer numero");
            num1 = lectura.nextInt();
            System.out.println("Ingrese el segundo numero");
            num2 = lectura.nextInt();
            suma = num1 + num2;
            System.out.println("El resultado dela suma es :" + suma);
            System.out.println("Dsea segir sumano");
            pregunta = lectura.next().toUpperCase();
        } while (pregunta.equals("SI"));
    }

    public static void resta() {
        int num1, num2, resta;
        String pregunta;
        Scanner lectura = new Scanner(System.in);

        do {
            System.out.println("Ingrese el primer numero");
            num1 = lectura.nextInt();
            System.out.println("Ingrese el segundo numero");
            num2 = lectura.nextInt();
            resta = num1 - num2;
            System.out.println("El resultado dela resta es :" + resta);
            System.out.println("Deseas seguir resytando");

            pregunta = lectura.next().toUpperCase();
        } while (pregunta.equals("SI"));
    }

    public static void multiplicacion() {
        int num1, num2, multi;
        String pregunta;
        Scanner lectura = new Scanner(System.in);

        do {
            System.out.println("Ingrese el primer numero");
            num1 = lectura.nextInt();
            System.out.println("Ingrese el segundo numero");
            num2 = lectura.nextInt();
            multi = num1 * num2;
            System.out.println("El resultado dela multiplicacion es :" + multi);
            System.out.println("Deseas seguir multiplicando");
            pregunta = lectura.next().toUpperCase();
        } while (pregunta.equals("SI"));
    }

    public static void divicion() {
        int num1, num2, divi;
        String pregunta;
        Scanner lectura = new Scanner(System.in);

        do {
            System.out.println("Ingrese el primer numero");
            num1 = lectura.nextInt();
            System.out.println("Ingrese el segundo numero");
            num2 = lectura.nextInt();

            if (num2 == 0) {
                System.out.println("Erro en divicion");

            } else {
                divi = num1 / num2;
                System.out.println("EL resultado de la divicion es: " + divi);
            }
            System.out.println("Deseas seguir dividiendo");
            pregunta = lectura.next().toUpperCase();
        } while (pregunta.equals("SI"));
    }

    public static void potencia() {
        int num1, num2;
        String pregunta;
        double potencia;

        Scanner lectura = new Scanner(System.in);

        do {
            System.out.println("Ingrese el primer numero");
            num1 = lectura.nextInt();
            System.out.println("Ingrese lo elevado");
            num2 = lectura.nextInt();
            potencia = Math.pow(num1, num2);
            System.out.println("El resultado dela potencia es :" + potencia);
            pregunta = lectura.next().toUpperCase();
        } while (pregunta.equals("SI"));

    }

    public static void MesesAño() {
        Scanner lector = new Scanner(System.in);
        int mes, anio;
        String continuar;

        do {
            System.out.println("Ingrese el numero del mes (1-12): ");
            mes = lector.nextInt();
            System.out.println("Ingrese el año: ");
            anio = lector.nextInt();

            String nombreMes = "";
            int dias = 0;

            switch (mes) {
                case 1:
                    nombreMes = "Enero";
                    dias = 31;
                    break;
                case 2:
                    nombreMes = "Febrero";
                    dias = 28;
                    break;
                case 3:
                    nombreMes = "Marzo";
                    dias = 31;
                    break;
                case 4:
                    nombreMes = "Abril";
                    dias = 30;
                    break;
                case 5:
                    nombreMes = "Mayo";
                    dias = 31;
                    break;
                case 6:
                    nombreMes = "Junio";
                    dias = 30;
                    break;
                case 7:
                    nombreMes = "Julio";
                    dias = 31;
                    break;
                case 8:
                    nombreMes = "Agosto";
                    dias = 31;
                    break;
                case 9:
                    nombreMes = "Septiembre";
                    dias = 30;
                    break;
                case 10:
                    nombreMes = "Octubre";
                    dias = 31;
                    break;
                case 11:
                    nombreMes = "Noviembre";
                    dias = 30;
                    break;
                case 12:
                    nombreMes = "Diciembre";
                    dias = 31;
                    break;
                default:
                    System.out.println("Mes no encontrada");
                    break;
            }

            if (mes >= 1 && mes <= 12) {
                System.out.println(nombreMes + " del año " + anio + " tiene " + dias + " daas.");
            }

            System.out.println("Desea consultar otro mes (SI/NO)");
            continuar = lector.next().toUpperCase();

        } while (continuar.equals("SI"));

        System.out.println("Regresando al menú principal...\n");
    }

    public static void DescuentoDeUnProducto() {
        Scanner lector = new Scanner(System.in);

        double monto, descuento, precioFinal;
        String continuar;

        do {
            System.out.println("Ingrese el monto de la compra: ");
            monto = lector.nextDouble();

            if (monto < 500) {
                descuento = 0;
            } else if (monto <= 1000) {
                descuento = monto * 0.05;
            } else if (monto <= 7000) {
                descuento = monto * 0.11;
            } else if (monto <= 15000) {
                descuento = monto * 0.18;
            } else {
                descuento = monto * 0.25;
            }

            precioFinal = monto - descuento;
            System.out.println("El descuento aplicado es: " + descuento);
            System.out.println("El precio final es: " + precioFinal);

            System.out.println(" Desea calcular otro descuento (SI/NO)");
            continuar = lector.next().toUpperCase();
        } while (continuar.equals("SI"));

        System.out.println("Regresando al menu principal...\n");
    }

    public static void FigurasGeometricas() {
        Scanner lector = new Scanner(System.in);

        String figura, continuar;
        double lado, base, altura, area, perimetro;

        do {
            System.out.println("Ingrese la figura geomotrica (CUADRADO, RECTANGULO, TRIANGULO): ");
            figura = lector.next().toUpperCase();

            switch (figura) {
                case "CUADRADO":
                    System.out.print("Ingrese el lado: ");
                    lado = lector.nextDouble();
                    area = lado * lado;
                    perimetro = 4 * lado;

                    System.out.println("area del cuadrado: " + area);
                    System.out.println("Perimetro del cuadrado: " + perimetro);
                    break;

                case "RECTANGULO":
                    System.out.print("Ingrese la base: ");
                    base = lector.nextDouble();
                    System.out.print("Ingrese la altura: ");
                    altura = lector.nextDouble();

                    area = base * altura;
                    perimetro = 2 * (base + altura);

                    System.out.println("area del rectángulo: " + area);
                    System.out.println("Perimetro del rectángulo: " + perimetro);
                    break;

                case "TRIANGULO":
                    System.out.print("Ingrese la base: ");
                    base = lector.nextDouble();
                    System.out.print("Ingrese la altura: ");
                    altura = lector.nextDouble();

                    area = (base * altura) / 2;

                    System.out.println("area del triangulo: " + area);
                    break;

                default:
                    System.out.println("la figura no esta en la lista definida ;(");
            }

            System.out.println("Desea calcular otra figura (SI/NO)");
            continuar = lector.next().toUpperCase();
        } while (continuar.equals("SI"));

        System.out.println("Regresando al menu principal \n");

    }

}
