package Quanlythu;

public class Main {
    public static void main(String[] args) {
        Customer c1 = new Customer("Nguyễn Khắc Long", "0123456789");

        Pet p1 = new Pet("Cún", "Chó", 3000000);
        Pet p2 = new Pet("Dola", "Mèo", 2500000);

        PetOrder order = new PetOrder(c1);

        order.addPet(p1);
        order.addPet(p2);

        order.displayOrder();
    }
}

