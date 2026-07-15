package parts;

public class Wheel {
    private double size; // Size of the wheel in inches
    private double pressure; // Pressure of the wheel in PSI

    public Wheel(double size, double pressure) {
        setSize(size);
        setPressure(pressure);
    }

    public void setSize(double size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Wheel size must be positive");
        }
        this.size = size;
    }

    public double getSize() {
        return size;
    }

    public void setPressure(double pressure) {
        if (pressure <= 0) {
            throw new IllegalArgumentException("Wheel pressure must be positive");
        }
        this.pressure = pressure;
    }

    public double getPressure() {
        return pressure;
    }

    @Override
    public String toString() {
        return "Wheel [size=" + size + ", pressure=" + pressure + "]";
    }
}
