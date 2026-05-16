class circle{
    double radius;
    circle(){
        double radius=0;
    }
    circle(double radius){
        this.radius=radius;
    }
    public double area(){
        return 3.14*radius*radius;
    }
}
public class A1{
    public static void main(String[] args){
        circle c1=new circle(1.0);
        c1.radius=1.0;
        System.out.println(c1.area());
    }
}