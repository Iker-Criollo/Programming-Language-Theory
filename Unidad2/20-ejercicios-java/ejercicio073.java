import java.util.Scanner;

public class ejercicio073 {

    public static void main(String[] args) {

        Scanner sc = new  Scanner(System.in);
        final int TAM_GRUP = 10;
        final float TASA_IMPUESTO = 0.15f;
        int op = 1;
        int[] registro = new int[10];

        do {
            
            float total_impuestos = 0;
            int num_facturas = 0, registros_val = 0, intentos_inval = 0, suma = 0, total = 0;
            int mayor = 0;
            int menor= 10001;
        	float promedio_fact = 0, promedio_general = 0;

            String clasificacion = "", situacion = "", clasificacion_final = "";

            System.out.println("Ingrese la cantidad de facturas a procesar");
            num_facturas = sc.nextInt();
            
            while (num_facturas < 1) {
                System.out.println("Ingrese un numero mayor a 0");
                num_facturas = sc.nextInt();
            }

            for (int i = 0; i < num_facturas; i++) {
                
                int total_fact = 0;
                float impuesto_fact = 0;

                System.out.println("\nFactura "+(i+1));
                for (int j = 0; j < TAM_GRUP; j++) {
                    System.out.println("Ingrese el importe en dolares para la factura:"+(j+1));
                    registro[j] = sc.nextInt();
                    while (registro[j] < 1 || registro[j] > 10000) {
                        System.out.println("Error: el importe debe estar entre 1 y 10000");
                        intentos_inval ++;
                        System.out.println("Ingrese el importe en dolares");
                        registro[j] = sc.nextInt();
                    }

                    float impuesto = registro[j] * TASA_IMPUESTO;
                    impuesto_fact += impuesto;
                    total_impuestos += impuesto;

                    if (registro[j] <= 3000) {
                        if (registro[j] <= 500) {
                            clasificacion = "Menor";
                        }
                        else{
                            clasificacion = "Media";
                        }
                    }
                    else{
                        clasificacion = "Mayor";
                    }

                    System.out.println("Clasificacion del registro: "+clasificacion+"\n");

                    if (registro[j] > mayor) {
                        mayor = registro[j];
                    }
                    if (registro[j] < menor) {
                        menor = registro[j];
                    }

                    registros_val ++;
                    suma +=registro[j];
                    total_fact +=registro[j];
                }

               

                promedio_fact = (float) total_fact / TAM_GRUP;

                if (promedio_fact <= 3000 ) {
                    if (promedio_fact <=500) {
                        clasificacion = "Menor";
                    }
                    else{
                        clasificacion = "Media";
                    }
                }
                else{
                    clasificacion = "Mayor";
                }

                switch (clasificacion) {
                    case "Menor":{
                        situacion = "Factura de bajo valor";
                        break;
                    }
                    case "Media":{
                        situacion = "Factura estandar";
                        break;
                    }
                    case "Mayor":{
                        situacion  = "Factura de alto valor";
                        break;
                    }
                        
                
                    default:
                        break;
                }

                System.out.println("\nDatos de la factura "+(i+1));
                System.out.println("Importe total en dolares: "+total_fact);
                System.out.println("Importe promedio en dolares: "+promedio_fact);
                System.out.println("Impuesto de la factura: "+impuesto_fact);
                System.out.println("Situacion Importe: "+situacion);

            }

            total = registros_val + intentos_inval;
            promedio_general = (float) suma / registros_val;

            if (promedio_general <= 3000) {
                if (promedio_general <= 500) {
                    clasificacion_final = "Menor";
                }
                else{
                    clasificacion_final = "Media";
                }
            }
            else{
                clasificacion_final = "Mayor";
            }

            System.out.println("\nInforme General");
            System.out.println("Total de intentos de ingreso: "+total);
            System.out.println("Registros Validos: "+registros_val);
            System.out.println("Intentos Invalidos: "+intentos_inval);
            System.out.println("Promedio General en dolares: "+promedio_general);
            System.out.println("Clasificacion General del Importe: "+clasificacion_final);
            System.out.println("Impuesto total: "+total_impuestos);
            System.out.println("Valor Mayor en dolares: "+mayor);
            System.out.println("Valor Menor en dolares: "+menor);
            
            System.out.println("\nIntroduzca 1 para registrar mas facturas");
            op = sc.nextInt();
        } while (op == 1);

        sc.close();
    }

}
