package Quanlythu;

import java.util.ArrayList;

public class PetOrder {
    private Customer customer;
    private ArrayList<Pet> pets;
    private static final double CARE_FEE = 200000;

    public PetOrder(Customer customer) {
        this.customer = customer;
        this.pets = new ArrayList<>();
    }

    public void addPet(Pet pet) {
        if (pets.size() >= 2) {
            System.out.println("Lưu Ý : Không được mua quá 2 thú cưng!");
        } else {
            pets.add(pet);
        }
    }

    public double getTotalPrice() {
        double total = 0;
        for (Pet pet : pets) {
            total += pet.getPrice() + CARE_FEE;
        }
        return total;
    }

    public void displayOrder() {
        customer.display();
        System.out.println("----> Danh sách thú cưng <----");
        for (Pet pet : pets) {
            pet.display();
            System.out.println("Phí chăm sóc: " + CARE_FEE);
        }
        System.out.println("-> Tổng tiền: " + getTotalPrice());
    }
}

