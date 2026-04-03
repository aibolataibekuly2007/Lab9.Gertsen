package Facade;

public class AudioSystem {
    private boolean isOn;
    private int volume;

    public AudioSystem() {
        this.isOn = false;
        this.volume = 30;
    }

    public void turnOn() {
        isOn = true;
        System.out.println("Audio System is ON");
    }

    public void turnOff() {
        isOn = false;
        System.out.println("Audio System is OFF");
    }

    public void setVolume(int volume) {
        if (isOn) {
            this.volume = Math.min(100, Math.max(0, volume));
            System.out.println("Volume set to " + this.volume);
        } else {
            System.out.println("Audio System is OFF. Turn on first.");
        }
    }

    public void increaseVolume() {
        if (isOn) {
            volume = Math.min(100, volume + 5);
            System.out.println("Volume increased to " + volume);
        }
    }

    public void decreaseVolume() {
        if (isOn) {
            volume = Math.max(0, volume - 5);
            System.out.println("Volume decreased to " + volume);
        }
    }

    public boolean isOn() {
        return isOn;
    }
}