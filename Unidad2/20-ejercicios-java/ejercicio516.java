import java.util.Scanner;

public class ejercicio516 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int op = 0;
        int hayDatos = 0;

        int grupos = 0;
        int suma = 0, rechazados = 0, cortas = 0, medianas = 0, largas = 0, alertas = 0;
        int mayor = 0;
        int menor = 501;
        int mejorGrupo = 0, peorGrupo = 0;
        int mejorSuma = 0;
        int peorSuma = 5001;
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
                grupos = 0;
                suma = 0;
                rechazados = 0;
                cortas = 0;
                medianas = 0;
                largas = 0;
                alertas = 0;
                mayor = 0;
                menor = 501;
                mejorGrupo = 0;
                peorGrupo = 0;
                mejorSuma = 0;
                peorSuma = 5001;

                System.out.println("\nIntroduzca la cantidad de grupos (conductores)");
                grupos = sc.nextInt();

                while (grupos < 1) {
                    System.out.println("\nError: debe ser mayor a 0");
                    grupos = sc.nextInt();
                }

                int[][] registro = new int[grupos][10];

                for (int i = 0; i < grupos; i++) {

                    int sumaG = 0, rechazadosG = 0, alertasG = 0;
                    int mayorG = 0;
                    int menorG = 501;
                    System.out.println("\nGrupo " + (i + 1));

                    for (int j = 0; j < 10; j++) {
                        System.out.println("\nIntroduzca la distancia del registro " + (j + 1));
                        int num = sc.nextInt();

                        while (num < 1 || num > 500) {
                            System.out.println("\nError: la distancia debe ser entre 1 y 500\n");
                            rechazadosG = rechazadosG + 1;
                            num = sc.nextInt();
                        }

                        registro[i][j] = num;

                        if (num <= 100) {
                            System.out.println("Distancia corta\n");
                            cortas = cortas + 1;
                        }
                        else {
                            if (num <= 250) {
                                System.out.println("Distancia mediana\n");
                                medianas = medianas + 1;
                            }
                            else {
                                System.out.println("Distancia larga\n");
                                largas = largas + 1;
                                if (num > 400) {
                                    System.out.println("Alerta: cerca del limite en el grupo " + (i + 1)+"\n");
                                    alertasG = alertasG + 1;
                                }
                            }
                        }

                        sumaG = sumaG + num;
                        if (num > mayorG) {
                            mayorG = num;
                        }
                        if (num < menorG) {
                            menorG = num;
                        }
                    }

                    float promedioG = (float) sumaG / 10;

                    System.out.println("\nInforme del grupo " + (i + 1));
                    System.out.println("Total: " + sumaG);
                    System.out.println("Promedio: " + promedioG);
                    System.out.println("Mayor: " + mayorG);
                    System.out.println("Menor: " + menorG);
                    System.out.println("Rechazados: " + rechazadosG);
                    System.out.println("Alertas: " + alertasG);

                    if (alertasG == 0) {
                        System.out.println("Operacion normal\n");
                    }
                    else {
                        if (alertasG >= 5) {
                            System.out.println("Revision urgente\n");
                        }
                        else {
                            System.out.println("En observacion\n");
                        }
                    }

                    suma = suma + sumaG;
                    rechazados = rechazados + rechazadosG;
                    alertas = alertas + alertasG;

                    if (mayorG > mayor) {
                        mayor = mayorG;
                    }
                    if (menorG < menor) {
                        menor = menorG;
                    }
                    if (sumaG > mejorSuma) {
                        mejorSuma = sumaG;
                        mejorGrupo = i + 1;
                    }
                    if (sumaG < peorSuma) {
                        peorSuma = sumaG;
                        peorGrupo = i + 1;
                    }
                }

                hayDatos = 1;
            }

            if (op != 3) {
                if (hayDatos == 0) {
                    System.out.println("\nTodavia no hay resultados\n");
                }
                else {
                    int validos = grupos * 10;
                    int intentos = validos + rechazados;
                    promedio = (float) suma / validos;

                    System.out.println("\nINFORME GENERAL");
                    System.out.println("Distancia total: " + suma);
                    System.out.println("Promedio general: " + promedio);
                    System.out.println("Mayor: " + mayor);
                    System.out.println("Menor: " + menor);
                    System.out.println("Intentos totales: " + intentos);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Porcentaje de rechazados: " + (rechazados * 100 / intentos));
                    System.out.println("Porcentaje de cortas: " + (cortas * 100 / validos));
                    System.out.println("Porcentaje de medianas: " + (medianas * 100 / validos));
                    System.out.println("Porcentaje de largas: " + (largas * 100 / validos));
                    System.out.println("Porcentaje de alertas: " + (alertas * 100 / validos));

                    if (promedio <= 100) {
                        clasificacion = "Corta";
                    }
                    else {
                        if (promedio <= 250) {
                            clasificacion = "Mediana";
                        }
                        else {
                            clasificacion = "Larga";
                        }
                    }

                    switch (clasificacion) {
                        case "Corta":
                            System.out.println("Clasificacion general: recorrido habitual");
                            break;
                        case "Mediana":
                            System.out.println("Clasificacion general: recorrido moderado");
                            break;
                        case "Larga":
                            System.out.println("Clasificacion general: recorrido extenso");
                            break;
                    }

                    System.out.println("Grupo con mayor distancia: " + mejorGrupo + " con " + mejorSuma);
                    System.out.println("Grupo con menor distancia: " + peorGrupo + " con " + peorSuma);
                    System.out.println("Diferencia: " + (mejorSuma - peorSuma));
                }
            }

        } while (op != 3);

        System.out.println("\nPrograma finalizado");
        sc.close();
    }

}
