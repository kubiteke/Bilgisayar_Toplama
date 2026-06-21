import wt.computer.hardware.*;
import wt.computer.hardware.enums.CoolerType;
import wt.computer.hardware.enums.KeyboardType;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      Cpu cpu1 = new Cpu("AMD","3700",3,2);

      Ram[] rams = new Ram[2];
      rams[0]=new Ram(32,1300,"Kingston","0.1","XX1");
      rams[1]=new Ram(32,1300,"Kingston","0.1","XX1");

      Motherboard motherboard1 = new Motherboard("ASUS","X7",4000);

      Disk[] disks = new Disk[2];
      disks[0] =new Disk("WD","3700",32000,"SSD");
      disks[1] =new Disk("WD","3200",2000,"MV.2");

      Gpu[] gpus = new Gpu[1];
      gpus[0] =new Gpu("NVIDIA","GEFORCE","16GB",5600.00,2,5000);

      Cooler cooler1 = new Cooler("Thermalright","XX5", CoolerType.LIQUID,100,10,50);

      Power power1 = new Power("ASUS","ABC",1200,6,true);

      Mouse mouse1= new Mouse("LogiTech","Model1",16000,true);

      Keyboard keyboard1 =new Keyboard("LogiTech","Mode1",60,30, KeyboardType.Q_TYPE);

      Monitor[] monitors = new Monitor[1];

      monitors[0] = new Monitor("Excalibur","XXX","4K",34.00,true);




        Computer computer1 = new Computer(null,rams,motherboard1,disks,gpus,cooler1,power1,mouse1,keyboard1,monitors);

        System.out.println(computer1);
    }
}