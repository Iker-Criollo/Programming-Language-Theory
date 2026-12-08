import java.util.Scanner;

public class ejercicio075 {

    public static void main(String[] args) {

        Scanner sc = new  Scanner(System.in);
        final int TAM_GRUP = 10;
        int op = 1;
        int[] registro = new int[10];

        do {
            
            int num_repartidores = 0, registros_val = 0, intentos_inval = 0, suma = 0, total = 0;
            int mayor = 0;
            int menor= 501;
        	float promedio_rep = 0, promedio_general = 0;

            String clasificacion = "", situacion = "", clasificacion_final = "";

            System.out.println("Ingrese la cantidad de repartidores a procesar");
            num_repartidores = sc.nextInt();
            
            while (num_repartidores < 1) {
                System.out.println("Ingrese un numero mayor a 0");
                num_repartidores = sc.nextInt();
            }

            for (int i = 0; i < num_repartidores; i++) {
                
                int total_rep = 0;

                System.out.println("\nRepartidor "+(i+1));
                for (int j = 0; j < TAM_GRUP; j++) {
                    System.out.println("Ingrese la cantidad de entregas realizadas para el registro "+(j+1));
                    registro[j] = sc.nextInt();
                    while (registro[j] < 0 || registro[j] > 500) {
                        System.out.println("Error: la cantidad debe ser entre 0 y 500");
                        intentos_inval ++;
                        System.out.println("Ingrese la cantidad de entregas realizadas");
                        registro[j] = sc.nextInt();
                    }

                    if (registro[j] <= 350) {
                        if (registro[j] <= 150) {
                            clasificacion = "Baja";
                        }
                        else{
                            clasificacion = "Media";
                        }
                    }
                    else{
                        clasificacion = "Alta";
                    }

                    System.out.println("Clasificación del registro: "+clasificacion+"\n");

                    if (registro[j] > mayor) {
                        mayor = registro[j];
                    }
                    if (registro[j] < menor) {
                        menor = registro[j];
                    }

                    registros_val ++;
                    suma +=registro[j];
                    total_rep +=registro[j];
                }

               

                promedio_rep = (float) total_rep / TAM_GRUP;

                if (promedio_rep <= 350 ) {
                    if (promedio_rep <=150) {
                        clasificacion = "Baja";
                    }
                    else{
                        clasificacion = "Media";
                    }
                }
                else{
                    clasificacion = "Alta";
                }

                switch (clasificacion) {
                    case "Baja":{
                        situacion = "Cumplimiento bajo";
                        break;
                    }
                    case "Media":{
                        situacion = "Cumplimiento medio";
                        break;
                    }
                    case "Alta":{
                        situacion  = "Cumplimiento alto";
                        break;
                    }
                        
                
                    default:
                        break;
                }

                System.out.println("\nDatos del repartidor "+(i+1));
                System.out.println("Entregas realizadas: "+total_rep);
                System.out.println("Promedio de entregas realizadas: "+promedio_rep);
                System.out.println("Situacion "+situacion);

            }

            total = registros_val + intentos_inval;
            promedio_general = (float) suma / registros_val;

            if (promedio_general <= 350) {
                if (promedio_general <= 150) {
                    clasificacion_final = "Baja";
                }
                else{
                    clasificacion_final = "Media";
                }
            }
            else{
                clasificacion_final = "Alta";
            }

            System.out.println("\nInforme General");
            System.out.println("Total de intentos de ingreso: "+total);
            System.out.println("Registros Validos: "+registros_val);
            System.out.println("Intentos Invalidos: "+intentos_inval);
            System.out.println("Promedio General "+promedio_general);
            System.out.println("Clasificacion General "+clasificacion_final);
            System.out.println("Valor Mayor: "+mayor);
            System.out.println("Valor Menor: "+menor);
            
            System.out.println("\nIntroduzca 1 para registrar mas repartidores");
            op = sc.nextInt();
        } while (op == 1);

        sc.close();
    }

}
