/**
 * Клас Flower описує квітку з назвою та ціною
 */
public class Flower {
    private String name;
    private double price;

    /**
     * Конструктор для створення квітки
     *
     * @param name  назва квітки
     * @param price ціна квітки
     */
    public Flower(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Flower)) return false;
        Flower other = (Flower) obj;
        return name.equals(other.name) && Double.compare(price, other.price) == 0;
    }

    @Override
    public int hashCode() {
        return name.hashCode() + Double.hashCode(price);
    }

    @Override
    public String toString() {
        return "Flower{name='" + name + "', price=" + price + "}";
    }
}
