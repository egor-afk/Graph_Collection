package Graph;

public class Vertex<T> {
    private final T number;
    private byte color;
    private int distance = 0;

    public Vertex(T number){
        this.number = number;
    }

    public T getNumber(){
        return number;
    }

    public void setColor(byte color){
        this.color = color;
    }

    public byte getColor(){
        return color;
    }

    public void setDistance(int distance){ this.distance = distance; }

    public int getDistance(){ return distance; }
}
