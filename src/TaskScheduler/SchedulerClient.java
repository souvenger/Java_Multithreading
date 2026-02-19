package TaskScheduler;

public class SchedulerClient {

    public static void main(String[] args) {

        // Upper limit: only 3 worker threads allowed
        TaskSchedule scheduler = new TaskSchedulerImpl(3);

        // Client submitting multiple tasks
        for (int i = 1; i <= 10; i++) {
            final int taskId = i;

            scheduler.schedule(() -> {
                System.out.println(
                        "Task " + taskId + " executed by " + Thread.currentThread().getName()
                );

                try {
                    Thread.sleep(1000); // simulate work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });

            // Client thread is NOT blocked
            System.out.println("Submitted task " + taskId);
        }

        // Give some time for tasks to finish
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Graceful shutdown
        scheduler.shutdown();
        System.out.println("Scheduler shutdown initiated");
    }
}
