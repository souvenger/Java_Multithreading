package Bathroom;

public class BathroomService {

    private final int capacity;
    private String gender = "None";   // None, Male, Female
    private int counter = 0;

    public BathroomService(int capacity) {
        this.capacity = capacity;
    }

    public void useByMen(String name) throws InterruptedException {
        synchronized (this) {
            while (
                    gender.equals("Female") ||
                            (gender.equals("Male") && counter == capacity)
            ) {
                wait();
            }

            // enter
            gender = "Male";
            counter++;
            System.out.println(name + " entered bathroom. Count = " + counter);
        }

        // simulate using bathroom
        Thread.sleep(1000);

        synchronized (this) {
            counter--;
            System.out.println(name + " left bathroom. Count = " + counter);

            // if last person leaves, reset gender
            if (counter == 0) {
                gender = "None";
            }

            notifyAll();
        }
    }

    public void useByWomen(String name) throws InterruptedException {
        synchronized (this) {
            while (
                    gender.equals("Male") ||
                            (gender.equals("Female") && counter == capacity)
            ) {
                wait();
            }

            // enter
            gender = "Female";
            counter++;
            System.out.println(name + " entered bathroom. Count = " + counter);
        }

        // simulate using bathroom
        Thread.sleep(1000);

        synchronized (this) {
            counter--;
            System.out.println(name + " left bathroom. Count = " + counter);

            if (counter == 0) {
                gender = "None";
            }

            notifyAll();
        }
    }
}
