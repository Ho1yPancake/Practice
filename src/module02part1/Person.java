package module02part1;

import java.util.Scanner;

public class Person {
    private String fullName;
    private String birthDate;
    private String phone;
    private String city;
    private String country;
    private String homeAddress;

    // Задание 1: ввод данных о человеке.
    public void input(Scanner scanner) {
        System.out.print("ФИО: "); fullName = scanner.nextLine();
        System.out.print("Дата рождения: "); birthDate = scanner.nextLine();
        System.out.print("Контактный телефон: "); phone = scanner.nextLine();
        System.out.print("Город: "); city = scanner.nextLine();
        System.out.print("Страна: "); country = scanner.nextLine();
        System.out.print("Домашний адрес: "); homeAddress = scanner.nextLine();
    }

    public void output() {
        System.out.println("Человек: " + fullName + " | Дата рождения: " + birthDate
                + " | Телефон: " + phone + " | Город: " + city + " | Страна: " + country
                + " | Домашний адрес: " + homeAddress);
    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getBirthDate() { return birthDate; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public String getHomeAddress() { return homeAddress; }
    public void setHomeAddress(String homeAddress) { this.homeAddress = homeAddress; }
}