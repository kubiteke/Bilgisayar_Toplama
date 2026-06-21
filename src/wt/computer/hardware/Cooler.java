package wt.computer.hardware;

import wt.computer.hardware.base.Base;
import wt.computer.hardware.enums.CoolerType;

public class Cooler extends Base {
    private CoolerType coolerType;
    private int width;
    private int height;
    private int length;

    public Cooler(String brand, String model, CoolerType coolerType, int width, int height, int length) {
        super(brand, model);
        this.coolerType = coolerType;
        this.width = width;
        this.height = height;
        this.length = length;
    }

    public CoolerType getCoolerType() {
        return coolerType;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getLength() {
        return length;
    }

    @Override
    public String toString() {
        return "Cooler{" +
                "coolerType=" + coolerType +
                ", width=" + width +
                ", height=" + height +
                ", length=" + length +
                ", brand='" + getBrand() + '\'' +
                ", model='" + getModel() + '\'' +
                '}';
    }
}
