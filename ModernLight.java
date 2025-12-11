// --- Dispositivo Moderno ---
class ModernLight implements ISmartDevice {
    @Override
    public void turnOn() {
        System.out.println("Luz moderna: Encendida e iluminando.");
    }

    @Override
    public void turnOff() {
        System.out.println("Luz moderna: Apagada.");
    }
}
