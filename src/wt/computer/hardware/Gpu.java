package wt.computer.hardware;

import wt.computer.hardware.base.Base;

public class Gpu extends Base {
    private String memory;
    private double coreSpeed;
    private int coreCount;
    private int cudaCore;

    public Gpu(String brand, String model, String memory, double coreSpeed, int coreCount, int cudaCore) {
        super(brand, model);
        this.memory = memory;
        this.coreSpeed = coreSpeed;
        this.coreCount = coreCount;
        this.cudaCore = cudaCore;
    }

    public String getMemory() {
        return memory;
    }

    public double getCoreSpeed() {
        return coreSpeed;
    }

    public int getCoreCount() {
        return coreCount;
    }

    public int getCudaCore() {
        return cudaCore;
    }

    @Override
    public String toString() {
        return "Gpu{" +
                "memory='" + memory + '\'' +
                ", brand='" + getBrand() + '\'' +
                ", model='" + getModel() + '\'' +
                ", coreSpeed=" + coreSpeed +
                ", coreCount=" + coreCount +
                ", cudaCore=" + cudaCore +
                '}';
    }
}
