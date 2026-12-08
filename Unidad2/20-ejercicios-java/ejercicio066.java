import java.util.Scanner;

public class ejercicio066 {

    public static void main(String[] args) {

        Scanner sc = new  Scanner(System.in);
        final int TAM_GRUP = 10;
        int op = 1;
        int[] registro = new int[10];

        do {
            
            int num_conductores = 0, registros_val = 0, intentos_inval = 0, suma = 0, total = 0;
            int mayor = 0;
            int menor= 501;
        	float promedio_cond = 0, promedio_general = 0;

            String clasificacion = "", situacion = "", clasificacion_final = "";

            System.out.println("Ingrese la cantidad de conductores a procesar");
            num_conductores = sc.nextInt();
            
            while (num_conductores < 1) {
                System.out.println("Ingrese un numero mayor a 0");
                num_conductores = sc.nextInt();
            }

            for (int i = 0; i < num_conductores; i++) {
                
                int total_cond = 0;

                System.out.println("\nConductor "+(i+1));
                for (int j = 0; j < TAM_GRUP; j++) {
                    System.out.println("Ingrese la distancia en kilometros para el registro "+(j+1));
                    registro[j] = sc.nextInt();
                    while (registro[j] < 1 || registro[j] > 500) {
                        System.out.println("Error: la distancia debe estar entre 1 y 500");
                        intentos_inval ++;
                        System.out.println("Ingrese la distancia en kilometros");
                        registro[j] = sc.nextInt();
                    }

                    if (registro[j] <= 250) {
                        if (registro[j] <= 100) {
                            clasificacion = "Corta";
                        }
                        else{
                            clasificacion = "Mediana";
                        }
                    }
                    else{
                        clasificacion = "Larga";
                    }

                    System.out.println("Distancia del registro: "+clasificacion+"\n");

                    if (registro[j] > mayor) {
                        mayor = registro[j];
                    }
                    if (registro[j] < menor) {
                        menor = registro[j];
                    }

                    registros_val ++;
                    suma +=registro[j];
                    total_cond +=registro[j];
                }

               

                promedio_cond = (float) total_cond / TAM_GRUP;

                if (promedio_cond <= 250 ) {
                    if (promedio_cond <=100) {
                        clasificacion = "Corta";
                    }
                    else{
                        clasificacion = "Mediana";
                    }
                }
                else{
                    clasificacion = "Larga";
                }

                switch (clasificacion) {
                    case "Corta":{
                        situacion = "Recorrido habitual";
                        break;
                    }
                    case "Mediana":{
                        situacion = "Recorrido moderado";
                        break;
                    }
                    case "Larga":{
                        situacion  = "Recorrido extenso";
                        break;
                    }
                        
                
                    default:
                        break;
                }

                System.out.println("\nDatos del conductor "+(i+1));
                System.out.println("Distancia total: "+total_cond);
                System.out.println("Distancia promedio: "+promedio_cond);
                System.out.println("Situación: "+situacion);

            }

            total = registros_val + intentos_inval;
            promedio_general = (float) suma / registros_val;

            if (promedio_general <= 250) {
                if (promedio_general <= 100) {
                    clasificacion_final = "Corta";
                }
                else{
                    clasificacion_final = "Mediana";
                }
            }
            else{
                clasificacion_final = "Larga";
            }

            System.out.println("\nInforme General");
            System.out.println("Total de intentos de ingreso: "+total);
            System.out.println("Registros Validos: "+registros_val);
            System.out.println("Intentos Invalidos: "+intentos_inval);
            System.out.println("Promedio General: "+promedio_general);
            System.out.println("Clasificación General: "+clasificacion_final);
            System.out.println("Valor Mayor: "+mayor);
            System.out.println("Valor Menor: "+menor);
            
            System.out.println("\nIntroduzca 1 para registrar mas conductores");
            op = sc.nextInt();
        } while (op == 1);

        sc.close();
    }

}
