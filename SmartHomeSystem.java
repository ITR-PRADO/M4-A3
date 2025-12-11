import java.util.ArrayList;
import java.util.List;

public class SmartHomeSystem {
    public static void main(String[] args) {
        // 1. Solución con Adapter: Ahora todos los dispositivos comparten la misma interfaz.
        System.out.println("--- Demostración del Adaptador ---");
        List<ISmartDevice> devices = new ArrayList<>();
        devices.add(new ModernLight());
        devices.add(new OldVintageLampAdapter(new OldVintageLamp())); // Adaptamos la lámpara vieja

        System.out.println("-> Encendiendo todo...");
        for (ISmartDevice device : devices) {
            device.turnOn(); // ¡Sin más if/else!
        }

        System.out.println("-> Apagando todo...");
        for (ISmartDevice device : devices) {
            device.turnOff();
        }

        // 2. Solución con Facade: El cliente solo interactúa con un objeto simple.
        System.out.println("\n--- Demostración de la Fachada ---");
        HomeTheaterFacade facade = new HomeTheaterFacade(new ModernLight(), new SmartTV(), new AudioSystem());
        facade.startMovieMode();
        facade.stopMovieMode();

        // 3. Solución con Decorator: Añadiendo funcionalidad dinámicamente.
        System.out.println("\n--- Demostración del Decorator ---");
        ISmartDevice lightWithLogging = new LoggingDecorator(new ModernLight());
        System.out.println("-> Probando luz con logging:");
        lightWithLogging.turnOn();
        lightWithLogging.turnOff();

        System.out.println("\n-> Probando lámpara adaptada con logging:");
        ISmartDevice lampWithLogging = new LoggingDecorator(new OldVintageLampAdapter(new OldVintageLamp()));
        lampWithLogging.turnOn();
        lampWithLogging.turnOff();
    }
}
// Dummy classes to make the code runnable
interface ISmartDevice {
    void turnOn();
    void turnOff();
}

class ModernLight implements ISmartDevice {
    @Override
    public void turnOn() {
        System.out.println("Modern light turned ON");
    }

    @Override
    public void turnOff() {
        System.out.println("Modern light turned OFF");
    }
}

class OldVintageLamp {
    public void ignite() {
        System.out.println("Old vintage lamp ignited");
    }
    public void extinguish() {
        System.out.println("Old vintage lamp extinguished");
    }
}

class SmartTV {
    public void turnOn() {
        System.out.println("Smart TV turned ON");
    }
    public void setChannel(int channel) {
        System.out.println("Smart TV set to channel " + channel);
    }
}

class AudioSystem {
    public void turnOn() {
        System.out.println("Audio system turned ON");
    }
    public void setVolume(int volume) {
        System.out.println("Audio system volume set to " + volume);
    }
}
