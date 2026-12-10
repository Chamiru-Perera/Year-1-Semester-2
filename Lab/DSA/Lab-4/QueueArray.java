public class QueueArray {
    private int[] que;
    private int maxSize, rear, front, nItems;

    public QueueArray(int s){
        maxSize = s;
        que = new int[maxSize];
        front = 0;
        rear = -1;
        nItems = 0;
    }

    public void insert(int item){
        if(rear == maxSize-1)
            System.out.println("Queue is full");
        else{
            que[++rear] = item;
            nItems++;
        }

    }

    public int remove(){
        if (nItems == 0){
            System.out.println("Queue is Empty");
            return -99;
        }
        else {
            nItems--;
            return que[front++];
        }
    }

    public int peekFront() {
        if (nItems == 0) {
            System.out.println("Queue is Empty");
            return -99;
        } else {
            return que[front];
        }
    }

    public boolean isEmpty(){
        return(nItems == 0);
    }

    public boolean isFull(){
        return(nItems == maxSize);
    }

    public int getCount(){
        return nItems;
    }

    public void displayQue(){
        System.out.print("Queue elements: ");
        for(int i=0;i<nItems;i++){
            System.out.print(que[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        QueueArray q1 = new QueueArray(5);

        q1.insert(10);
        q1.insert(20);
        q1.insert(30);
        q1.displayQue();

        System.out.println("Removed: "+ q1.remove());
        q1.displayQue();

        System.out.println("Front Element: "+ q1.peekFront());

        System.out.println("Queue Count: "+ q1.nItems);


    }
}