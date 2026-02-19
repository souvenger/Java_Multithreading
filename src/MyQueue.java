public class MyQueue {
    private int front;
    private int rear;
    private int capacity;
    private int size;
    private int[] queue;

    public  MyQueue(int capacity) {
        this.capacity = capacity;
        this.queue = new int[capacity];
        this.front = -1;
        this.rear = -1;
        this.size = 0;
    }
    public void enqueue(int data){
        if(this.isFull()){
            System.out.println("Queue is full");
            return;
        }
        this.queue[this.rear] = data;
        this.rear+=1;
        this.size+=1;
    }
    public int dequeue(){
        if(this.isEmpty()){
            System.out.println("Queue is empty");
        }
        int data = this.queue[this.front];
        this.front-=1;
        return  data;
    }
    public boolean isEmpty() {
        return size == 0;
    }
    public boolean isFull() {
        return size == capacity;
    }
    public int size() {
        return size;
    }
}
