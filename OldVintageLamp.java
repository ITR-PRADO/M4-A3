// --- Dispositivo Legacy (Incompatible) ---
// Nota: No implementa ISmartDevice y sus métodos se llaman diferente.
class OldVintageLamp {
    public void ignite() {
        System.out.println("Lámpara vieja: ¡Fuego! (Encendida con aceite)");
    }

    public void extinguish() {
        System.out.println("Lámpara vieja: Extinguida.");
    }
}
