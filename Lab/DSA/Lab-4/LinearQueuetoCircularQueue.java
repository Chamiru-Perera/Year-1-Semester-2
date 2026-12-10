import java.util.Scanner;

public class LinearQueuetoCircularQueue {
    private int[] queue;
    private int front, rear, size, capacity;

    public LinearQueuetoCircularQueue(int capacity) {//initialize the queue
        this.capacity = capacity;
        this.queue = new int[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public void insert(int item) {//insert an item into the queue
        if (isFull()) {
            System.out.println("Queue is full.");
        } else {
            rear = (rear + 1) % capacity;
            queue[rear] = item;
            size++;
        }
    }

    public int remove() {//remove and return the front item
        if (!isEmpty()) {
            int item = queue[front];
            front = (front + 1) % capacity;
            size--;
            return item;
        }
        return -1;
    }
    
    public int peekFront() {//peek at the front item without removing it
        if (!isEmpty()) {
            return queue[front];
        }
        return -1;
    }

    public boolean isEmpty() {//checking if the queue is empty
        return size == 0;
    }

    public boolean isFull() {//checking if the queue is full
        return size == capacity;
    }

    public int getCount() {//getting the current count of elements in the queue
        return size;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the size of the queue: ");
        int size = sc.nextInt();

        LinearQueuetoCircularQueue Q = new LinearQueuetoCircularQueue(size);

        for (int i = 0; i < size; i++) {
            System.out.print("Insert value at index " + i + ": ");
            Q.insert(sc.nextInt());
        }

        System.out.print("Enter a new element to insert: ");
        Q.insert(sc.nextInt());

        System.out.println("Removed: " + Q.remove());

        System.out.print("Enter a new element to insert: ");
        Q.insert(sc.nextInt());

        System.out.print("Enter another element to insert: ");
        Q.insert(sc.nextInt());
        
        System.out.println("Queue is full.");
        
        sc.close();
    }
}