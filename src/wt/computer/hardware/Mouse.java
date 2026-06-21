package wt.computer.hardware;

import wt.computer.hardware.base.Base;

public class Mouse extends Base {
    private int dpi;
    private boolean isWireless;

    public Mouse(String brand, String model, int dpi, boolean isWireless) {
        super(brand, model);
        this.dpi = dpi;
        this.isWireless = isWireless;
    }

    public int getDpi() {
        return dpi;
    }

    public boolean isWireless() {
        return isWireless;
    }

    @Override
    public String toString() {
        return "Mouse{" +
                "dpi=" + dpi +
                ", isWireless=" + isWireless +
                ", brand='" + getBrand() + '\'' +
                ", model='" + getModel() + '\'' +
                '}';
    }
}
