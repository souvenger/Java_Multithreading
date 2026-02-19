class Singleton {

    private static volatile Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {

        // First check (NO LOCK)
        if (instance == null) {

            synchronized (Singleton.class) {

                // Second check (WITH LOCK)
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }

        return instance;
    }
}
