// Decorador abstracto
abstract class DeviceDecorator implements ISmartDevice {
    protected ISmartDevice decoratedDevice;

    public DeviceDecorator(ISmartDevice decoratedDevice) {
        this.decoratedDevice = decoratedDevice;
    }

    public void turnOn() {
        decoratedDevice.turnOn();
    }

    public void turnOff() {
        decoratedDevice.turnOff();
    }
}

// Decorador concreto para Logging
class LoggingDecorator extends DeviceDecorator {
    public LoggingDecorator(ISmartDevice decoratedDevice) {
        super(decoratedDevice);
    }

    @Override
    public void turnOn() {
        System.out.println("LOG: Registrando evento de encendido...");
        super.turnOn();
    }

    @Override
    public void turnOff() {
        System.out.println("LOG: Registrando evento de apagado...");
        super.turnOff();
    }
}
