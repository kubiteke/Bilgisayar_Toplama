package wt.computer.hardware;

import wt.computer.hardware.base.Base;
import wt.computer.hardware.enums.KeyboardType;

import java.awt.event.KeyAdapter;

public class Keyboard extends Base {
    private int width;
    private int length;
    private KeyboardType keyboardType;

    public Keyboard(String brand, String model, int width, int length, KeyboardType keyboardType) {
        super(brand, model);
        this.width = width;
        this.length = length;
        this.keyboardType = keyboardType;
    }

    public int getWidth() {
        return width;
    }

    public int getLength() {
        return length;
    }

    public KeyboardType getKeyboardType() {
        return keyboardType;
    }

    @Override
    public String toString() {
        return "Keyboard{" +
                "width=" + width +
                ", length=" + length +
                ", keyboardType=" + keyboardType +
                ", brand='" + getBrand() + '\'' +
                ", model='" + getModel() + '\'' +
                '}';
    }
}
