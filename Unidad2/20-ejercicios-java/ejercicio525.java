import java.util.Scanner;

public class ejercicio525 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int op = 0;
        int hayDatos = 0;

        int repartidores = 0;
        int suma = 0, rechazados = 0, bajas = 0, medias = 0, altas = 0, destacados = 0, sinEntregas = 0;
        int mayor = 0;
        int menor = 501;
        int mayorRepartidor = 0, menorRepartidor = 0;
        int mayorSuma = 0;
        int menorSuma = 0;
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
                repartidores = 0;
                suma = 0;
                rechazados = 0;
                bajas = 0;
                medias = 0;
                altas = 0;
                destacados = 0;
                sinEntregas = 0;
                mayor = 0;
                menor = 501;
                mayorRepartidor = 0;
                menorRepartidor = 0;
                mayorSuma = 0;
                menorSuma = 0;

                System.out.println("\nIntroduzca la cantidad de repartidores a procesar");
                repartidores = sc.nextInt();

                while (repartidores < 1) {
                    System.out.println("\nError: debe ser mayor a 0");
                    repartidores = sc.nextInt();
                }

                int[][] registro = new int[repartidores][10];

                for (int i = 0; i < repartidores; i++) {

                    int sumaR = 0, rechazadosR = 0, destacadosR = 0, sinEntregasR = 0, sobreR = 0;
                    int mayorR = 0;
                    int menorR = 501;
                    System.out.println("\nRepartidor " + (i + 1));

                    for (int j = 0; j < 10; j++) {
                        System.out.println("\nIntroduzca la cantidad de entregas realizadas en paquetes para el registro " + (j + 1));
                        int num = sc.nextInt();

                        while (num < 0 || num > 500) {
                            System.out.println("\nError: la cantidad debe estar entre 0 y 500 paquetes\n");
                            rechazadosR = rechazadosR + 1;
                            num = sc.nextInt();
                        }

                        registro[i][j] = num;

                        if (num <= 150) {
                            System.out.println("Cantidad baja\n");
                            bajas = bajas + 1;
                            if (num == 0) {
                                System.out.println("Aviso: registro sin entregas\n");
                                sinEntregasR = sinEntregasR + 1;
                            }
                        }
                        else {
                            if (num <= 350) {
                                System.out.println("Cantidad media\n");
                                medias = medias + 1;
                            }
                            else {
                                System.out.println("Cantidad alta\n");
                                altas = altas + 1;
                                if (num > 450) {
                                    if (num == 500) {
                                        System.out.println("Destacado: llego al maximo de entregas el repartidor " + (i + 1) + "\n");
                                    }
                                    else {
                                        System.out.println("Destacado: entregas excelentes del repartidor " + (i + 1) + "\n");
                                    }
                                    destacadosR = destacadosR + 1;
                                }
                            }
                        }

                        sumaR = sumaR + num;
                        if (num > mayorR) {
                            mayorR = num;
                        }
                        if (num < menorR) {
                            menorR = num;
                        }
                    }

                    float promedioR = (float) sumaR / 10;

                    for (int j = 0; j < 10; j++) {
                        if (registro[i][j] > promedioR) {
                            sobreR = sobreR + 1;
                        }
                    }

                    String clasificacionR = "";
                    if (promedioR <= 150) {
                        clasificacionR = "Baja";
                    }
                    else {
                        if (promedioR <= 350) {
                            clasificacionR = "Media";
                        }
                        else {
                            clasificacionR = "Alta";
                        }
                    }

                    String situacion = "";
                    switch (clasificacionR) {
                        case "Baja":
                            situacion = "Cumplimiento bajo";
                            break;
                        case "Media":
                            situacion = "Cumplimiento medio";
                            break;
                        case "Alta":
                            situacion = "Cumplimiento alto";
                            break;
                    }

                    System.out.println("\nInforme del repartidor " + (i + 1));
                    System.out.println("Entregas realizadas en paquetes: " + sumaR);
                    System.out.println("Promedio de entregas realizadas: " + promedioR);
                    System.out.println("Mayor: " + mayorR);
                    System.out.println("Menor: " + menorR);
                    System.out.println("Registros sin entregas: " + sinEntregasR);
                    System.out.println("Registros sobre su promedio: " + sobreR);
                    System.out.println("Rechazados: " + rechazadosR);
                    System.out.println("Registros destacados: " + destacadosR);
                    System.out.println("Clasificacion: " + clasificacionR + " - " + situacion);

                    if (destacadosR == 0) {
                        if (sinEntregasR == 10) {
                            System.out.println("Repartidor sin entregas\n");
                        }
                        else {
                            if (rechazadosR == 0) {
                                System.out.println("Desempeno normal\n");
                            }
                            else {
                                System.out.println("Desempeno normal con errores de ingreso\n");
                            }
                        }
                    }
                    else {
                        if (destacadosR >= 5) {
                            System.out.println("Repartidor sobresaliente\n");
                        }
                        else {
                            System.out.println("Buen desempeno\n");
                        }
                    }

                    suma = suma + sumaR;
                    rechazados = rechazados + rechazadosR;
                    destacados = destacados + destacadosR;
                    sinEntregas = sinEntregas + sinEntregasR;

                    if (mayorR > mayor) {
                        mayor = mayorR;
                    }
                    if (menorR < menor) {
                        menor = menorR;
                    }
                    if (i == 0) {
                        mayorSuma = sumaR;
                        mayorRepartidor = i + 1;
                        menorSuma = sumaR;
                        menorRepartidor = i + 1;
                    }
                    else {
                        if (sumaR > mayorSuma) {
                            mayorSuma = sumaR;
                            mayorRepartidor = i + 1;
                        }
                        if (sumaR < menorSuma) {
                            menorSuma = sumaR;
                            menorRepartidor = i + 1;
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
                    int validos = repartidores * 10;
                    int intentos = validos + rechazados;
                    promedio = (float) suma / validos;

                    System.out.println("\nINFORME GENERAL");
                    System.out.println("Entregas realizadas en paquetes: " + suma);
                    System.out.println("Promedio general de entregas: " + promedio);
                    System.out.println("Mayor: " + mayor);
                    System.out.println("Menor: " + menor);
                    System.out.println("Intentos totales: " + intentos);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Porcentaje de rechazados: " + (rechazados * 100 / intentos));
                    System.out.println("Porcentaje de cantidades bajas: " + (bajas * 100 / validos));
                    System.out.println("Porcentaje de cantidades medias: " + (medias * 100 / validos));
                    System.out.println("Porcentaje de cantidades altas: " + (altas * 100 / validos));
                    System.out.println("Porcentaje de registros destacados: " + (destacados * 100 / validos));
                    System.out.println("Porcentaje sin entregas: " + (sinEntregas * 100 / validos));

                    if (promedio <= 150) {
                        clasificacion = "Baja";
                    }
                    else {
                        if (promedio <= 350) {
                            clasificacion = "Media";
                        }
                        else {
                            clasificacion = "Alta";
                        }
                    }

                    switch (clasificacion) {
                        case "Baja":
                            System.out.println("Clasificacion general: cumplimiento bajo");
                            break;
                        case "Media":
                            System.out.println("Clasificacion general: cumplimiento medio");
                            break;
                        case "Alta":
                            System.out.println("Clasificacion general: cumplimiento alto");
                            break;
                    }

                    System.out.println("Repartidor con mas entregas: " + mayorRepartidor + " con " + mayorSuma);
                    System.out.println("Repartidor con menos entregas: " + menorRepartidor + " con " + menorSuma);
                    System.out.println("Diferencia: " + (mayorSuma - menorSuma));
                }
            }

        } while (op != 3);

        System.out.println("\nPrograma finalizado");
        sc.close();
    }

}
