package lab4;

public class Box<T> {

    private T data;

    public Box() {
    }

    public Box(T data) {
        this.data = data;
    }

    public void setValue(T data) {
        this.data = data;
    }

    public T getValue() {
        return data;
    }

    @Override
    public String toString() {
        return "Box містить: " + data;
    }
}