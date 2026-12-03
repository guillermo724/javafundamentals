package oopmodeling.system;

public class Main {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[OK]    " + name);
        } else {
            failed++;
            System.out.println("[FALLO] " + name);
        }
    }

    public static void main(String[] args) {
        Smartphone phone = new Smartphone("Samsung", "Galaxy S24", 4000);

        // Estado inicial
        check("El móvil empieza apagado", !phone.isOn());
        check("La batería empieza al 100%", phone.getBatteryLevel() == 100);

        // Encender y apagar
        System.out.println(phone.turnOn());
        check("turnOn() enciende el móvil", phone.isOn());
        System.out.println(phone.turnOff());
        check("turnOff() apaga el móvil", !phone.isOn());

        // Usar una app con el móvil apagado
        check("No se puede usar una app apagado",
              phone.useApp("YouTube", 60).equals("El móvil está apagado"));

        // Uso normal: 60 min -> 30%
        phone.turnOn();
        System.out.println(phone.useApp("YouTube", 60));
        check("60 min de uso gastan 30% de batería", phone.getBatteryLevel() == 70);

        // Agotar la batería: se apaga solo
        System.out.println(phone.useApp("Juego", 200));
        check("La batería llega a 0%", phone.getBatteryLevel() == 0);
        check("El móvil se apaga al agotar la batería", !phone.isOn());
        check("No se puede encender sin batería",
              phone.turnOn().equals("No se puede encender: batería agotada"));

        // Cargar y volver a encender
        System.out.println(phone.charge(50));
        check("Cargar 50 min sube la batería al 50%", phone.getBatteryLevel() == 50);
        phone.turnOn();
        check("Con batería se puede volver a encender", phone.isOn());

        // La carga no supera el 100%
        phone.charge(500);
        check("La batería no supera el 100%", phone.getBatteryLevel() == 100);

        // Batería usada directamente
        Battery battery = new Battery(5000);
        check("Battery guarda su capacidad", battery.getCapacity() == 5000);
        check("discharge() con valor negativo es rechazado",
              battery.discharge(-5).equals("Cantidad no válida"));

        System.out.println("\nResultado: " + passed + " correctos, " + failed + " fallidos");
    }
}