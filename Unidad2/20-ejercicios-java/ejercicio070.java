import java.util.Scanner;

public class ejercicio070 {

    public static void main(String[] args) {

        Scanner sc = new  Scanner(System.in);
        final int TAM_GRUP = 10;
        int op = 1;
        int[] registro = new int[10];

        do {
            
            int num_participantes = 0, registros_val = 0, intentos_inval = 0, suma = 0, total = 0;
            int mayor = 0;
            int menor= 501;
        	float promedio_part = 0, promedio_general = 0;

            String clasificacion = "", situacion = "", clasificacion_final = "";

            System.out.println("Ingrese la cantidad de participantes a procesar");
            num_participantes = sc.nextInt();
            
            while (num_participantes < 1) {
                System.out.println("Ingrese un numero mayor a 0");
                num_participantes = sc.nextInt();
            }

            for (int i = 0; i < num_participantes; i++) {
                
                int total_part = 0;

                System.out.println("\nParticipante "+(i+1));
                for (int j = 0; j < TAM_GRUP; j++) {
                    System.out.println("Ingrese la puntuación para el registro "+(j+1));
                    registro[j] = sc.nextInt();
                    while (registro[j] < 0 || registro[j] > 500) {
                        System.out.println("Error: la puntuación debe estar entre 0 y 500");
                        intentos_inval ++;
                        System.out.println("Ingrese la puntuación");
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

                    System.out.println("Puntuación del registro: "+clasificacion+"\n");

                    if (registro[j] > mayor) {
                        mayor = registro[j];
                    }
                    if (registro[j] < menor) {
                        menor = registro[j];
                    }

                    registros_val ++;
                    suma +=registro[j];
                    total_part +=registro[j];
                }

               

                promedio_part = (float) total_part / TAM_GRUP;

                if (promedio_part <= 350 ) {
                    if (promedio_part <=150) {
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
                        situacion = "Rendimiento bajo";
                        break;
                    }
                    case "Media":{
                        situacion = "Rendimiento regular";
                        break;
                    }
                    case "Alta":{
                        situacion  = "Rendimiento destacado";
                        break;
                    }
                        
                
                    default:
                        break;
                }

                System.out.println("\nDatos del participante "+(i+1));
                System.out.println("Puntuación total: "+total_part+"pts");
                System.out.println("Puntuación promedio "+promedio_part+"pts");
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
            System.out.println("Registros Totales: "+total);
            System.out.println("Registros Validos: "+registros_val);
            System.out.println("Registros Invalidos: "+intentos_inval);
            System.out.println("Promedio General "+promedio_general+"pts");
            System.out.println("Clasificacion Final "+clasificacion_final);
            System.out.println("Valor Mayor: "+mayor+"pts");
            System.out.println("Valor Menor: "+menor+"pts");
            
            System.out.println("\nIntroduzca 1 para registrar mas participantes");
            op = sc.nextInt();
        } while (op == 1);

        sc.close();
    }

}
