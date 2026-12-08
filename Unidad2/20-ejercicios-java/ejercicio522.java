import java.util.Scanner;

public class ejercicio522 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int op = 0;
        int hayDatos = 0;

        int trabajadores = 0;
        int suma = 0, rechazados = 0, bajas = 0, normales = 0, altas = 0, alertas = 0, ausencias = 0;
        int mayor = 0;
        int menor = 241;
        int mayorTrabajador = 0, menorTrabajador = 0;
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
                trabajadores = 0;
                suma = 0;
                rechazados = 0;
                bajas = 0;
                normales = 0;
                altas = 0;
                alertas = 0;
                ausencias = 0;
                mayor = 0;
                menor = 241;
                mayorTrabajador = 0;
                menorTrabajador = 0;
                mayorSuma = 0;
                menorSuma = 0;

                System.out.println("\nIntroduzca la cantidad de trabajadores a procesar");
                trabajadores = sc.nextInt();

                while (trabajadores < 1) {
                    System.out.println("\nError: debe ser mayor a 0");
                    trabajadores = sc.nextInt();
                }

                int[][] registro = new int[trabajadores][10];

                for (int i = 0; i < trabajadores; i++) {

                    int sumaT = 0, rechazadosT = 0, alertasT = 0, ausenciasT = 0, sobreT = 0;
                    int mayorT = 0;
                    int menorT = 241;
                    System.out.println("\nTrabajador " + (i + 1));

                    for (int j = 0; j < 10; j++) {
                        System.out.println("\nIntroduzca las horas trabajadas para el registro " + (j + 1));
                        int num = sc.nextInt();

                        while (num < 0 || num > 240) {
                            System.out.println("\nError: las horas deben estar entre 0 y 240\n");
                            rechazadosT = rechazadosT + 1;
                            num = sc.nextInt();
                        }

                        registro[i][j] = num;

                        if (num <= 80) {
                            System.out.println("Jornada baja\n");
                            bajas = bajas + 1;
                            if (num == 0) {
                                System.out.println("Aviso: registro sin horas trabajadas\n");
                                ausenciasT = ausenciasT + 1;
                            }
                        }
                        else {
                            if (num <= 160) {
                                System.out.println("Jornada normal\n");
                                normales = normales + 1;
                            }
                            else {
                                System.out.println("Jornada alta\n");
                                altas = altas + 1;
                                if (num > 200) {
                                    if (num == 240) {
                                        System.out.println("Alerta: llego al limite maximo en el trabajador " + (i + 1) + "\n");
                                    }
                                    else {
                                        System.out.println("Alerta: exceso de horas en el trabajador " + (i + 1) + "\n");
                                    }
                                    alertasT = alertasT + 1;
                                }
                            }
                        }

                        sumaT = sumaT + num;
                        if (num > mayorT) {
                            mayorT = num;
                        }
                        if (num < menorT) {
                            menorT = num;
                        }
                    }

                    float promedioT = (float) sumaT / 10;

                    for (int j = 0; j < 10; j++) {
                        if (registro[i][j] > promedioT) {
                            sobreT = sobreT + 1;
                        }
                    }

                    String clasificacionT = "";
                    if (promedioT <= 80) {
                        clasificacionT = "Baja";
                    }
                    else {
                        if (promedioT <= 160) {
                            clasificacionT = "Normal";
                        }
                        else {
                            clasificacionT = "Alta";
                        }
                    }

                    String situacion = "";
                    switch (clasificacionT) {
                        case "Baja":
                            situacion = "Jornada incompleta";
                            break;
                        case "Normal":
                            situacion = "Jornada normal";
                            break;
                        case "Alta":
                            situacion = "Horas extra";
                            break;
                    }

                    System.out.println("\nInforme del trabajador " + (i + 1));
                    System.out.println("Horas trabajadas totales: " + sumaT);
                    System.out.println("Horas trabajadas promedio: " + promedioT);
                    System.out.println("Mayor: " + mayorT);
                    System.out.println("Menor: " + menorT);
                    System.out.println("Registros sin horas: " + ausenciasT);
                    System.out.println("Registros sobre su promedio: " + sobreT);
                    System.out.println("Rechazados: " + rechazadosT);
                    System.out.println("Alertas: " + alertasT);
                    System.out.println("Clasificacion: " + clasificacionT + " - " + situacion);

                    if (alertasT == 0) {
                        if (ausenciasT == 10) {
                            System.out.println("Trabajador sin asistencia\n");
                        }
                        else {
                            if (rechazadosT == 0) {
                                System.out.println("Asistencia normal\n");
                            }
                            else {
                                System.out.println("Asistencia normal con errores de ingreso\n");
                            }
                        }
                    }
                    else {
                        if (alertasT >= 5) {
                            System.out.println("Revision urgente\n");
                        }
                        else {
                            System.out.println("En observacion\n");
                        }
                    }

                    suma = suma + sumaT;
                    rechazados = rechazados + rechazadosT;
                    alertas = alertas + alertasT;
                    ausencias = ausencias + ausenciasT;

                    if (mayorT > mayor) {
                        mayor = mayorT;
                    }
                    if (menorT < menor) {
                        menor = menorT;
                    }
                    if (i == 0) {
                        mayorSuma = sumaT;
                        mayorTrabajador = i + 1;
                        menorSuma = sumaT;
                        menorTrabajador = i + 1;
                    }
                    else {
                        if (sumaT > mayorSuma) {
                            mayorSuma = sumaT;
                            mayorTrabajador = i + 1;
                        }
                        if (sumaT < menorSuma) {
                            menorSuma = sumaT;
                            menorTrabajador = i + 1;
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
                    int validos = trabajadores * 10;
                    int intentos = validos + rechazados;
                    promedio = (float) suma / validos;

                    System.out.println("\nINFORME GENERAL");
                    System.out.println("Horas trabajadas totales: " + suma);
                    System.out.println("Promedio general en horas: " + promedio);
                    System.out.println("Mayor: " + mayor);
                    System.out.println("Menor: " + menor);
                    System.out.println("Intentos totales: " + intentos);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Porcentaje de rechazados: " + (rechazados * 100 / intentos));
                    System.out.println("Porcentaje de jornadas bajas: " + (bajas * 100 / validos));
                    System.out.println("Porcentaje de jornadas normales: " + (normales * 100 / validos));
                    System.out.println("Porcentaje de jornadas altas: " + (altas * 100 / validos));
                    System.out.println("Porcentaje de alertas: " + (alertas * 100 / validos));
                    System.out.println("Porcentaje sin horas: " + (ausencias * 100 / validos));

                    if (promedio <= 80) {
                        clasificacion = "Baja";
                    }
                    else {
                        if (promedio <= 160) {
                            clasificacion = "Normal";
                        }
                        else {
                            clasificacion = "Alta";
                        }
                    }

                    switch (clasificacion) {
                        case "Baja":
                            System.out.println("Clasificacion general: jornada incompleta");
                            break;
                        case "Normal":
                            System.out.println("Clasificacion general: jornada normal");
                            break;
                        case "Alta":
                            System.out.println("Clasificacion general: horas extra");
                            break;
                    }

                    System.out.println("Trabajador con mas horas: " + mayorTrabajador + " con " + mayorSuma);
                    System.out.println("Trabajador con menos horas: " + menorTrabajador + " con " + menorSuma);
                    System.out.println("Diferencia: " + (mayorSuma - menorSuma));
                }
            }

        } while (op != 3);

        System.out.println("\nPrograma finalizado");
        sc.close();
    }

}
