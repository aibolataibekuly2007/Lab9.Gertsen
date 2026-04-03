package Facade;

public class GameConsole {
    private boolean isOn;
    private String currentGame;

    public GameConsole() {
        this.isOn = false;
    }

    public void turnOn() {
        isOn = true;
        System.out.println("Game Console is ON");
    }

    public void turnOff() {
        isOn = false;
        currentGame = null;
        System.out.println("Game Console is OFF");
    }

    public void startGame(String gameName) {
        if (isOn) {
            this.currentGame = gameName;
            System.out.println("Starting game: " + gameName);
        } else {
            System.out.println("Game Console is OFF. Turn on first.");
        }
    }

    public void stopGame() {
        if (isOn && currentGame != null) {
            System.out.println("Stopping game: " + currentGame);
            currentGame = null;
        }
    }

    public boolean isOn() {
        return isOn;
    }
}