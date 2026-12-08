import java.util.Scanner;

public class ejercicio517 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int op = 0;
        int hayDatos = 0;

        int lectores = 0;
        int suma = 0, rechazados = 0, bajas = 0, medias = 0, altas = 0, alertas = 0, sinPrestamos = 0;
        int mayor = 0;
        int menor = 31;
        int mejorLector = 0, peorLector = 0;
        int mejorSuma = 0;
        int peorSuma = 301;
        float promedio = 0;
        String clasificacion = "";

        do {

            System.out.println("\n1. Nueva ejecucion");
            System.out.println("2. Consultar resultados");
            System.out.println("3. Salir\n");
            op = sc.nextInt();

            while (op < 1 || op > 3) {
                System.out.println("Error: ingrese 1, 2 o 3");
                op = sc.nextInt();
            }

            if (op == 1) {
                lectores = 0;
                suma = 0;
                rechazados = 0;
                bajas = 0;
                medias = 0;
                altas = 0;
                alertas = 0;
                sinPrestamos = 0;
                mayor = 0;
                menor = 31;
                mejorLector = 0;
                peorLector = 0;
                mejorSuma = 0;
                peorSuma = 301;

                System.out.println("\nIntroduzca la cantidad de lectores a procesar");
                lectores = sc.nextInt();

                while (lectores < 1) {
                    System.out.println("\nError: debe ser mayor a 0");
                    lectores = sc.nextInt();
                }

                int[][] registro = new int[lectores][10];

                for (int i = 0; i < lectores; i++) {

                    int sumaL = 0, rechazadosL = 0, alertasL = 0, sinPrestamosL = 0;
                    int mayorL = 0;
                    int menorL = 31;
                    System.out.println("\nLector " + (i + 1));

                    for (int j = 0; j < 10; j++) {
                        System.out.println("\nIntroduzca el total de libros prestados para el registro " + (j + 1));
                        int num = sc.nextInt();

                        while (num < 0 || num > 30) {
                            System.out.println("\nError: los libros prestados deben estar entre 0 y 30\n");
                            rechazadosL = rechazadosL + 1;
                            num = sc.nextInt();
                        }

                        registro[i][j] = num;

                        if (num <= 5) {
                            System.out.println("Cantidad baja\n");
                            bajas = bajas + 1;
                            if (num == 0) {
                                System.out.println("Aviso: no hubo prestamos en este registro\n");
                                sinPrestamosL = sinPrestamosL + 1;
                            }
                        }
                        else {
                            if (num <= 15) {
                                System.out.println("Cantidad media\n");
                                medias = medias + 1;
                            }
                            else {
                                System.out.println("Cantidad alta\n");
                                altas = altas + 1;
                                if (num > 25) {
                                    if (num == 30) {
                                        System.out.println("Alerta: llego al limite maximo en el lector " + (i + 1) + "\n");
                                    }
                                    else {
                                        System.out.println("Alerta: cerca del limite en el lector " + (i + 1) + "\n");
                                    }
                                    alertasL = alertasL + 1;
                                }
                            }
                        }

                        sumaL = sumaL + num;
                        if (num > mayorL) {
                            mayorL = num;
                        }
                        if (num < menorL) {
                            menorL = num;
                        }
                    }

                    float promedioL = (float) sumaL / 10;

                    String clasificacionL = "";
                    if (promedioL <= 5) {
                        clasificacionL = "Baja";
                    }
                    else {
                        if (promedioL <= 15) {
                            clasificacionL = "Media";
                        }
                        else {
                            clasificacionL = "Alta";
                        }
                    }

                    String situacion = "";
                    switch (clasificacionL) {
                        case "Baja":
                            situacion = "Uso ocasional";
                            break;
                        case "Media":
                            situacion = "Uso regular";
                            break;
                        case "Alta":
                            situacion = "Uso intensivo";
                            break;
                    }

                    System.out.println("\nInforme del lector " + (i + 1));
                    System.out.println("Total de libros prestados: " + sumaL);
                    System.out.println("Promedio: " + promedioL);
                    System.out.println("Mayor: " + mayorL);
                    System.out.println("Menor: " + menorL);
                    System.out.println("Registros sin prestamos: " + sinPrestamosL);
                    System.out.println("Rechazados: " + rechazadosL);
                    System.out.println("Alertas: " + alertasL);
                    System.out.println("Clasificacion: " + clasificacionL + " - " + situacion);

                    if (alertasL == 0) {
                        if (sinPrestamosL == 10) {
                            System.out.println("Lector inactivo\n");
                        }
                        else {
                            System.out.println("Operacion normal\n");
                        }
                    }
                    else {
                        if (alertasL >= 5) {
                            System.out.println("Revision urgente\n");
                        }
                        else {
                            System.out.println("En observacion\n");
                        }
                    }

                    suma = suma + sumaL;
                    rechazados = rechazados + rechazadosL;
                    alertas = alertas + alertasL;
                    sinPrestamos = sinPrestamos + sinPrestamosL;

                    if (mayorL > mayor) {
                        mayor = mayorL;
                    }
                    if (menorL < menor) {
                        menor = menorL;
                    }
                    if (i == 0) {
                        mejorSuma = sumaL;
                        mejorLector = i + 1;
                        peorSuma = sumaL;
                        peorLector = i + 1;
                    }
                    else {
                        if (sumaL > mejorSuma) {
                            mejorSuma = sumaL;
                            mejorLector = i + 1;
                        }
                        if (sumaL < peorSuma) {
                            peorSuma = sumaL;
                            peorLector = i + 1;
                        }
                    }
                }

                hayDatos = 1;
            }

            if (op != 3) {
                if (hayDatos == 0) {
                    System.out.println("\nTodavia no hay resultados\n");
                }
                else {
                    int validos = lectores * 10;
                    int intentos = validos + rechazados;
                    promedio = (float) suma / validos;

                    System.out.println("\nINFORME GENERAL");
                    System.out.println("Total de libros prestados: " + suma);
                    System.out.println("Promedio general: " + promedio);
                    System.out.println("Mayor: " + mayor);
                    System.out.println("Menor: " + menor);
                    System.out.println("Intentos totales: " + intentos);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Porcentaje de rechazados: " + (rechazados * 100 / intentos));
                    System.out.println("Porcentaje de bajas: " + (bajas * 100 / validos));
                    System.out.println("Porcentaje de medias: " + (medias * 100 / validos));
                    System.out.println("Porcentaje de altas: " + (altas * 100 / validos));
                    System.out.println("Porcentaje de alertas: " + (alertas * 100 / validos));
                    System.out.println("Porcentaje sin prestamos: " + (sinPrestamos * 100 / validos));

                    if (promedio <= 5) {
                        clasificacion = "Baja";
                    }
                    else {
                        if (promedio <= 15) {
                            clasificacion = "Media";
                        }
                        else {
                            clasificacion = "Alta";
                        }
                    }

                    switch (clasificacion) {
                        case "Baja":
                            System.out.println("Clasificacion general: uso ocasional");
                            break;
                        case "Media":
                            System.out.println("Clasificacion general: uso regular");
                            break;
                        case "Alta":
                            System.out.println("Clasificacion general: uso intensivo");
                            break;
                    }

                    System.out.println("Lector con mas libros: " + mejorLector + " con " + mejorSuma);
                    System.out.println("Lector con menos libros: " + peorLector + " con " + peorSuma);
                    System.out.println("Diferencia: " + (mejorSuma - peorSuma));
                }
            }

        } while (op != 3);

        System.out.println("\nPrograma finalizado");
        sc.close();
    }

}
