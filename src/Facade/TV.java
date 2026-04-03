package Facade;

public class TV {
    private boolean isOn;
    private int channel;

    public TV() {
        this.isOn = false;
        this.channel = 1;
    }

    public void turnOn() {
        isOn = true;
        System.out.println("TV is ON");
    }

    public void turnOff() {
        isOn = false;
        System.out.println("TV is OFF");
    }

    public void setChannel(int channel) {
        if (isOn) {
            this.channel = channel;
            System.out.println("TV channel set to " + channel);
        } else {
            System.out.println("TV is OFF. Turn on TV first.");
        }
    }

    public void setInput(String input) {
        if (isOn) {
            System.out.println("TV input set to " + input);
        } else {
            System.out.println("TV is OFF. Turn on TV first.");
        }
    }

    public boolean isOn() {
        return isOn;
    }
}