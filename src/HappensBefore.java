class HappensBefore {
    //happens before are set of rules that govern how the Java VM and CPU is allowed to reorder instructions for performance gains
    // Everything before volatile write will also get flushed into the main memory
    // and everything after volatile read will get refreshed from main memory
    static volatile boolean ready = false; // 🔥 volatile
    static int data = 0;

    public static void main(String[] args) {

        Thread writer = new Thread(() -> {
            data = 42;        // (1) normal write
            ready = true;     // (2) volatile write
        });

        Thread reader = new Thread(() -> {
            while (!ready) {
                // spin
            }
            System.out.println(data); // ✅ ALWAYS prints 42
        });

        reader.start();
        writer.start();
    }
}
