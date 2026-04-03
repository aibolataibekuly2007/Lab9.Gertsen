package Facade;

public class DVDPlayer {
    private boolean isOn;
    private boolean isPlaying;
    private String currentDisc;

    public DVDPlayer() {
        this.isOn = false;
        this.isPlaying = false;
    }

    public void turnOn() {
        isOn = true;
        System.out.println("DVD Player is ON");
    }

    public void turnOff() {
        isOn = false;
        isPlaying = false;
        System.out.println("DVD Player is OFF");
    }

    public void loadDisc(String disc) {
        if (isOn) {
            this.currentDisc = disc;
            System.out.println("Loaded disc: " + disc);
        } else {
            System.out.println("DVD Player is OFF. Turn on first.");
        }
    }

    public void play() {
        if (isOn && currentDisc != null) {
            isPlaying = true;
            System.out.println("Playing: " + currentDisc);
        } else if (!isOn) {
            System.out.println("DVD Player is OFF. Turn on first.");
        } else {
            System.out.println("No disc loaded.");
        }
    }

    public void pause() {
        if (isPlaying) {
            isPlaying = false;
            System.out.println("DVD paused");
        } else {
            System.out.println("Nothing is playing");
        }
    }

    public void stop() {
        if (isPlaying) {
            isPlaying = false;
            System.out.println("DVD stopped");
        }
    }

    public void eject() {
        if (isOn) {
            currentDisc = null;
            isPlaying = false;
            System.out.println("Disc ejected");
        }
    }

    public boolean isOn() {
        return isOn;
    }
}