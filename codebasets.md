// --- Interfaz Común ---
interface ISmartDevice {
    turnOn(): void;
    turnOff(): void;
}

// --- Dispositivo Moderno ---
class ModernLight implements ISmartDevice {
    public turnOn(): void {
        // Problema: Responsabilidad mezclada (Logging + Lógica) -> Candidato a Decorator
        console.log("LOG: Registrando evento de encendido...");
        console.log("Luz moderna: Encendida e iluminando.");
    }

    public turnOff(): void {
        console.log("Luz moderna: Apagada.");
    }
}

// --- Dispositivo Legacy (Incompatible) ---
// Nota: No implementa ISmartDevice y sus métodos se llaman diferente.
class OldVintageLamp {
    public ignite(): void {
        console.log("Lámpara vieja: ¡Fuego! (Encendida con aceite)");
    }

    public extinguish(): void {
        console.log("Lámpara vieja: Extinguida.");
    }
}

// --- Otros Dispositivos ---
class SmartTV implements ISmartDevice {
    public turnOn(): void { console.log("TV: Encendida."); }
    public turnOff(): void { console.log("TV: Apagada."); }
    public setChannel(channel: number): void { console.log(`TV: Canal puesto en ${channel}`); }
}

class AudioSystem implements ISmartDevice {
    public turnOn(): void { console.log("Audio: Encendido."); }
    public turnOff(): void { console.log("Audio: Apagado."); }
    public setVolume(vol: number): void { console.log(`Audio: Volumen al ${vol}%`); }
}

// --- Ejecución ---

// 1. Problema de Adapter: Mezcla de interfaces
// Usamos 'any' porque la lista tiene tipos incompatibles
const devices: any[] = [];
devices.push(new ModernLight());
devices.push(new OldVintageLamp()); 

console.log("--- Encendiendo todo (Código Sucio) ---");

devices.forEach(device => {
    // TypeScript permite esto con 'any', pero en otros lenguajes sería un dolor de cabeza
    // Además, estamos acoplando el código cliente a la implementación concreta de OldVintageLamp
    if (device instanceof ModernLight) {
        device.turnOn();
    } else if (device instanceof OldVintageLamp) {
        device.ignite();
    }
});

// 2. Problema de Facade: El cliente hace micro-management
console.log("\n--- Preparando Modo Cine (Muy complejo) ---");
const light = new ModernLight();
const tv = new SmartTV();
const audio = new AudioSystem();

light.turnOff(); // Apagar luz
tv.turnOn();
tv.setChannel(101); // Netflix
audio.turnOn();
audio.setVolume(50);

console.log("¡Disfruta la película!");