class goodMorning implements Runnable {
    public void run() {
        while (true) {
            System.out.println("Good Morning : ");
            try{
                Thread.sleep(1000);
            }
            catch(Exception e){
                e.printStackTrace();
            } 
        }
        
    }
}

class goodAfternoon implements Runnable {
    public void run() {
        while (true) {
            System.out.println("Good Afternoon : ");
            try{
                Thread.sleep(3000);
            }
            catch(Exception e){
                e.printStackTrace();
            } 
        }
        
    }
}

public class A2 {
    
    public static void main(String[] args) {

        Thread t1 = new Thread(new goodMorning());

        Thread t2 = new Thread(new goodAfternoon());

        t1.start();
        t2.start();

    }
}