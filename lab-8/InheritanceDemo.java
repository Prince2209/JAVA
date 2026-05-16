interface A{
    int a = 0;
    public void mymethod();
}

interface A1 extends A{
    int b = 0;
    public void mymethod1();
}

interface A2 extends A{
    int c = 0;
    public void mymethod2();
}

interface A12 extends A1,A2{
    int d = 0;
    public void mymethod12();
}

class B implements A12{
    public void mymethod(){
        System.out.println("interface A called");
    }

    public void mymethod1(){
        System.out.println("interface A1 called");
    }

    public void mymethod2(){
        System.out.println("interface A2 called");
    }

    public void mymethod12(){
        System.out.println("interface A12 called");
    }
}
public class InheritanceDemo {
    public static void main(String[] args){
        B obj = new B();

        obj.mymethod();
        obj.mymethod1();
        obj.mymethod2();
        obj.mymethod12();
    }
}
