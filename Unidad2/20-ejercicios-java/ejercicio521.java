import java.util.Scanner;

public class ejercicio521 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int op = 0;
        int hayDatos = 0;

        int huespedes = 0;
        int suma = 0, rechazados = 0, cortas = 0, medias = 0, largas = 0, alertas = 0, minimos = 0;
        int mayor = 0;
        int menor = 31;
        int mayorHuesped = 0, menorHuesped = 0;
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
                huespedes = 0;
                suma = 0;
                rechazados = 0;
                cortas = 0;
                medias = 0;
                largas = 0;
                alertas = 0;
                minimos = 0;
                mayor = 0;
                menor = 31;
                mayorHuesped = 0;
                menorHuesped = 0;
                mayorSuma = 0;
                menorSuma = 0;

                System.out.println("\nIntroduzca la cantidad de huespedes a procesar");
                huespedes = sc.nextInt();

                while (huespedes < 1) {
                    System.out.println("\nError: debe ser mayor a 0");
                    huespedes = sc.nextInt();
                }

                int[][] registro = new int[huespedes][10];

                for (int i = 0; i < huespedes; i++) {

                    int sumaH = 0, rechazadosH = 0, alertasH = 0, minimosH = 0, sobreH = 0;
                    int mayorH = 0;
                    int menorH = 31;
                    System.out.println("\nHuesped " + (i + 1));

                    for (int j = 0; j < 10; j++) {
                        System.out.println("\nIntroduzca la cantidad de noches reservadas para el registro " + (j + 1));
                        int num = sc.nextInt();

                        while (num < 1 || num > 30) {
                            System.out.println("\nError: la cantidad de noches debe estar entre 1 y 30\n");
                            rechazadosH = rechazadosH + 1;
                            num = sc.nextInt();
                        }

                        registro[i][j] = num;

                        if (num <= 3) {
                            System.out.println("Estancia corta\n");
                            cortas = cortas + 1;
                            if (num == 1) {
                                System.out.println("Aviso: es la estancia minima permitida\n");
                                minimosH = minimosH + 1;
                            }
                        }
                        else {
                            if (num <= 10) {
                                System.out.println("Estancia media\n");
                                medias = medias + 1;
                            }
                            else {
                                System.out.println("Estancia larga\n");
                                largas = largas + 1;
                                if (num > 25) {
                                    if (num == 30) {
                                        System.out.println("Alerta: llego al limite maximo en el huesped " + (i + 1) + "\n");
                                    }
                                    else {
                                        System.out.println("Alerta: cerca del limite en el huesped " + (i + 1) + "\n");
                                    }
                                    alertasH = alertasH + 1;
                                }
                            }
                        }

                        sumaH = sumaH + num;
                        if (num > mayorH) {
                            mayorH = num;
                        }
                        if (num < menorH) {
                            menorH = num;
                        }
                    }

                    float promedioH = (float) sumaH / 10;

                    for (int j = 0; j < 10; j++) {
                        if (registro[i][j] > promedioH) {
                            sobreH = sobreH + 1;
                        }
                    }

                    String clasificacionH = "";
                    if (promedioH <= 3) {
                        clasificacionH = "Corta";
                    }
                    else {
                        if (promedioH <= 10) {
                            clasificacionH = "Media";
                        }
                        else {
                            clasificacionH = "Larga";
                        }
                    }

                    String situacion = "";
                    switch (clasificacionH) {
                        case "Corta":
                            situacion = "Estancia breve";
                            break;
                        case "Media":
                            situacion = "Estancia estandar";
                            break;
                        case "Larga":
                            situacion = "Estancia prolongada";
                            break;
                    }

                    System.out.println("\nInforme del huesped " + (i + 1));
                    System.out.println("Noches reservadas totales: " + sumaH);
                    System.out.println("Promedio de noches reservadas: " + promedioH);
                    System.out.println("Mayor: " + mayorH);
                    System.out.println("Menor: " + menorH);
                    System.out.println("Registros de una sola noche: " + minimosH);
                    System.out.println("Registros sobre su promedio: " + sobreH);
                    System.out.println("Rechazados: " + rechazadosH);
                    System.out.println("Alertas: " + alertasH);
                    System.out.println("Clasificacion: " + clasificacionH + " - " + situacion);

                    if (alertasH == 0) {
                        if (rechazadosH == 0) {
                            System.out.println("Reservacion normal\n");
                        }
                        else {
                            System.out.println("Reservacion normal con errores de ingreso\n");
                        }
                    }
                    else {
                        if (alertasH >= 5) {
                            System.out.println("Revision urgente\n");
                        }
                        else {
                            System.out.println("En observacion\n");
                        }
                    }

                    suma = suma + sumaH;
                    rechazados = rechazados + rechazadosH;
                    alertas = alertas + alertasH;
                    minimos = minimos + minimosH;

                    if (mayorH > mayor) {
                        mayor = mayorH;
                    }
                    if (menorH < menor) {
                        menor = menorH;
                    }
                    if (i == 0) {
                        mayorSuma = sumaH;
                        mayorHuesped = i + 1;
                        menorSuma = sumaH;
                        menorHuesped = i + 1;
                    }
                    else {
                        if (sumaH > mayorSuma) {
                            mayorSuma = sumaH;
                            mayorHuesped = i + 1;
                        }
                        if (sumaH < menorSuma) {
                            menorSuma = sumaH;
                            menorHuesped = i + 1;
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
                    int validos = huespedes * 10;
                    int intentos = validos + rechazados;
                    promedio = (float) suma / validos;

                    System.out.println("\nINFORME GENERAL");
                    System.out.println("Noches reservadas totales: " + suma);
                    System.out.println("Promedio general de noches: " + promedio);
                    System.out.println("Mayor: " + mayor);
                    System.out.println("Menor: " + menor);
                    System.out.println("Intentos totales: " + intentos);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Porcentaje de rechazados: " + (rechazados * 100 / intentos));
                    System.out.println("Porcentaje de estancias cortas: " + (cortas * 100 / validos));
                    System.out.println("Porcentaje de estancias medias: " + (medias * 100 / validos));
                    System.out.println("Porcentaje de estancias largas: " + (largas * 100 / validos));
                    System.out.println("Porcentaje de alertas: " + (alertas * 100 / validos));
                    System.out.println("Porcentaje de una sola noche: " + (minimos * 100 / validos));

                    if (promedio <= 3) {
                        clasificacion = "Corta";
                    }
                    else {
                        if (promedio <= 10) {
                            clasificacion = "Media";
                        }
                        else {
                            clasificacion = "Larga";
                        }
                    }

                    switch (clasificacion) {
                        case "Corta":
                            System.out.println("Clasificacion de la estancia: breve");
                            break;
                        case "Media":
                            System.out.println("Clasificacion de la estancia: estandar");
                            break;
                        case "Larga":
                            System.out.println("Clasificacion de la estancia: prolongada");
                            break;
                    }

                    System.out.println("Huesped con mas noches: " + mayorHuesped + " con " + mayorSuma);
                    System.out.println("Huesped con menos noches: " + menorHuesped + " con " + menorSuma);
                    System.out.println("Diferencia: " + (mayorSuma - menorSuma));
                }
            }

        } while (op != 3);

        System.out.println("\nPrograma finalizado");
        sc.close();
    }

}
