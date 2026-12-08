import java.util.Scanner;

public class ejercicio524 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int op = 0;
        int hayDatos = 0;

        int participantes = 0;
        int suma = 0, rechazados = 0, bajos = 0, medios = 0, altos = 0, destacados = 0, sinNivel = 0;
        int mayor = 0;
        int menor = 101;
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
                bajos = 0;
                medios = 0;
                altos = 0;
                destacados = 0;
                sinNivel = 0;
                mayor = 0;
                menor = 101;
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

                    int sumaP = 0, rechazadosP = 0, destacadosP = 0, sinNivelP = 0, sobreP = 0;
                    int mayorP = 0;
                    int menorP = 101;
                    System.out.println("\nParticipante " + (i + 1));

                    for (int j = 0; j < 10; j++) {
                        System.out.println("\nIntroduzca el nivel alcanzado en puntos para el registro " + (j + 1));
                        int num = sc.nextInt();

                        while (num < 0 || num > 100) {
                            System.out.println("\nError: el nivel debe estar entre 0 y 100 puntos\n");
                            rechazadosP = rechazadosP + 1;
                            num = sc.nextInt();
                        }

                        registro[i][j] = num;

                        if (num <= 59) {
                            System.out.println("Nivel bajo\n");
                            bajos = bajos + 1;
                            if (num == 0) {
                                System.out.println("Aviso: registro sin puntos\n");
                                sinNivelP = sinNivelP + 1;
                            }
                        }
                        else {
                            if (num <= 79) {
                                System.out.println("Nivel medio\n");
                                medios = medios + 1;
                            }
                            else {
                                System.out.println("Nivel alto\n");
                                altos = altos + 1;
                                if (num > 90) {
                                    if (num == 100) {
                                        System.out.println("Destacado: puntaje perfecto del participante " + (i + 1) + "\n");
                                    }
                                    else {
                                        System.out.println("Destacado: nivel excelente del participante " + (i + 1) + "\n");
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
                    if (promedioP <= 59) {
                        clasificacionP = "Bajo";
                    }
                    else {
                        if (promedioP <= 79) {
                            clasificacionP = "Medio";
                        }
                        else {
                            clasificacionP = "Alto";
                        }
                    }

                    String situacion = "";
                    switch (clasificacionP) {
                        case "Bajo":
                            situacion = "Nivel inicial";
                            break;
                        case "Medio":
                            situacion = "Nivel intermedio";
                            break;
                        case "Alto":
                            situacion = "Nivel avanzado";
                            break;
                    }

                    System.out.println("\nInforme del participante " + (i + 1));
                    System.out.println("Nivel alcanzado total en puntos: " + sumaP);
                    System.out.println("Nivel alcanzado promedio: " + promedioP);
                    System.out.println("Mayor: " + mayorP);
                    System.out.println("Menor: " + menorP);
                    System.out.println("Registros sin puntos: " + sinNivelP);
                    System.out.println("Registros sobre su promedio: " + sobreP);
                    System.out.println("Rechazados: " + rechazadosP);
                    System.out.println("Registros destacados: " + destacadosP);
                    System.out.println("Clasificacion: " + clasificacionP + " - " + situacion);

                    if (destacadosP == 0) {
                        if (sinNivelP == 10) {
                            System.out.println("Participante sin progreso\n");
                        }
                        else {
                            if (rechazadosP == 0) {
                                System.out.println("Progreso normal\n");
                            }
                            else {
                                System.out.println("Progreso normal con errores de ingreso\n");
                            }
                        }
                    }
                    else {
                        if (destacadosP >= 5) {
                            System.out.println("Participante sobresaliente\n");
                        }
                        else {
                            System.out.println("Buen progreso\n");
                        }
                    }

                    suma = suma + sumaP;
                    rechazados = rechazados + rechazadosP;
                    destacados = destacados + destacadosP;
                    sinNivel = sinNivel + sinNivelP;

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
                    System.out.println("Nivel alcanzado total en puntos: " + suma);
                    System.out.println("Promedio general en puntos: " + promedio);
                    System.out.println("Mayor: " + mayor);
                    System.out.println("Menor: " + menor);
                    System.out.println("Intentos totales: " + intentos);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Porcentaje de rechazados: " + (rechazados * 100 / intentos));
                    System.out.println("Porcentaje de nivel bajo: " + (bajos * 100 / validos));
                    System.out.println("Porcentaje de nivel medio: " + (medios * 100 / validos));
                    System.out.println("Porcentaje de nivel alto: " + (altos * 100 / validos));
                    System.out.println("Porcentaje de registros destacados: " + (destacados * 100 / validos));
                    System.out.println("Porcentaje sin puntos: " + (sinNivel * 100 / validos));

                    if (promedio <= 59) {
                        clasificacion = "Bajo";
                    }
                    else {
                        if (promedio <= 79) {
                            clasificacion = "Medio";
                        }
                        else {
                            clasificacion = "Alto";
                        }
                    }

                    switch (clasificacion) {
                        case "Bajo":
                            System.out.println("Clasificacion final: nivel inicial");
                            break;
                        case "Medio":
                            System.out.println("Clasificacion final: nivel intermedio");
                            break;
                        case "Alto":
                            System.out.println("Clasificacion final: nivel avanzado");
                            break;
                    }

                    System.out.println("Participante con mayor nivel: " + mayorParticipante + " con " + mayorSuma);
                    System.out.println("Participante con menor nivel: " + menorParticipante + " con " + menorSuma);
                    System.out.println("Diferencia: " + (mayorSuma - menorSuma));
                }
            }

        } while (op != 3);

        System.out.println("\nPrograma finalizado");
        sc.close();
    }

}
