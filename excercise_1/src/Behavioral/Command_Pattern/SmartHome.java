package Behavioral.Command_Pattern;

interface Command {
    void execute();
}

class Light {
    public void turnOn() { System.out.println("The light is ON"); }
    public void turnOff() { System.out.println("The light is OFF"); }
}

class Thermostat {
    public void setTemperature(int temp) { System.out.println("Thermostat set to " + temp + "°C"); }
}

class LightOnCommand implements Command {
    private Light light;
    public LightOnCommand(Light light) { this.light = light; }
    public void execute() { light.turnOn(); }
}

class LightOffCommand implements Command {
    private Light light;
    public LightOffCommand(Light light) { this.light = light; }
    public void execute() { light.turnOff(); }
}

class SetThermostatCommand implements Command {
    private Thermostat thermostat;
    private int temperature;
    public SetThermostatCommand(Thermostat thermostat, int temp) {
        this.thermostat = thermostat;
        this.temperature = temp;
    }
    public void execute() { thermostat.setTemperature(temperature); }
}

class SmartRemote {
    private Command command;
    public void setCommand(Command command) { this.command = command; }
    public void pressButton() {
        if (command != null) command.execute();
    }
}

public class SmartHome {
    public static void main(String[] args) {
        SmartRemote remote = new SmartRemote();
        Light livingRoomLight = new Light();
        Thermostat mainThermostat = new Thermostat();

        remote.setCommand(new LightOnCommand(livingRoomLight));
        System.out.println("Pressing button to turn light on...");
        remote.pressButton();

        remote.setCommand(new SetThermostatCommand(mainThermostat, 21));
        System.out.println("\nPressing button to set thermostat...");
        remote.pressButton();
    }
}
