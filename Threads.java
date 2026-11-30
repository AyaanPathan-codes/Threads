public class Threads{

    public static void main(String[] args) {

      Thread mainThread = Thread.currentThread();
       // Thread new stages 
      Thread t1 = new Thread(()->{
         System.out.println("Thread 1 is running");
         System.out.println("Main Thread  is going to sleep for 2 seconds"+ mainThread.getState());
      });

     System.out.println(t1.getState());

      // Runnable stage
      t1.start();
      System.out.println(t1.getState());  
       try{

         Thread.sleep(2000);
       }
       catch(Exception e){
         System.out.println("Main Thread  is waking up");
         e.printStackTrace();
       }
      System.out.println(t1.getState());  

       
    }
}
