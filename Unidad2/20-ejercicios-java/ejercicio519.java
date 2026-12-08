import java.util.Scanner;

public class ejercicio519 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int op = 0;
        int hayDatos = 0;

        int pacientes = 0;
        int suma = 0, rechazados = 0, bajas = 0, medias = 0, altas = 0, alertas = 0, minimos = 0;
        int mayor = 0;
        int menor = 101;
        int mayorPaciente = 0, menorPaciente = 0;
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
                pacientes = 0;
                suma = 0;
                rechazados = 0;
                bajas = 0;
                medias = 0;
                altas = 0;
                alertas = 0;
                minimos = 0;
                mayor = 0;
                menor = 101;
                mayorPaciente = 0;
                menorPaciente = 0;
                mayorSuma = 0;
                menorSuma = 0;

                System.out.println("\nIntroduzca la cantidad de pacientes a procesar");
                pacientes = sc.nextInt();

                while (pacientes < 1) {
                    System.out.println("\nError: debe ser mayor a 0");
                    pacientes = sc.nextInt();
                }

                int[][] registro = new int[pacientes][10];

                for (int i = 0; i < pacientes; i++) {

                    int sumaP = 0, rechazadosP = 0, alertasP = 0, minimosP = 0, sobreP = 0;
                    int mayorP = 0;
                    int menorP = 101;
                    System.out.println("\nPaciente " + (i + 1));

                    for (int j = 0; j < 10; j++) {
                        System.out.println("\nIntroduzca el nivel de prioridad en puntos para el registro " + (j + 1));
                        int num = sc.nextInt();

                        while (num < 1 || num > 100) {
                            System.out.println("\nError: el nivel de prioridad debe estar entre 1 y 100 puntos\n");
                            rechazadosP = rechazadosP + 1;
                            num = sc.nextInt();
                        }

                        registro[i][j] = num;

                        if (num <= 30) {
                            System.out.println("Prioridad baja\n");
                            bajas = bajas + 1;
                            if (num == 1) {
                                System.out.println("Aviso: es la prioridad minima permitida\n");
                                minimosP = minimosP + 1;
                            }
                        }
                        else {
                            if (num <= 70) {
                                System.out.println("Prioridad media\n");
                                medias = medias + 1;
                            }
                            else {
                                System.out.println("Prioridad alta\n");
                                altas = altas + 1;
                                if (num > 90) {
                                    if (num == 100) {
                                        System.out.println("Alerta: prioridad maxima en el paciente " + (i + 1) + "\n");
                                    }
                                    else {
                                        System.out.println("Alerta: prioridad critica en el paciente " + (i + 1) + "\n");
                                    }
                                    alertasP = alertasP + 1;
                                }
                            }
                        }

                        sumaP = sumaP + num;
                        if (num > mayorP) {
                            mayorP = num;
                        }
                        if (num < menorP) {
                            menorP = num;
                        }
                    }

                    float promedioP = (float) sumaP / 10;

                    for (int j = 0; j < 10; j++) {
                        if (registro[i][j] > promedioP) {
                            sobreP = sobreP + 1;
                        }
                    }

                    String clasificacionP = "";
                    if (promedioP <= 30) {
                        clasificacionP = "Baja";
                    }
                    else {
                        if (promedioP <= 70) {
                            clasificacionP = "Media";
                        }
                        else {
                            clasificacionP = "Alta";
                        }
                    }

                    String situacion = "";
                    switch (clasificacionP) {
                        case "Baja":
                            situacion = "Atencion diferida";
                            break;
                        case "Media":
                            situacion = "Atencion programada";
                            break;
                        case "Alta":
                            situacion = "Atencion urgente";
                            break;
                    }

                    System.out.println("\nInforme del paciente " + (i + 1));
                    System.out.println("Prioridad total en puntos: " + sumaP);
                    System.out.println("Prioridad promedio: " + promedioP);
                    System.out.println("Mayor: " + mayorP);
                    System.out.println("Menor: " + menorP);
                    System.out.println("Registros en la prioridad minima: " + minimosP);
                    System.out.println("Registros sobre su promedio: " + sobreP);
                    System.out.println("Rechazados: " + rechazadosP);
                    System.out.println("Alertas: " + alertasP);
                    System.out.println("Clasificacion: " + clasificacionP + " - " + situacion);

                    if (alertasP == 0) {
                        if (rechazadosP == 0) {
                            System.out.println("Atencion normal\n");
                        }
                        else {
                            System.out.println("Atencion normal con errores de ingreso\n");
                        }
                    }
                    else {
                        if (alertasP >= 5) {
                            System.out.println("Atencion inmediata\n");
                        }
                        else {
                            System.out.println("En seguimiento\n");
                        }
                    }

                    suma = suma + sumaP;
                    rechazados = rechazados + rechazadosP;
                    alertas = alertas + alertasP;
                    minimos = minimos + minimosP;

                    if (mayorP > mayor) {
                        mayor = mayorP;
                    }
                    if (menorP < menor) {
                        menor = menorP;
                    }
                    if (i == 0) {
                        mayorSuma = sumaP;
                        mayorPaciente = i + 1;
                        menorSuma = sumaP;
                        menorPaciente = i + 1;
                    }
                    else {
                        if (sumaP > mayorSuma) {
                            mayorSuma = sumaP;
                            mayorPaciente = i + 1;
                        }
                        if (sumaP < menorSuma) {
                            menorSuma = sumaP;
                            menorPaciente = i + 1;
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
                    int validos = pacientes * 10;
                    int intentos = validos + rechazados;
                    promedio = (float) suma / validos;

                    System.out.println("\nINFORME GENERAL");
                    System.out.println("Prioridad total en puntos: " + suma);
                    System.out.println("Promedio general en puntos: " + promedio);
                    System.out.println("Mayor: " + mayor);
                    System.out.println("Menor: " + menor);
                    System.out.println("Intentos totales: " + intentos);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Porcentaje de rechazados: " + (rechazados * 100 / intentos));
                    System.out.println("Porcentaje de prioridad baja: " + (bajas * 100 / validos));
                    System.out.println("Porcentaje de prioridad media: " + (medias * 100 / validos));
                    System.out.println("Porcentaje de prioridad alta: " + (altas * 100 / validos));
                    System.out.println("Porcentaje de alertas: " + (alertas * 100 / validos));
                    System.out.println("Porcentaje en la prioridad minima: " + (minimos * 100 / validos));

                    if (promedio <= 30) {
                        clasificacion = "Baja";
                    }
                    else {
                        if (promedio <= 70) {
                            clasificacion = "Media";
                        }
                        else {
                            clasificacion = "Alta";
                        }
                    }

                    switch (clasificacion) {
                        case "Baja":
                            System.out.println("Clasificacion general: atencion diferida");
                            break;
                        case "Media":
                            System.out.println("Clasificacion general: atencion programada");
                            break;
                        case "Alta":
                            System.out.println("Clasificacion general: atencion urgente");
                            break;
                    }

                    System.out.println("Paciente con mayor prioridad: " + mayorPaciente + " con " + mayorSuma);
                    System.out.println("Paciente con menor prioridad: " + menorPaciente + " con " + menorSuma);
                    System.out.println("Diferencia: " + (mayorSuma - menorSuma));
                }
            }

        } while (op != 3);

        System.out.println("\nPrograma finalizado");
        sc.close();
    }

}
