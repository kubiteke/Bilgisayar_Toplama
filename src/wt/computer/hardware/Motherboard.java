package wt.computer.hardware;

import wt.computer.hardware.base.Base;

public class Motherboard extends Base {

    private int busSpeed;

    public Motherboard(String brand, String model, int busSpeed) {
        super(brand, model);
        this.busSpeed = busSpeed;
    }

    @Override
    public String toString() {
        return "Motherboard{" +
                "busSpeed=" + busSpeed +
                ", brand='" + getBrand() + '\'' +
                ", model='" + getModel() + '\'' +
                '}';
    }
}
