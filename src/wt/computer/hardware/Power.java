package wt.computer.hardware;

import wt.computer.hardware.base.Base;

public class Power extends Base {
    private int voltage;
    private int current;
    private boolean fuse;

    public Power(String brand, String model, int voltage, int current, boolean fuse) {
        super(brand, model);
        this.voltage = voltage;
        this.current = current;
        this.fuse = fuse;
    }

    public int getVoltage() {
        return voltage;
    }

    public int getCurrent() {
        return current;
    }

    public boolean isFuse() {
        return fuse;
    }

    @Override
    public String toString() {
        return "Power{" +
                "voltage=" + voltage +
                ", current=" + current +
                ", fuse=" + fuse +
                ", brand='" + getBrand() + '\'' +
                ", model='" + getModel() + '\'' +
                '}';
    }
}
