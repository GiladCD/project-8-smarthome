public class SecurityCamera extends Device{
    private boolean nightVision = false;
    public SecurityCamera(String name){
        super(name);
    }
    public void setNightVision(boolean enabled){
        nightVision = enabled;
    }

    @Override
    public void operate() {
        System.out.println(getName() + ": Recording (Night Vision: " + (nightVision ? "ON" : "OFF") + ")");
    }
    @Override
    public String toString(){
        return super.toString() + " | Night Vision: " + (nightVision ? "ON" : "OFF");
    }

}
