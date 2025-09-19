//Jueves 18 de Septiembre de 2025
//MarZamora29

/*
 * Este programa solicita al usuario el nombre de un país y devuelve su capital.
 * Si el país no está registrado, el usuario puede enseñarle la capital al programa.
 * Se puede salir escribiendo "salir".
 */

import java.util.HashMap;
import java.util.Scanner;

public class Codigo7 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Declaración del HashMap para guardar países y capitales
        HashMap<String, String> capitales = new HashMap<>();
        capitales.put("Canadá", "Ottawa");
        capitales.put("Estados Unidos", "Washington DC");
        capitales.put("México", "México DF");
        capitales.put("Belice", "Belmopán");
        capitales.put("Costa Rica", "San José");
        capitales.put("El Salvador", "San Salvador");
        capitales.put("Guatemala", "Ciudad de Guatemala");
        capitales.put("Honduras", "Tegucigalpa");
        capitales.put("Nicaragua", "Managua");
        capitales.put("Panamá", "Panamá");

        String pais = "";

        // Ciclo principal del programa
        do {
            System.out.print("Escribe el nombre de un país y te diré su capital (o 'salir' para terminar): ");
            pais = scanner.nextLine();

            if (!pais.equalsIgnoreCase("salir")) {
                if (capitales.containsKey(pais)) {
                    // Si el país está en el HashMap, se muestra su capital
                    System.out.println("La capital de " + pais + " es " + capitales.get(pais));
                } else {
                    // Si no está, se pide al usuario que enseñe la capital
                    System.out.print("No conozco la capital de " + pais + ". ¿Cuál es?: ");
                    String nuevaCapital = scanner.nextLine();
                    capitales.put(pais, nuevaCapital);
                    System.out.println("¡Gracias! Ahora sé que la capital de " + pais + " es " + nuevaCapital);
                }
            }
        } while (!pais.equalsIgnoreCase("salir"));

        System.out.println("Programa terminado. ¡Hasta luego!");
        scanner.close();
    }
}
