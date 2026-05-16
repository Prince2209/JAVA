class random extends Thread{
    public void run(){
        while(true){
            int num = (int)(Math.random()*100);
            if(num % 2 == 0){
                odd o = new odd(num);
                o.start();
            }
            else{
                even e = new even(num);
                e.start();
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class odd extends Thread{
    int num;
    public odd(int num){
        this.num = num;
    }
    public void run(){
        System.out.println(num +" & "+ (num*num));
    } 
}
class even extends Thread{
    int num;
    public even(int num){
        this.num = num;
    }
    public void run(){
        System.out.println(num +" & "+ (num*num*num));
    }

}
public class B2 {
    public static void main(String[] args) {

        random r = new random();
        r.start();
    }
}
