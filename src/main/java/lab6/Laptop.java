package lab6;

public class Laptop {

    // Унікальний ідентифікатор ноутбука
    private int id;

    // Бренд виробника (Dell, HP, Lenovo і т.д.)
    private String brand;

    // Обсяг оперативної пам’яті (у GB)
    private int ram;

    public Laptop(int id, String brand, int ram) {
        this.id = id;
        this.brand = brand;
        this.ram = ram;
    }

    // Повертає id ноутбука
    public int getId() {
        return id;
    }

    // Повертає назву бренду
    public String getBrand() {
        return brand;
    }

    // Повертає кількість RAM
    public int getRam() {
        return ram;
    }

    @Override
    public String toString() {
        return "Laptop{id=" + id +
                ", brand='" + brand + '\'' +
                ", ram=" + ram + "GB}";
    }
}