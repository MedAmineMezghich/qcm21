package app;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExempleVirtualThread {

	public static void main(String[] args) throws InterruptedException {
/*
        for (int i = 1; i <= 5; i++) {
            int taskId = i;

            Thread.startVirtualThread(() -> {
                System.out.println("Tâche " + taskId + " exécutée par " 
                        + Thread.currentThread());
            });
        }

        Thread.sleep(1000);*/
		try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {

            for (int i = 1; i <= 10; i++) {
                int taskId = i;

                executor.submit(() -> {
                    System.out.println("Traitement de la tâche " + taskId);
               
                    Thread.sleep(1000);
                    return taskId;
                });
            }

        }

    }


}
