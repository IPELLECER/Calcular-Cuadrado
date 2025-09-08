import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class Main {

    public static void main(String[] args) {
        // Crear una lista de números del 1 al 20
        List<Integer> numeros = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            numeros.add(i);
        }

        // Crear un pool de hilos con un número fijo de 4 hilos
        ExecutorService pool = Executors.newFixedThreadPool(4);

        // Lista para almacenar los resultados futuros
        List<Future<Integer>> resultadosFuturos = new ArrayList<>();

        // Para cada número en la lista
        for (final Integer numero : numeros) {
            // Enviar una tarea al pool que calcula el cuadrado
            Future<Integer> futuro = pool.submit(() -> {
                // Calcular el cuadrado
                int cuadrado = numero * numero;

                // Imprimir el número recibido, el resultado y el nombre del hilo
                System.out.printf("Número: %d, Cuadrado: %d, Hilo: %s%n",
                        numero, cuadrado, Thread.currentThread().getName());

                // Devolver el resultado
                return cuadrado;
            });

            // Añadir el Future a la lista
            resultadosFuturos.add(futuro);
        }

        // Recolectar los resultados
        List<Integer> resultados = new ArrayList<>();
        for (Future<Integer> futuro : resultadosFuturos) {
            try {
                resultados.add(futuro.get());
            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
            }
        }

        // Cerrar el pool de hilos
        pool.shutdown();

        // Mostrar todos los resultados en orden
        System.out.println("\nResultados en orden:");
        for (int i = 0; i < resultados.size(); i++) {
            System.out.printf("Número: %d, Cuadrado: %d%n",
                    (i + 1), resultados.get(i));
        }
    }
}
