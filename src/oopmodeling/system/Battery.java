package oopmodeling.system;

public class Battery {
    private int capacity;   // en mAh
    private int level;      // de 0 a 100 (%)

    public Battery(int capacity) {
        this.capacity = capacity;
        this.level = 100;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getLevel() {
        return level;
    }

    public boolean isEmpty() {
        return level == 0;
    }

    public String discharge(int amount) {
        if (amount < 0) {
            return "Cantidad no válida";
        }
        level = Math.max(0, level - amount);
        return "Batería al " + level + "%";
    }

    public String charge(int amount) {
        if (amount < 0) {
            return "Cantidad no válida";
        }
        level = Math.min(100, level + amount);
        return "Batería al " + level + "%";
    }
}