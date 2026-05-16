class odd extends Thread{
    public void run(){
        for(int i=0;i<20;i++){
            if(i%2 == 1){
                System.out.println(i);
                try{
                    Thread.sleep(200);
                }catch(InterruptedException e){
                    e.printStackTrace();
                }
            }
        }
    }
}
class even extends Thread{
    public void run(){
        for(int i=0;i<20;i++){
            if(i%2 == 0){
                System.out.println(i);
                try{
                    Thread.sleep(200);
                }catch(InterruptedException e){
                    e.printStackTrace();
                }
            }
        }
    }
} 
public class b1 {
    public static void main(String[] args) {
        odd o = new odd();

        even e = new even();

        o.start();
        e.start();
    }
}
