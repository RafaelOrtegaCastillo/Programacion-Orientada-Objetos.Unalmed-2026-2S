package ejercicio6_8;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class LeerArchivo {

    public static List<String> leerLineas(String rutaArchivo, boolean aMayusculas) throws IOException {
        if (rutaArchivo == null || rutaArchivo.isBlank()) {
            throw new IOException("Debe indicar la ruta del archivo.");
        }
        List<String> lineas = new ArrayList<>();

        try (FileInputStream archivo = new FileInputStream(rutaArchivo);
             InputStreamReader conversor = new InputStreamReader(archivo);
             BufferedReader filtro = new BufferedReader(conversor)) {

            String linea = filtro.readLine();
            while (linea != null) {
                lineas.add(aMayusculas ? linea.toUpperCase() : linea);
                linea = filtro.readLine();
            }
        }
        return lineas;
    }

    public static void main(String[] args) throws Exception {
        String nombreArchivo = args.length > 0 ? args[0] : "prueba.txt";
        try {
            for (String linea : leerLineas(nombreArchivo, false)) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo.");
        }
    }
}
