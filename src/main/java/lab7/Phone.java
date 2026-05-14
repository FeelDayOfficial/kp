package lab7;

public class Phone {

    // унікальний ідентифікатор телефону
    private int id;

    // модель телефону
    private String model;

    // обсяг пам’яті (ГБ)
    private int storage;

    // конструктор з усіма параметрами
    public Phone(int id, String model, int storage) {
        this.id = id;
        this.model = model;
        this.storage = storage;
    }

    // геттер id
    public int getId() {
        return id;
    }

    // геттер model
    public String getModel() {
        return model;
    }

    // геттер storage
    public int getStorage() {
        return storage;
    }

    // перевизначений toString()
    @Override
    public String toString() {
        return "Phone{" +
                "id=" + id +
                ", model='" + model + '\'' +
                ", storage=" + storage +
                '}';
    }
}