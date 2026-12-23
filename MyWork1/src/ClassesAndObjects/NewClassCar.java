package ClassesAndObjects;

public class NewClassCar {
    private final String model;
    static String color;
    private double fuelConsumtion;
    private int volume;
    private int fuelLevel;

    public NewClassCar(String model) {
        this.model = model;
        color = "белый";
        fuelConsumtion = 8;
        volume = 45;
        fuelLevel = 10;
    }

    public void move2(int x1, int y1, int x2, int y2) {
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

    public void refuel2(int liters) {
        fuelLevel = fuelLevel +  liters;
        if (fuelLevel > volume) {
            System.out.println("Прекратить заправку!");
            fuelLevel = volume;
        } else {
            System.out.println("Заправились, теперь у нас " + fuelLevel + " литров.");
        }
    }

    public static void main(String[] args) {
        NewClassCar opel2 = new NewClassCar("Opel");
        NewClassCar.color = "желтый";
        opel2.move2(10,10, 100, 100);
        opel2.refuel2(30);
        opel2.move2(130, 150, 150, 300);
        System.out.println(NewClassCar.color);


        NewClassCar bmw2 = new NewClassCar("BMW");
        bmw2.volume = 60;
        bmw2.move2(0, 0, 500, 300);
        bmw2.refuel2(50);
        bmw2.move2(150, 150, 500, 300);
    }
}
