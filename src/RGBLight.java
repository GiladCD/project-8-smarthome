public class RGBLight extends SmartLight{
    private String color = "white";
    public RGBLight(String name){
        super(name);
    }
    public RGBLight setColor(String color){
        this.color = color;
        return this;
    }
    @Override
    public void operate(){
        super.operate();
        System.out.println(getName() + ": Color is " + color);
    }
    @Override
    public String toString() {
        return super.toString() + " | Color: " + color;
    }
}
