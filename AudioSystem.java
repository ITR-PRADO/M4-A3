// --- Otros Dispositivos ---
class AudioSystem implements ISmartDevice {
    public void turnOn() { System.out.println("Audio: Encendido."); }
    public void turnOff() { System.out.println("Audio: Apagado."); }
    public void setVolume(int vol) { System.out.println("Audio: Volumen al " + vol + "%"); }
}
