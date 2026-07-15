import parts.Engine;
import parts.Wheel;

public class Car {
    private Engine engine;
    private Wheel[] wheels;

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        if (engine == null) {
            throw new IllegalArgumentException("Engine cannot be null");
        }
        this.engine = engine;
    }

    public Wheel[] getWheels() {
        return wheels;
    }

    public void setWheels(Wheel[] wheels) {
        if (wheels == null || wheels.length == 0) {
            throw new IllegalArgumentException("Wheels cannot be null or empty");
        }
        this.wheels = wheels;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Car [engine=").append(engine).append(", wheels=[");
        for (int i = 0; i < wheels.length; i++) {
            sb.append(wheels[i]);
            if (i < wheels.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]]");
        return sb.toString();
    }
}
