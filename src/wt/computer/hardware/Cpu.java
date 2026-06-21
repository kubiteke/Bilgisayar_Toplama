package wt.computer.hardware;

import wt.computer.hardware.base.Base;

public class Cpu extends Base {

    private int speed;
    private int core;

    public Cpu(String brand, String model, int speed, int core) {
        super(brand, model);
        this.speed = speed;
        this.core = core;
    }

   public int getSpeed() {
        return speed;
    }

    public int getCore() {
        return core;
    }

    @Override
    public String toString() {
        return "Cpu{" +
                "brand='" + getBrand() + '\'' +
                ", model='" + getModel() + '\'' +
                ", speed=" + speed +
                ", core=" + core +
                '}';
    }
}
