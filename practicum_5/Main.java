package practicum_5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

// Абстрактный базовый класс.
// Реализует Comparable, чтобы объекты можно было сортировать стандартными средствами Java.
abstract class CelestialBody implements Comparable<CelestialBody> {
    private final String name;

    public CelestialBody(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название небесного тела не должно быть пустым");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double getGravity();

    // Естественный порядок: по возрастанию гравитации, затем по имени.
    @Override
    public int compareTo(CelestialBody other) {
        Objects.requireNonNull(other, "other");

        int byGravity = Double.compare(this.getGravity(), other.getGravity());
        if (byGravity != 0) {
            return byGravity;
        }
        return this.getName().compareTo(other.getName());
    }
}

// Планета
class Planet extends CelestialBody {
    private final double gravity;

    public Planet(String name, double gravity) {
        super(name);
        if (gravity <= 0) {
            throw new IllegalArgumentException("Ускорение должно быть > 0");
        }
        this.gravity = gravity;
    }

    @Override
    public double getGravity() {
        return gravity;
    }

    @Override
    public String toString() {
        return "Планета: " + getName() + ", g = " + gravity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Planet planet = (Planet) o;
        return Double.compare(planet.gravity, gravity) == 0
                && Objects.equals(getName(), planet.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), gravity);
    }
}

// Спутник
class Moon extends CelestialBody {
    private final double gravity;
    private final String parentPlanet;

    public Moon(String name, double gravity, String parentPlanet) {
        super(name);
        if (gravity <= 0) {
            throw new IllegalArgumentException("Ускорение должно быть > 0");
        }
        if (parentPlanet == null || parentPlanet.isBlank()) {
            throw new IllegalArgumentException("Название планеты-родителя не должно быть пустым");
        }
        this.gravity = gravity;
        this.parentPlanet = parentPlanet;
    }

    @Override
    public double getGravity() {
        return gravity;
    }

    @Override
    public String toString() {
        return "Спутник: " + getName() + " (планеты " + parentPlanet + "), g = " + gravity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Moon moon = (Moon) o;
        return Double.compare(moon.gravity, gravity) == 0
                && Objects.equals(getName(), moon.getName())
                && Objects.equals(parentPlanet, moon.parentPlanet);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), gravity, parentPlanet);
    }
}

// Маятник
class Pendulum {
    private final double length;

    public Pendulum(double length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Длина должна быть больше нуля");
        }
        this.length = length;
    }

    public double getLength() {
        return length;
    }

    // Полиморфный расчёт периода: T = 2π√(L/g)
    public double calculatePeriod(CelestialBody body) {
        if (body == null) {
            throw new IllegalArgumentException("Небесное тело не задано");
        }
        return 2 * Math.PI * Math.sqrt(length / body.getGravity());
    }
}

// Главный класс
public class example_3 {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("--- Демонстрация ООП + Comparable ---");

        // Общий тип: список CelestialBody
        List<CelestialBody> bodies = new ArrayList<>();
        bodies.add(new Planet("Земля", 9.81));
        bodies.add(new Moon("Луна", 1.62, "Земля"));
        bodies.add(new Planet("Юпитер", 24.79));

        System.out.println("\n1. Небесные тела до сортировки:");
        printBodiesWithPeriod(bodies);

        // Стандартная сортировка через compareTo
        Collections.sort(bodies);

        System.out.println("\n2. После сортировки по возрастанию гравитации:");
        printBodiesWithPeriod(bodies);

        System.out.println("\n3. Проверка equals и hashCode:");
        Planet earth1 = new Planet("Земля", 9.81);
        Planet earth2 = new Planet("Земля", 9.81);
        Moon moon = new Moon("Луна", 1.62, "Земля");

        System.out.println("earth1.equals(earth2): " + earth1.equals(earth2));
        System.out.println("hashCode earth1 == earth2: " + (earth1.hashCode() == earth2.hashCode()));
        System.out.println("earth1.equals(moon): " + earth1.equals(moon));

        System.out.println("\n--- Интерактивный расчет ---");
        runInteractiveMode();
    }

    // Обход списка через общий тип CelestialBody
    private static void printBodiesWithPeriod(List<CelestialBody> bodies) {
        Pendulum oneMeterPendulum = new Pendulum(1.0);

        for (CelestialBody body : bodies) {
            double period = oneMeterPendulum.calculatePeriod(body);
            System.out.printf("%s -> Период: %.3f сек%n", body, period);
        }
    }

    public static void runInteractiveMode() {
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Выберите пункт меню: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число.\n");
                continue;
            }

            switch (choice) {
                case 1:
                    performCalculation();
                    break;
                case 2:
                    printAboutProgram();
                    break;
                case 3:
                    printAboutDeveloper();
                    break;
                case 0:
                    running = false;
                    System.out.println("Выход. До свидания!");
                    break;
                default:
                    System.out.println("Ошибка: нет такого пункта.\n");
            }
        }
    }

    private static void performCalculation() {
        try {
            System.out.println("\n--- Расчёт периода ---");

            System.out.print("Введите длину нити (м): ");
            double length = Double.parseDouble(scanner.nextLine().trim());

            Pendulum pendulum = new Pendulum(length);

            System.out.print("Где считаем? (Земля / Луна / Юпитер): ");
            String planetName = scanner.nextLine().trim();

            CelestialBody selectedBody = createBodyByName(planetName);
            double period = pendulum.calculatePeriod(selectedBody);

            System.out.printf("Период колебаний: %.3f сек%n", period);

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: некорректный формат числа.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static CelestialBody createBodyByName(String name) {
        if (name.equalsIgnoreCase("Земля")) {
            return new Planet("Земля", 9.81);
        }
        if (name.equalsIgnoreCase("Луна")) {
            return new Moon("Луна", 1.62, "Земля");
        }
        if (name.equalsIgnoreCase("Юпитер")) {
            return new Planet("Юпитер", 24.79);
        }
        throw new IllegalArgumentException("неизвестная планета: " + name);
    }

    public static void printMenu() {
        System.out.println("МЕНЮ");
        System.out.println("1 - Выполнить расчёт");
        System.out.println("2 - Информация о программе");
        System.out.println("3 - Информация о разработчике");
        System.out.println("0 - Выход");
    }

    public static void printAboutProgram() {
        System.out.println("\n--- О программе ---");
        System.out.println("Программа считает период колебаний математического маятника.");
        System.out.println("Использует ООП: абстрактный класс CelestialBody и Comparable.");
        System.out.println("Сортировка небесных тел выполняется по возрастанию гравитации.\n");
    }

    public static void printAboutDeveloper() {
        System.out.println("\n--- О разработчике ---");
        System.out.println("Студент: Гулаков Н.А.");
        System.out.println("Группа: РИ-250911");
        System.out.println("Лабораторная работа №3\n");
    }
}
