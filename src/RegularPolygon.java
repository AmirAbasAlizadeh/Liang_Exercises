public class RegularPolygon {
    private int n = 3;
    private double side = 1;
    private double x;
    private double y;

    public RegularPolygon(){
    }

    public RegularPolygon(int n, double side){
        this(n, side, 0, 0);
    }

    public RegularPolygon(int n, double side, double x, double y){
        this.n = n;
        this.side = side;
        this.x = x;
        this.y = y;
    }

    public double getPerimeter(){
        return this.n * this.side;
    }

    public double getArea(){
        return (long) ((this.n * (Math.pow(this.side, 2))) / (4 * (Math.tan(Math.PI / this.n))) * 100) / 100.0;
    }

    public void setN(int n) {
        this.n = n;
    }

    public void setSide(double side) {
        this.side = side;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public int getN() {
        return n;
    }

    public double getSide() {
        return side;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}
