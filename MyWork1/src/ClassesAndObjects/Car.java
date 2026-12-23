package ClassesAndObjects;

public class Car {
    String model;
    String color;
    double fuelConsumtion;
    int volume;
    int fuelLevel;

    public void move(int x1, int y1, int x2, int y2) {
        double path = Math.sqrt( Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        fuelLevel = (int) (fuelLevel - (path / 100 * fuelConsumtion));
        if (fuelLevel <= 0) {
            System.out.println("\nAвтомобиль марки: " + model + " требует заправки!");
            fuelLevel = 0;
        } else {
            System.out.println("\nАвтомобиль марки: " + model);
            System.out.println("проехал: " + path + " км");
            System.out.println("осталось бензина: " + fuelLevel + " л");
        }
    }

    public void refuel(int liters) {
        fuelLevel = fuelLevel +  liters;
        if (fuelLevel > volume) {
            System.out.println("Прекратить заправку!");
            fuelLevel = volume;
        } else {
            System.out.println("Заправились, теперь у нас " + fuelLevel + " литров.");
        }
    }

    public static void main(String[] args) {
        System.out.println("=============== первая машина");
        Car opel = new Car();
        opel.model = "Opel";
        opel.color = "White";
        opel.volume = 45;
        opel.fuelLevel = 15;
        opel.fuelConsumtion = 8;
        opel.move(10, 10, 140, 130);

        System.out.println("\n=============== вторая машина\n");

        Car bmw = new Car();
        bmw.model = "BMW";
        bmw.color = "Black";
        bmw.volume = 60;
        bmw.fuelLevel = 50;
        bmw.fuelConsumtion = 12;

        bmw.move(5, 8, 60, 70);
        bmw.refuel(40);
        opel.refuel(40);
        bmw.move(150, 150, 500, 300);
    }

}
