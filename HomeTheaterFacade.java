// Fachada para el subsistema de entretenimiento
class HomeTheaterFacade {
    private ModernLight light;
    private SmartTV tv;
    private AudioSystem audio;

    public HomeTheaterFacade(ModernLight light, SmartTV tv, AudioSystem audio) {
        this.light = light;
        this.tv = tv;
        this.audio = audio;
    }

    public void startMovieMode() {
        System.out.println("--- Preparando Modo Cine (Simplificado con Fachada) ---");
        light.turnOff();
        tv.turnOn();
        tv.setChannel(101); // Netflix
        audio.turnOn();
        audio.setVolume(50);
        System.out.println("¡Disfruta la película!");
    }

    public void stopMovieMode() {
        System.out.println("\n--- Apagando Modo Cine ---");
        audio.turnOff();
        tv.turnOff();
        light.turnOn();
    }
}

