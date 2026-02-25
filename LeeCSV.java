import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LeeCSV {

    public static void main(String[] args) {
        String rutaArchivo = "datos.csv";
        int contadorMayor90 = 0;
        int sumaEdades = 0;
        int totalEstudiantes = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {

            String linea;

            br.readLine();

            while ((linea = br.readLine()) != null) {

                String[] columnas = linea.split(",");

                int edad = Integer.parseInt(columnas[1]);
                int nota = Integer.parseInt(columnas[2]);

                if (nota >= 90) {
                    contadorMayor90++;
                }

                sumaEdades += edad;
                totalEstudiantes++;
            }

            double promedioEdad = (double) sumaEdades / totalEstudiantes;

            System.out.println("Estudiantes con nota >= 90: " + contadorMayor90);
            System.out.println("Promedio de edad: " + promedioEdad);

        } catch (IOException e) {
            System.out.println("Error al leer el archivo CSV: " + e.getMessage());
        }
        int[] numeros = {1, 2, 3, 4, 5, 6};
        int pares = contarPares(numeros, 0);
        System.out.println("Cantidad de numeros pares: " + pares);
    }

    public static int contarPares(int[] arreglo, int indice) {

        if (indice == arreglo.length) {
            return 0;
        }

        if (arreglo[indice] % 2 == 0) {
            return 1 + contarPares(arreglo, indice + 1);
        } else {
            return contarPares(arreglo, indice + 1);
        }
    }
}