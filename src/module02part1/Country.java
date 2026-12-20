package module02part1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Country {
    private String countryName;
    private String continent;
    private long population;
    private String phoneCountryCode;
    private String capitalName;
    private List<String> cities = new ArrayList<>();

    // Задание 3: ввод данных о стране и её городах.
    public void input(Scanner scanner) {
        System.out.print("Название страны: "); countryName = scanner.nextLine();
        System.out.print("Название континента: "); continent = scanner.nextLine();

        System.out.print("Количество жителей: ");
        population = Long.parseLong(scanner.nextLine());

        System.out.print("Телефонный код страны: "); phoneCountryCode = scanner.nextLine();
        System.out.print("Название столицы: "); capitalName = scanner.nextLine();

        System.out.print("Количество городов: ");
        int count = Integer.parseInt(scanner.nextLine());

        cities = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            System.out.print("Город " + (i + 1) + ": ");
            cities.add(scanner.nextLine());
        }
    }

    public void output() {
        System.out.println("Страна: " + countryName + " | Континент: " + continent
                + " | Население: " + population + " | Телефонный код: " + phoneCountryCode
                + " | Столица: " + capitalName + " | Города: " + cities);
    }

    public String getCountryName() { return countryName; }
    public void setCountryName(String countryName) { this.countryName = countryName; }
    public String getContinent() { return continent; }
    public void setContinent(String continent) { this.continent = continent; }
    public long getPopulation() { return population; }
    public void setPopulation(long population) {
        if (population < 0) throw new IllegalArgumentException("Население не может быть отрицательным.");
        this.population = population;
    }
    public String getPhoneCountryCode() { return phoneCountryCode; }
    public void setPhoneCountryCode(String phoneCountryCode) { this.phoneCountryCode = phoneCountryCode; }
    public String getCapitalName() { return capitalName; }
    public void setCapitalName(String capitalName) { this.capitalName = capitalName; }
    public List<String> getCities() { return new ArrayList<>(cities); }
    public void setCities(List<String> cities) { this.cities = new ArrayList<>(cities); }
}