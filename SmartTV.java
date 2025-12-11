// --- Otros Dispositivos ---
class SmartTV implements ISmartDevice {
    public void turnOn() { System.out.println("TV: Encendida."); }
    public void turnOff() { System.out.println("TV: Apagada."); }
    public void setChannel(int channel) { System.out.println("TV: Canal puesto en " + channel); }
}
