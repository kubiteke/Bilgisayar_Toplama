package wt.computer.hardware;

import wt.computer.hardware.base.Base;

public class Disk extends Base {

    private int memory;
    private String type;

    public Disk(String brand, String model, int memory, String type) {
        super(brand, model);
        this.memory = memory;
        this.type = type;
    }


    public int getMemory() {
        return memory;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Disk{" +
                "memory=" + memory +
                ", type='" + type + '\'' +
                ", brand='" + getBrand() + '\'' +
                ", model='" + getModel() + '\'' +
                '}';
    }
}
