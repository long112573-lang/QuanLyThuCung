package Quanlythu;

public class Pet {
    private String name;
    private String type;
    private double price;

    public Pet(String name, String type, double price) {
        this.name = name;
        this.type = type;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void display() {
        System.out.println("Thú cưng: " + name );
        System.out.println("Loại: " + type );
        System.out.println("Giá: " + price );
    }
}

