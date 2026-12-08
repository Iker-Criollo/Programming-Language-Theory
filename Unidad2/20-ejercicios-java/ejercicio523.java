import java.util.Scanner;

public class ejercicio523 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final float TASA_IMPUESTO = 0.15f;

        int op = 0;
        int hayDatos = 0;

        int facturas = 0;
        int suma = 0, rechazados = 0, menores = 0, medias = 0, mayores = 0, alertas = 0, minimos = 0;
        float totalImpuestos = 0;
        int mayorImporte = 0;
        int menorImporte = 10001;
        int mayorFactura = 0, menorFactura = 0;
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
                facturas = 0;
                suma = 0;
                rechazados = 0;
                menores = 0;
                medias = 0;
                mayores = 0;
                alertas = 0;
                minimos = 0;
                totalImpuestos = 0;
                mayorImporte = 0;
                menorImporte = 10001;
                mayorFactura = 0;
                menorFactura = 0;
                mayorSuma = 0;
                menorSuma = 0;

                System.out.println("\nIntroduzca la cantidad de facturas a procesar");
                facturas = sc.nextInt();

                while (facturas < 1) {
                    System.out.println("\nError: debe ser mayor a 0");
                    facturas = sc.nextInt();
                }

                int[][] registro = new int[facturas][10];

                for (int i = 0; i < facturas; i++) {

                    int sumaF = 0, rechazadosF = 0, alertasF = 0, minimosF = 0, sobreF = 0;
                    float impuestoF = 0;
                    int mayorF = 0;
                    int menorF = 10001;
                    System.out.println("\nFactura " + (i + 1));

                    for (int j = 0; j < 10; j++) {
                        System.out.println("\nIntroduzca el importe en dolares para el registro " + (j + 1));
                        int num = sc.nextInt();

                        while (num < 1 || num > 10000) {
                            System.out.println("\nError: el importe debe estar entre 1 y 10000 dolares\n");
                            rechazadosF = rechazadosF + 1;
                            num = sc.nextInt();
                        }

                        registro[i][j] = num;

                        float impuesto = num * TASA_IMPUESTO;
                        impuestoF = impuestoF + impuesto;

                        if (num <= 500) {
                            System.out.println("Importe menor\n");
                            menores = menores + 1;
                            if (num == 1) {
                                System.out.println("Aviso: es el importe minimo permitido\n");
                                minimosF = minimosF + 1;
                            }
                        }
                        else {
                            if (num <= 3000) {
                                System.out.println("Importe medio\n");
                                medias = medias + 1;
                            }
                            else {
                                System.out.println("Importe mayor\n");
                                mayores = mayores + 1;
                                if (num > 8000) {
                                    if (num == 10000) {
                                        System.out.println("Alerta: llego al limite maximo en la factura " + (i + 1) + "\n");
                                    }
                                    else {
                                        System.out.println("Alerta: importe cerca del limite en la factura " + (i + 1) + "\n");
                                    }
                                    alertasF = alertasF + 1;
                                }
                            }
                        }

                        sumaF = sumaF + num;
                        if (num > mayorF) {
                            mayorF = num;
                        }
                        if (num < menorF) {
                            menorF = num;
                        }
                    }

                    float promedioF = (float) sumaF / 10;

                    for (int j = 0; j < 10; j++) {
                        if (registro[i][j] > promedioF) {
                            sobreF = sobreF + 1;
                        }
                    }

                    String clasificacionF = "";
                    if (promedioF <= 500) {
                        clasificacionF = "Menor";
                    }
                    else {
                        if (promedioF <= 3000) {
                            clasificacionF = "Media";
                        }
                        else {
                            clasificacionF = "Mayor";
                        }
                    }

                    String situacion = "";
                    switch (clasificacionF) {
                        case "Menor":
                            situacion = "Factura de bajo valor";
                            break;
                        case "Media":
                            situacion = "Factura estandar";
                            break;
                        case "Mayor":
                            situacion = "Factura de alto valor";
                            break;
                    }

                    System.out.println("\nInforme de la factura " + (i + 1));
                    System.out.println("Importe total en dolares: " + sumaF);
                    System.out.println("Importe promedio en dolares: " + promedioF);
                    System.out.println("\nImpuesto de la factura: " + impuestoF);
                    System.out.println("Importe con impuesto: " + (sumaF + impuestoF));
                    System.out.println("Mayor: " + mayorF);
                    System.out.println("Menor: " + menorF);
                    System.out.println("Registros en el importe minimo: " + minimosF);
                    System.out.println("Registros sobre su promedio: " + sobreF);
                    System.out.println("Rechazados: " + rechazadosF);
                    System.out.println("Alertas: " + alertasF);
                    System.out.println("Clasificacion: " + clasificacionF + " - " + situacion);

                    if (alertasF == 0) {
                        if (rechazadosF == 0) {
                            System.out.println("Facturacion normal\n");
                        }
                        else {
                            System.out.println("Facturacion normal con errores de ingreso\n");
                        }
                    }
                    else {
                        if (alertasF >= 5) {
                            System.out.println("Revision urgente\n");
                        }
                        else {
                            System.out.println("En observacion\n");
                        }
                    }

                    suma = suma + sumaF;
                    totalImpuestos = totalImpuestos + impuestoF;
                    rechazados = rechazados + rechazadosF;
                    alertas = alertas + alertasF;
                    minimos = minimos + minimosF;

                    if (mayorF > mayorImporte) {
                        mayorImporte = mayorF;
                    }
                    if (menorF < menorImporte) {
                        menorImporte = menorF;
                    }
                    if (i == 0) {
                        mayorSuma = sumaF;
                        mayorFactura = i + 1;
                        menorSuma = sumaF;
                        menorFactura = i + 1;
                    }
                    else {
                        if (sumaF > mayorSuma) {
                            mayorSuma = sumaF;
                            mayorFactura = i + 1;
                        }
                        if (sumaF < menorSuma) {
                            menorSuma = sumaF;
                            menorFactura = i + 1;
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
                    int validos = facturas * 10;
                    int intentos = validos + rechazados;
                    promedio = (float) suma / validos;

                    System.out.println("\nINFORME GENERAL");
                    System.out.println("Importe total en dolares: " + suma);
                    System.out.println("Promedio general en dolares: " + promedio);
                    System.out.println("\nImpuesto total: " + totalImpuestos);
                    System.out.println("Importe total con impuesto: " + (suma + totalImpuestos));
                    System.out.println("Mayor: " + mayorImporte);
                    System.out.println("Menor: " + menorImporte);
                    System.out.println("Intentos totales: " + intentos);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);
                    System.out.println("Porcentaje de rechazados: " + (rechazados * 100 / intentos));
                    System.out.println("Porcentaje de importes menores: " + (menores * 100 / validos));
                    System.out.println("Porcentaje de importes medios: " + (medias * 100 / validos));
                    System.out.println("Porcentaje de importes mayores: " + (mayores * 100 / validos));
                    System.out.println("Porcentaje de alertas: " + (alertas * 100 / validos));
                    System.out.println("Porcentaje en el importe minimo: " + (minimos * 100 / validos));

                    if (promedio <= 500) {
                        clasificacion = "Menor";
                    }
                    else {
                        if (promedio <= 3000) {
                            clasificacion = "Media";
                        }
                        else {
                            clasificacion = "Mayor";
                        }
                    }

                    switch (clasificacion) {
                        case "Menor":
                            System.out.println("Clasificacion general del importe: bajo valor");
                            break;
                        case "Media":
                            System.out.println("Clasificacion general del importe: estandar");
                            break;
                        case "Mayor":
                            System.out.println("Clasificacion general del importe: alto valor");
                            break;
                    }

                    System.out.println("Factura con mayor importe: " + mayorFactura + " con " + mayorSuma);
                    System.out.println("Factura con menor importe: " + menorFactura + " con " + menorSuma);
                    System.out.println("Diferencia: " + (mayorSuma - menorSuma));
                }
            }

        } while (op != 3);

        System.out.println("\nPrograma finalizado");
        sc.close();
    }

}
