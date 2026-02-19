package TaskScheduler;

public interface TaskSchedule {
    void schedule(Runnable task);
    void shutdown();
}
