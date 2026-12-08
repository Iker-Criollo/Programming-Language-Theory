import java.util.Scanner;

public class ejercicio072 {

    public static void main(String[] args) {

        Scanner sc = new  Scanner(System.in);
        final int TAM_GRUP = 10;
        int op = 1;
        int[] registro = new int[10];

        do {
            
            int num_trabajadores = 0, registros_val = 0, intentos_inval = 0, suma = 0, total = 0;
            int mayor = 0;
            int menor= 241;
        	float promedio_trab = 0, promedio_general = 0;

            String clasificacion = "", situacion = "", clasificacion_final = "";

            System.out.println("Ingrese la cantidad de trabajadores a procesar");
            num_trabajadores = sc.nextInt();
            
            while (num_trabajadores < 1) {
                System.out.println("Ingrese un numero mayor a 0");
                num_trabajadores = sc.nextInt();
            }

            for (int i = 0; i < num_trabajadores; i++) {
                
                int total_trab = 0;

                System.out.println("\nTrabajador "+(i+1));
                for (int j = 0; j < TAM_GRUP; j++) {
                    System.out.println("Ingrese las horas trabajadas para el registro "+(j+1));
                    registro[j] = sc.nextInt();
                    while (registro[j] < 0 || registro[j] > 240) {
                        System.out.println("Error: las horas deben estar entre 0 y 240");
                        intentos_inval ++;
                        System.out.println("Ingrese las horas trabajadas");
                        registro[j] = sc.nextInt();
                    }

                    if (registro[j] <= 160) {
                        if (registro[j] <= 80) {
                            clasificacion = "Baja";
                        }
                        else{
                            clasificacion = "Normal";
                        }
                    }
                    else{
                        clasificacion = "Alta";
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
                    total_trab +=registro[j];
                }

               

                promedio_trab = (float) total_trab / TAM_GRUP;

                if (promedio_trab <= 160 ) {
                    if (promedio_trab <=80) {
                        clasificacion = "Baja";
                    }
                    else{
                        clasificacion = "Normal";
                    }
                }
                else{
                    clasificacion = "Alta";
                }

                switch (clasificacion) {
                    case "Baja":{
                        situacion = "Jornada Incompleta";
                        break;
                    }
                    case "Normal":{
                        situacion = "Jornada Normal";
                        break;
                    }
                    case "Alta":{
                        situacion  = "Horas extra";
                        break;
                    }
                        
                
                    default:
                        break;
                }

                System.out.println("\nDatos del trabajador "+(i+1));
                System.out.println("Horas trabajadas totales: "+total_trab);
                System.out.println("Horas trabajadas promedio "+promedio_trab);
                System.out.println("Situacion "+situacion);

            }

            total = registros_val + intentos_inval;
            promedio_general = (float) suma / registros_val;

            if (promedio_general <= 160) {
                if (promedio_general <= 80) {
                    clasificacion_final = "Baja";
                }
                else{
                    clasificacion_final = "Normal";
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
            
            System.out.println("\nIntroduzca 1 para registrar mas trabajadores");
            op = sc.nextInt();
        } while (op == 1);

        sc.close();
    }

}
