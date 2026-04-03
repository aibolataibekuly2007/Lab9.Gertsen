package Facade;

public class HomeTheaterFacade {
    private TV tv;
    private AudioSystem audio;
    private DVDPlayer dvd;
    private GameConsole console;

    public HomeTheaterFacade() {
        this.tv = new TV();
        this.audio = new AudioSystem();
        this.dvd = new DVDPlayer();
        this.console = new GameConsole();
    }

    public void watchMovie(String disc, int volume) {
        System.out.println("\n=== Starting Movie Mode ===");
        tv.turnOn();
        tv.setInput("HDMI 1");
        audio.turnOn();
        audio.setVolume(volume);
        dvd.turnOn();
        dvd.loadDisc(disc);
        dvd.play();
        System.out.println("Movie mode activated!");
    }

    public void endMovie() {
        System.out.println("\n=== Ending Movie Mode ===");
        dvd.stop();
        dvd.eject();
        dvd.turnOff();
        audio.setVolume(0);
        audio.turnOff();
        tv.turnOff();
        System.out.println("Movie mode ended. All devices OFF.");
    }

    public void startGame(String gameName, int volume) {
        System.out.println("\n=== Starting Game Mode ===");
        tv.turnOn();
        tv.setInput("HDMI 2");
        audio.turnOn();
        audio.setVolume(volume);
        console.turnOn();
        console.startGame(gameName);
        System.out.println("Game mode activated!");
    }

    public void endGame() {
        System.out.println("\n=== Ending Game Mode ===");
        console.stopGame();
        console.turnOff();
        audio.setVolume(0);
        audio.turnOff();
        tv.turnOff();
        System.out.println("Game mode ended. All devices OFF.");
    }

    public void listenToMusic(int volume) {
        System.out.println("\n=== Starting Music Mode ===");
        tv.turnOn();
        tv.setInput("Audio Input");
        audio.turnOn();
        audio.setVolume(volume);
        System.out.println("Music mode activated!");
    }

    public void endMusic() {
        System.out.println("\n=== Ending Music Mode ===");
        audio.setVolume(0);
        audio.turnOff();
        tv.turnOff();
        System.out.println("Music mode ended.");
    }

    public void turnAllOff() {
        System.out.println("\n=== Turning OFF All Devices ===");
        if (dvd.isOn()) {
            dvd.stop();
            dvd.eject();
            dvd.turnOff();
        }
        if (console.isOn()) {
            console.stopGame();
            console.turnOff();
        }
        if (audio.isOn()) {
            audio.setVolume(0);
            audio.turnOff();
        }
        if (tv.isOn()) {
            tv.turnOff();
        }
        System.out.println("All devices are OFF.");
    }

    public void setVolume(int volume) {
        System.out.println("\n=== Adjusting Volume ===");
        audio.setVolume(volume);
    }

    public void increaseVolume() {
        audio.increaseVolume();
    }

    public void decreaseVolume() {
        audio.decreaseVolume();
    }
}