public class SmartHomeManager {
    private Device[] generateDevices() {
        Device[] devices = new Device[10];
        devices[0] = new SmartLight("Living Room Light").setBrightness(80).setTemperature(4000);
        devices[1] = new SmartLight("Kitchen Light").setBrightness(60).setTemperature(5000);
        devices[2] = new RGBLight("Gaming Room Light").setColor("Blue").setBrightness(90).setTemperature(3500);
        devices[3] = new RGBLight("Bedroom Light").setColor("Purple").setBrightness(30).setTemperature(2700);
        Thermostat livingAC = new Thermostat("Living Room AC");
        livingAC.setTargetTemperature(24);
        devices[4] = livingAC;
        Thermostat bedroomAC = new Thermostat("Bedroom AC");
        bedroomAC.setTargetTemperature(20);
        devices[5] = bedroomAC;
        SecurityCamera entranceCam = new SecurityCamera("Entrance Camera");
        entranceCam.setNightVision(true);
        devices[6] = entranceCam;
        devices[7] = new SecurityCamera("Garden Camera");
        devices[8] = new SmartLock("Front Door");
        SmartLock backDoor = new SmartLock("Back Door");
        backDoor.unlock();
        devices[9] = backDoor;

        return devices;
    }

    public void printDevices(Device[] devices){
        for (Device device : devices){
            System.out.println(device.toString());
        }
    }

    public void operateActiveDevices(Device[] devices){
        for (Device device : devices){
            if(device.isPoweredOn()){
                device.operate();
            }
        }
    }

    public int countActiveDevices(Device[] devices){
        int count = 0;
        for (Device device : devices){
            if(device.isPoweredOn()){
                count++;
            }
        }
        return count;
    }

    public void turnOffAllDevices(Device[] devices){
        for (Device device : devices){
            device.turnOff();
        }
    }

    public void start(){
        Device[] devices = generateDevices();
        printDevices(devices);
        devices[0].turnOn();
        devices[2].turnOn();
        devices[4].turnOn();
        devices[6].turnOn();
        devices[9].turnOn();
        System.out.println("\nActive devices: " + countActiveDevices(devices));
        System.out.println("\nOperating active devices:");
        operateActiveDevices(devices);
        devices[2].turnOff();
        System.out.println("\nActive devices: " + countActiveDevices(devices));
        turnOffAllDevices(devices);
        System.out.println("Active devices: " + countActiveDevices(devices));
        System.out.println("\nAll devices after shutdown:");
        printDevices(devices);
    }
}
