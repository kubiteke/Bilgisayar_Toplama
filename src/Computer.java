import wt.computer.hardware.*;
import java.util.Arrays;

public class Computer {
    private Cpu cpu;
    private Ram[] rams;
    private Motherboard motherboard;
    private Disk[] disks;
    private Gpu[] gpus;
    private Cooler cpuCooler;
    private Power power;
    private Mouse mouse;
    private Keyboard keyboard;
    private Monitor[] monitors;

    public Computer(Cpu cpu, Ram[] rams, Motherboard motherboard, Disk[] disks, Gpu[] gpus, Cooler cpuCooler, Power power, Mouse mouse, Keyboard keyboard, Monitor[] monitors) {
        this.cpu = cpu;
        this.rams = rams;
        this.motherboard = motherboard;
        this.disks = disks;
        this.gpus = gpus;
        this.cpuCooler = cpuCooler;
        this.power = power;
        this.mouse = mouse;
        this.keyboard = keyboard;
        this.monitors = monitors;
    }

    public Cpu getCpu() {
        return cpu;
    }

    public Ram[] getRams() {
        return rams;
    }

    public Motherboard getMotherboard() {
        return motherboard;
    }

    public Disk[] getDisks() {
        return disks;
    }

    public Gpu[] getGpus() {
        return gpus;
    }

    public Cooler getCpuCooler() {
        return cpuCooler;
    }

    public Power getPower() {
        return power;
    }

    public Mouse getMouse() {
        return mouse;
    }

    public Keyboard getKeyboard() {
        return keyboard;
    }

    public Monitor[] getMonitors() {
        return monitors;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Computer{");
        if (cpu != null) {
            sb.append(cpu);
        }

        if (rams != null) {
            sb.append(Arrays.toString(rams));
        }

        if(motherboard != null) {
            sb.append(motherboard);
        }

        if (disks != null) {
            sb.append(Arrays.toString(disks));
        }

        if (gpus != null) {
            sb.append(Arrays.toString(gpus));
        }
        if (cpuCooler != null) {
            sb.append(cpuCooler);
        }

        if (power != null) {
            sb.append(power);
        }

       if (mouse != null) {
           sb.append(mouse);
       }

       if (keyboard != null) {
           sb.append(keyboard);
       }

       if (monitors != null) {
           sb.append(Arrays.toString(monitors));
       }


        sb.append('}');

        return sb.toString();
    }
}
