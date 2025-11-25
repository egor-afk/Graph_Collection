package Graph;

public class Queue {
    private Vertex<?>[] queue;
    private int head;
    private int tail;

    public Queue(int size){
        queue = new Vertex[size];
        head = 0;
        tail = 0;
    }
    public void enqueue(Vertex<?> vertex){
        queue[tail] = vertex;
        if(tail == queue.length - 1){
            tail = 0;
        } else{
            tail++;
        }
    }
    public Vertex<?> dequeue(){
        Vertex<?> vertex = queue[head];
        if(head == queue.length - 1){
            head = 0;
        } else{
            head++;
        }
        return vertex;
    }
    public boolean isEmpty(){
        return head == tail;
    }
}
