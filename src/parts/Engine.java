package parts;

public class Engine {
    // Diesel, gasoline, electric, hybrid
    private String type; 
    // Horsepower of the engine
    private int horsepower;

    public Engine(String type, int horsepower) {
        setType(type);
        setHorsepower(horsepower);
    }
    
    public void setType(String type) {
        // Precondition: type must be one of the valid engine types
        if (type == null || type.isEmpty()) {
            throw new IllegalArgumentException("Invalid engine type");
        }

        //trim and then to lower case to ensure case insensitivity and remove leading/trailing spaces
        type = type.trim().toLowerCase();

        if (!type.equals("diesel") &&
            !type.equals("gasoline") &&
            !type.equals("electric") &&
            !type.equals("hybrid")) {
            throw new IllegalArgumentException("Invalid engine type");
        }

        // Postcondition: type is set to the provided value
        this.type = type;
    }
    
    public String getType() {
        return type;
    }

    public void setHorsepower(int horsepower) {
        // Precondition: horsepower must be non-negative
        if (horsepower < 0) {
            throw new IllegalArgumentException("Horsepower cannot be negative");
        }

        // Postcondition: horsepower is set to the provided value
        this.horsepower = horsepower;
    }

    public int getHorsepower() {
        return horsepower;
    }

    @Override
    public String toString() {
        return "Engine [type=" + type + ", horsepower=" + horsepower + "]";
    }
}
