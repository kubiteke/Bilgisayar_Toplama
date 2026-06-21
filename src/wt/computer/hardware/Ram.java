package wt.computer.hardware;

import wt.computer.hardware.base.Base;

public class Ram extends Base {
    private int memory;
    private int speed;
    private String version;

    public Ram(int memory, int speed, String brand, String version,String model) {
        super(brand,model);
        this.memory = memory;
        this.speed = speed;
        this.version = version;

    }

    public int getMemory() {
        return memory;
    }

    public int getSpeed() {
        return speed;
    }

    public String getVersion() {
        return version;
    }

    @Override
    public String toString() {
        return "Ram{" +
                "memory=" + memory +
                ", speed=" + speed +
                ", brand='" + getBrand() + '\'' +
                ", model='" + getModel() + '\'' +
                ", version='" + version + '\'' +
                '}';
    }
}
