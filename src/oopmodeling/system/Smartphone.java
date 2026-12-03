package oopmodeling.system;

public class Smartphone {
    private String brand;
    private String model;
    private boolean on;
    private Battery battery;

    // Composición: el Smartphone crea su propia Battery.
    // Si el Smartphone desaparece, su Battery desaparece con él.
    public Smartphone(String brand, String model, int batteryCapacity) {
        this.brand = brand;
        this.model = model;
        this.on = false;
        this.battery = new Battery(batteryCapacity);
    }

    public boolean isOn() {
        return on;
    }

    public int getBatteryLevel() {
        return battery.getLevel();
    }

    public String turnOn() {
        if (battery.isEmpty()) {
            return "No se puede encender: batería agotada";
        }
        on = true;
        return brand + " " + model + " encendido";
    }

    public String turnOff() {
        on = false;
        return brand + " " + model + " apagado";
    }

    public String useApp(String app, int minutes) {
        if (!on) {
            return "El móvil está apagado";
        }
        battery.discharge(minutes / 2);   // 2 minutos de uso = 1% de batería
        if (battery.isEmpty()) {
            on = false;
            return "Usando " + app + "... batería agotada, el móvil se ha apagado";
        }
        return "Usando " + app + " durante " + minutes + " min. Batería al " + battery.getLevel() + "%";
    }

    public String charge(int minutes) {
        return "Cargando " + minutes + " min. " + battery.charge(minutes);
    }
}