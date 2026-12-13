public class SmartLight extends Device {
    private int brightness = 50;
    private int temperature = 3000;
    public SmartLight(String name) {
        super(name);
    }

    public SmartLight setBrightness(int brightness) {
        if (brightness >= 0 && brightness <= 100) {
            this.brightness = brightness;
        }
        return this;
    }

    public SmartLight setTemperature(int temperature) {
        if (temperature >= 2700 && temperature <= 6500) {
            this.temperature = temperature;
        }
        return this;
    }
    @Override
    public void operate() {
        System.out.println(getName() + ": Lighting at " + brightness + "%, " + temperature + "K");
    }
    @Override
    public String toString() {
        return super.toString() + " | Brightness: " + brightness + "% | Temperature: " + temperature + "K";
    }
}
