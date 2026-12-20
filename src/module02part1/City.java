package module02part1;

import java.util.Scanner;

public class City {
    private String cityName;
    private String regionName;
    private String countryName;
    private long population;
    private String postalCode;
    private String phoneAreaCode;

    // Задание 2: ввод данных о городе.
    public void input(Scanner scanner) {
        System.out.print("Название города: "); cityName = scanner.nextLine();
        System.out.print("Название региона: "); regionName = scanner.nextLine();
        System.out.print("Название страны: "); countryName = scanner.nextLine();
        System.out.print("Количество жителей: ");
        population = Long.parseLong(scanner.nextLine());
        System.out.print("Почтовый индекс: "); postalCode = scanner.nextLine();
        System.out.print("Телефонный код города: "); phoneAreaCode = scanner.nextLine();
    }

    public void output() {
        System.out.println("Город: " + cityName + " | Регион: " + regionName
                + " | Страна: " + countryName + " | Население: " + population
                + " | Почтовый индекс: " + postalCode + " | Телефонный код: " + phoneAreaCode);
    }

    public String getCityName() { return cityName; }
    public void setCityName(String cityName) { this.cityName = cityName; }
    public String getRegionName() { return regionName; }
    public void setRegionName(String regionName) { this.regionName = regionName; }
    public String getCountryName() { return countryName; }
    public void setCountryName(String countryName) { this.countryName = countryName; }
    public long getPopulation() { return population; }
    public void setPopulation(long population) {
        if (population < 0) throw new IllegalArgumentException("Население не может быть отрицательным.");
        this.population = population;
    }
    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
    public String getPhoneAreaCode() { return phoneAreaCode; }
    public void setPhoneAreaCode(String phoneAreaCode) { this.phoneAreaCode = phoneAreaCode; }
}