
// public class Lab10A1{
//     public static void main(String[] args){
//         try{
//             int a = 1/0;
//         }
//         catch(Exception e){
//             e.printStackTrace();
//         }
//     }
// }



public class Lab10A1{
    public static void main(String[] args){
        try{
            int arr[] = new int [5];
            for(int i=0;i<7;i++){
                arr[i] = i;
                System.out.println(arr[i]);
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}