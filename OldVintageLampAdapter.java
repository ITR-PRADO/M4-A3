// Adaptador para OldVintageLamp
class OldVintageLampAdapter implements ISmartDevice {
    private OldVintageLamp lamp;

    public OldVintageLampAdapter(OldVintageLamp lamp) {
        this.lamp = lamp;
    }

    @Override
    public void turnOn() {
        lamp.ignite(); // Traduce la llamada al método específico de la lámpara vieja
    }

    @Override
    public void turnOff() {
        lamp.extinguish(); // Traduce la llamada
    }
}
