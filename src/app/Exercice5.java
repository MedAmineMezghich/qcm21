package app;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Exercice5 {
    public static void main(String[] args) {

        Instant debut = Instant.now();

       try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {

            for (int i = 1; i <= 100; i++) {
                executor.submit(() -> {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }

        }

        
     
        Instant fin = Instant.now();

        System.out.println("Durée totale : " 
                + Duration.between(debut, fin).toMillis() + " ms");
    }
}
