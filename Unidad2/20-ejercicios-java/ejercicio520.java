import java.util.Scanner;

public class ejercicio520 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int op = 0;
        int hayDatos = 0;

        int participantes = 0;
        int suma = 0, rechazados = 0, bajas = 0, medias = 0, altas = 0, destacados = 0, sinPuntos = 0;
        int mayor = 0;
        int menor = 501;
        int mayorParticipante = 0, menorParticipante = 0;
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
                participantes = 0;
                suma = 0;
                rechazados = 0;
                bajas = 0;
                medias = 0;
                altas = 0;
                destacados = 0;
                sinPuntos = 0;
                mayor = 0;
                menor = 501;
                mayorParticipante = 0;
                menorParticipante = 0;
                mayorSuma = 0;
                menorSuma = 0;

                System.out.println("\nIntroduzca la cantidad de participantes a procesar");
                participantes = sc.nextInt();

                while (participantes < 1) {
                    System.out.println("\nError: debe ser mayor a 0");
                    participantes = sc.nextInt();
                }

                int[][] registro = new int[participantes][10];

                for (int i = 0; i < participantes; i++) {

                    int sumaP = 0, rechazadosP = 0, destacadosP = 0, sinPuntosP = 0, sobreP = 0;
                    int mayorP = 0;
                    int menorP = 501;
                    System.out.println("\nParticipante " + (i + 1));

                    for (int j = 0; j < 10; j++) {
                        System.out.println("\nIntroduzca la puntuacion en puntos para el registro " + (j + 1));
                        int num = sc.nextInt();

                        while (num < 0 || num > 500) {
                            System.out.println("\nError: la puntuacion debe estar entre 0 y 500 puntos\n");
                            rechazadosP = rechazadosP + 1;
                            num = sc.nextInt();
                        }

                        registro[i][j] = num;

                        if (num <= 150) {
                            System.out.println("Puntuacion baja\n");
                            bajas = bajas + 1;
                            if (num == 0) {
                                System.out.println("Aviso: registro sin puntos\n");
                                sinPuntosP = sinPuntosP + 1;
                            }
                        }
                        else {
                            if (num <= 350) {
                                System.out.println("Puntuacion media\n");
                                medias = medias + 1;
                            }
                            else {
                                System.out.println("Puntuacion alta\n");
                                altas = altas + 1;
                                if (num > 450) {
                                    if (num == 500) {
                                        System.out.println("Destacado: puntuacion maxima del participante " + (i + 1) + "\n");
                                    }
                                    else {
                                        System.out.println("Destacado: puntuacion excelente del participante " + (i + 1) + "\n");
                                    }
                                    destacadosP = destacadosP + 1;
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
                    if (promedioP <= 150) {
                        clasificacionP = "Baja";
                    }
                    else {
                        if (promedioP <= 350) {
                            clasificacionP = "Media";
                        }
                        else {
                            clasificacionP = "Alta";
                        }
                    }

                    String situacion = "";
                    switch (clasificacionP) {
                        case "Baja":
                            situacion = "Rendimiento bajo";
                            break;
                        case "Media":
                            situacion = "Rendimiento regular";
                            break;
                        case "Alta":
                            situacion = "Rendimiento destacado";
                            break;
                    }

                    System.out.println("\nInforme del participante " + (i + 1));
                    System.out.println("Puntuacion total en puntos: " + sumaP);
                    System.out.println("Puntuacion promedio: " + promedioP);
                    System.out.println("Mayor: " + mayorP);
                    System.out.println("Menor: " + menorP);
                    System.out.println("Registros sin puntos: " + sinPuntosP);
                    System.out.println("Registros sobre su promedio: " + sobreP);
                    System.out.println("Rechazados: " + rechazadosP);
                    System.out.println("Registros destacados: " + destacadosP);
                    System.out.println("Clasificacion: " + clasificacionP + " - " + situacion);

                    if (destacadosP == 0) {
                        if (sinPuntosP == 10) {
                            System.out.println("Participante sin puntos\n");
                        }
                        else {
                            if (rechazadosP == 0) {
                                System.out.println("Desempeno normal\n");
                            }
                            else {
                                System.out.println("Desempeno normal con errores de ingreso\n");
                            }
                        }
                    }
                    else {
                        if (destacadosP >= 5) {
                            System.out.println("Participante sobresaliente\n");
                        }
                        else {
                            System.out.println("Buen desempeno\n");
                        }
                    }

                    suma = suma + sumaP;
                    rechazados = rechazados + rechazadosP;
                    destacados = destacados + destacadosP;
                    sinPuntos = sinPuntos + sinPuntosP;

                    if (mayorP > mayor) {
                        mayor = mayorP;
                    }
                    if (menorP < menor) {
                        menor = menorP;
                    }
                    if (i == 0) {
                        mayorSuma = sumaP;
                        mayorParticipante = i + 1;
                        menorSuma = sumaP;
                        menorParticipante = i + 1;
                    }
                    else {
                        if (sumaP > mayorSuma) {
                            mayorSuma = sumaP;
                            mayorParticipante = i + 1;
                        }
                        if (sumaP < menorSuma) {
                            menorSuma = sumaP;
                            menorParticipante = i + 1;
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
                    int validos = participantes * 10;
                    int intentos = validos + rechazados;
                    promedio = (float) suma / validos;

                    System.out.println("\nINFORME GENERAL");
                    System.out.println("Puntuacion total en puntos: " + suma);
                    System.out.println("Promedio general en puntos: " + promedio);
                    System.out.println("Mayor: " + mayor);
                    System.out.println("Menor: " + menor);
                    System.out.println("Intentos totales: " + intentos);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Porcentaje de rechazados: " + (rechazados * 100 / intentos));
                    System.out.println("Porcentaje de puntuacion baja: " + (bajas * 100 / validos));
                    System.out.println("Porcentaje de puntuacion media: " + (medias * 100 / validos));
                    System.out.println("Porcentaje de puntuacion alta: " + (altas * 100 / validos));
                    System.out.println("Porcentaje de registros destacados: " + (destacados * 100 / validos));
                    System.out.println("Porcentaje sin puntos: " + (sinPuntos * 100 / validos));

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
                            System.out.println("Clasificacion general: rendimiento bajo");
                            break;
                        case "Media":
                            System.out.println("Clasificacion general: rendimiento regular");
                            break;
                        case "Alta":
                            System.out.println("Clasificacion general: rendimiento destacado");
                            break;
                    }

                    System.out.println("Participante con mayor puntuacion: " + mayorParticipante + " con " + mayorSuma);
                    System.out.println("Participante con menor puntuacion: " + menorParticipante + " con " + menorSuma);
                    System.out.println("Diferencia: " + (mayorSuma - menorSuma));
                }
            }

        } while (op != 3);

        System.out.println("\nPrograma finalizado");
        sc.close();
    }

}
