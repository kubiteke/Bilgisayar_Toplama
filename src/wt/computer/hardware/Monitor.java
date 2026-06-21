package wt.computer.hardware;

import wt.computer.hardware.base.Base;

public class Monitor extends Base {
    private String resolution;
    private double size;
    private boolean isCurved;

    public Monitor(String brand, String model, String resolution, double size, boolean isCurved) {
        super(brand, model);
        this.resolution = resolution;
        this.size = size;
        this.isCurved = isCurved;
    }

    public String getResolution() {
        return resolution;
    }

    public double getSize() {
        return size;
    }

    public boolean isCurved() {
        return isCurved;
    }

    @Override
    public String toString() {
        return "Monitor{" +
                "resolution='" + resolution + '\'' +
                ", size=" + size +
                ", isCurved=" + isCurved +
                ", brand='" + getBrand() + '\'' +
                ", model='" + getModel() + '\'' +
                '}';
    }
}
