public class Fan {
    private final byte SLOW = 1;
    private final byte MEDIUM = 2;
    private final byte FAST = 3;
    private int speed = SLOW;
    private boolean on;
    private double radius = 5;
    String color = "blue";

    public Fan (){
    }

    @Override
    public String toString(){
        return on ? ("The " + this.color + " fan with radius " + this.radius +
                                                    "is running at" + " speed of " + this.speed) :
                "The " + this.color + " with radius " + this.radius + " is off" ;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setOn(boolean on) {
        this.on = on;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getSpeed() {
        return speed;
    }

    public boolean isOn() {
        return on;
    }

    public double getRadius() {
        return radius;
    }

    public String getColor() {
        return color;
    }
}