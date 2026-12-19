public class QuadraticEquations {
    private double a;
    private double b;
    private double c;

    QuadraticEquations(double a, double b, double c){
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getDiscriminant(){
        return Math.pow(b, 2) - 4 * a * c;
    }

    public double root1(){

        if (getDiscriminant() > 0){
            return 0;
        }
        return ( -b + Math.pow(getDiscriminant(), 1/2.0) ) / ( 2 * a ) ;
    }

    public double root2(){

        if (getDiscriminant() > 0){
            return 0;
        }
        return ( -b - Math.pow(getDiscriminant(), 1/2.0) ) / ( 2 * a ) ;
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getC() {
        return c;
    }
}
