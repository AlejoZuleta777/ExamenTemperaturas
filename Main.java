import java.io.*;
import java.util.*;
import java.util.stream.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {

        List<Temperatura> datos = cargarCSV("datos.csv");

        int opcion;

        do {
            System.out.println("\n===== MENÚ =====");
            System.out.println("1. Promedio por rango de fechas");
            System.out.println("2. Ciudad más caliente y fría");
            System.out.println("3. Salir");
            System.out.print("Seleccione opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    promedioPorRango(datos);
                    break;
                case 2:
                    temperaturaExtrema(datos);
                    break;
            }

        } while (opcion != 3);
    }

    // 🔥 OPCIÓN 1
    public static void promedioPorRango(List<Temperatura> datos) {
        System.out.print("Fecha inicio: ");
        String inicio = sc.nextLine();

        System.out.print("Fecha fin: ");
        String fin = sc.nextLine();

        Map<String, Double> promedios = datos.stream()
                .filter(t -> t.getFecha().compareTo(inicio) >= 0 &&
                             t.getFecha().compareTo(fin) <= 0)
                .collect(Collectors.groupingBy(
                        Temperatura::getCiudad,
                        Collectors.averagingDouble(Temperatura::getValor)
                ));

        System.out.println("\n📊 PROMEDIOS:");
        promedios.forEach((c, p) -> {
            System.out.printf("%s: %.2f ", c, p);
            dibujarBarra(p);
        });
    }

    // 🔥 OPCIÓN 2
    public static void temperaturaExtrema(List<Temperatura> datos) {
        System.out.print("Ingrese fecha: ");
        String fecha = sc.nextLine();

        List<Temperatura> filtrado = datos.stream()
                .filter(t -> t.getFecha().equals(fecha))
                .collect(Collectors.toList());

        Optional<Temperatura> max = filtrado.stream()
                .max(Comparator.comparingDouble(Temperatura::getValor));

        Optional<Temperatura> min = filtrado.stream()
                .min(Comparator.comparingDouble(Temperatura::getValor));

        max.ifPresent(t -> System.out.println("🔥 Más caliente: " + t.getCiudad()));
        min.ifPresent(t -> System.out.println("❄️ Más fría: " + t.getCiudad()));
    }

    // 📊 BARRAS VISUALES
    public static void dibujarBarra(double valor) {
        int barras = (int) valor;
        for (int i = 0; i < barras; i++) {
            System.out.print("█");
        }
        System.out.println();
    }

    // 📂 CARGAR CSV
    public static List<Temperatura> cargarCSV(String ruta) throws Exception {
        List<Temperatura> lista = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader(ruta));
        String linea;
        br.readLine();

        while ((linea = br.readLine()) != null) {
            String[] partes = linea.split(",");

            lista.add(new Temperatura(
                    partes[0],
                    partes[1],
                    Double.parseDouble(partes[2])
            ));
        }

        br.close();
        return lista;
    }
}