import java.util.Scanner;

public class ejercicio518 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int op = 0;
        int hayDatos = 0;

        int medidores = 0;
        int suma = 0, rechazados = 0, bajos = 0, medios = 0, altos = 0, alertas = 0, minimos = 0;
        int mayor = 0;
        int menor = 1001;
        int mayorMedidor = 0, menorMedidor = 0;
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
                medidores = 0;
                suma = 0;
                rechazados = 0;
                bajos = 0;
                medios = 0;
                altos = 0;
                alertas = 0;
                minimos = 0;
                mayor = 0;
                menor = 1001;
                mayorMedidor = 0;
                menorMedidor = 0;
                mayorSuma = 0;
                menorSuma = 0;

                System.out.println("\nIntroduzca la cantidad de medidores a procesar");
                medidores = sc.nextInt();

                while (medidores < 1) {
                    System.out.println("\nError: debe ser mayor a 0");
                    medidores = sc.nextInt();
                }

                int[][] registro = new int[medidores][10];

                for (int i = 0; i < medidores; i++) {

                    int sumaM = 0, rechazadosM = 0, alertasM = 0, minimosM = 0;
                    int mayorM = 0;
                    int menorM = 1001;
                    System.out.println("\nMedidor " + (i + 1));

                    for (int j = 0; j < 10; j++) {
                        System.out.println("\nIntroduzca el consumo electrico en kWh para el registro " + (j + 1));
                        int num = sc.nextInt();

                        while (num < 1 || num > 1000) {
                            System.out.println("\nError: el consumo debe estar entre 1 y 1000 kWh\n");
                            rechazadosM = rechazadosM + 1;
                            num = sc.nextInt();
                        }

                        registro[i][j] = num;

                        if (num <= 200) {
                            System.out.println("Consumo bajo\n");
                            bajos = bajos + 1;
                            if (num == 1) {
                                System.out.println("Aviso: es el consumo minimo permitido\n");
                                minimosM = minimosM + 1;
                            }
                        }
                        else {
                            if (num <= 600) {
                                System.out.println("Consumo medio\n");
                                medios = medios + 1;
                            }
                            else {
                                System.out.println("Consumo alto\n");
                                altos = altos + 1;
                                if (num > 800) {
                                    if (num == 1000) {
                                        System.out.println("Alerta: llego al limite maximo en el medidor " + (i + 1) + "\n");
                                    }
                                    else {
                                        System.out.println("Alerta: cerca del limite en el medidor " + (i + 1) + "\n");
                                    }
                                    alertasM = alertasM + 1;
                                }
                            }
                        }

                        sumaM = sumaM + num;
                        if (num > mayorM) {
                            mayorM = num;
                        }
                        if (num < menorM) {
                            menorM = num;
                        }
                    }

                    float promedioM = (float) sumaM / 10;

                    String clasificacionM = "";
                    if (promedioM <= 200) {
                        clasificacionM = "Bajo";
                    }
                    else {
                        if (promedioM <= 600) {
                            clasificacionM = "Medio";
                        }
                        else {
                            clasificacionM = "Alto";
                        }
                    }

                    String situacion = "";
                    switch (clasificacionM) {
                        case "Bajo":
                            situacion = "Consumo bajo";
                            break;
                        case "Medio":
                            situacion = "Consumo moderado";
                            break;
                        case "Alto":
                            situacion = "Consumo elevado";
                            break;
                    }

                    System.out.println("\nInforme del medidor " + (i + 1));
                    System.out.println("Consumo total en kWh: " + sumaM);
                    System.out.println("Consumo promedio: " + promedioM);
                    System.out.println("Mayor: " + mayorM);
                    System.out.println("Menor: " + menorM);
                    System.out.println("Registros en el minimo: " + minimosM);
                    System.out.println("Rechazados: " + rechazadosM);
                    System.out.println("Alertas: " + alertasM);
                    System.out.println("Clasificacion: " + clasificacionM + " - " + situacion);

                    if (alertasM == 0) {
                        if (rechazadosM == 0) {
                            System.out.println("Operacion normal\n");
                        }
                        else {
                            System.out.println("Operacion normal con errores de ingreso\n");
                        }
                    }
                    else {
                        if (alertasM >= 5) {
                            System.out.println("Revision urgente\n");
                        }
                        else {
                            System.out.println("En observacion\n");
                        }
                    }

                    suma = suma + sumaM;
                    rechazados = rechazados + rechazadosM;
                    alertas = alertas + alertasM;
                    minimos = minimos + minimosM;

                    if (mayorM > mayor) {
                        mayor = mayorM;
                    }
                    if (menorM < menor) {
                        menor = menorM;
                    }
                    if (i == 0) {
                        mayorSuma = sumaM;
                        mayorMedidor = i + 1;
                        menorSuma = sumaM;
                        menorMedidor = i + 1;
                    }
                    else {
                        if (sumaM > mayorSuma) {
                            mayorSuma = sumaM;
                            mayorMedidor = i + 1;
                        }
                        if (sumaM < menorSuma) {
                            menorSuma = sumaM;
                            menorMedidor = i + 1;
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
                    int validos = medidores * 10;
                    int intentos = validos + rechazados;
                    promedio = (float) suma / validos;

                    System.out.println("\nINFORME GENERAL");
                    System.out.println("Consumo total en kWh: " + suma);
                    System.out.println("Promedio general en kWh: " + promedio);
                    System.out.println("Mayor: " + mayor);
                    System.out.println("Menor: " + menor);
                    System.out.println("Intentos totales: " + intentos);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Porcentaje de rechazados: " + (rechazados * 100 / intentos));
                    System.out.println("Porcentaje de consumo bajo: " + (bajos * 100 / validos));
                    System.out.println("Porcentaje de consumo medio: " + (medios * 100 / validos));
                    System.out.println("Porcentaje de consumo alto: " + (altos * 100 / validos));
                    System.out.println("Porcentaje de alertas: " + (alertas * 100 / validos));
                    System.out.println("Porcentaje en el minimo: " + (minimos * 100 / validos));

                    if (promedio <= 200) {
                        clasificacion = "Bajo";
                    }
                    else {
                        if (promedio <= 600) {
                            clasificacion = "Medio";
                        }
                        else {
                            clasificacion = "Alto";
                        }
                    }

                    switch (clasificacion) {
                        case "Bajo":
                            System.out.println("Clasificacion final: consumo bajo");
                            break;
                        case "Medio":
                            System.out.println("Clasificacion final: consumo moderado");
                            break;
                        case "Alto":
                            System.out.println("Clasificacion final: consumo elevado");
                            break;
                    }

                    System.out.println("Medidor con mayor consumo: " + mayorMedidor + " con " + mayorSuma);
                    System.out.println("Medidor con menor consumo: " + menorMedidor + " con " + menorSuma);
                    System.out.println("Diferencia: " + (mayorSuma - menorSuma));
                }
            }

        } while (op != 3);

        System.out.println("\nPrograma finalizado");
        sc.close();
    }

}
