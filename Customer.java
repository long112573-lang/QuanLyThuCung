package Quanlythu;

public class Customer {
    private String name;
    private String phone;

    public Customer(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    public void display() {
        System.out.println("Khách hàng: " + name);
        System.out.println("Số điện thoai: " + phone);
    }
}

