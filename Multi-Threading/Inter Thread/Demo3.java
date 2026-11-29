public class Demo3 {
    public static void main(String[] args) {
        //create a box object
        Box box = new Box();

        //create a producer thread
        Thread t1 = new Thread(() -> {
            //create a loop to produce values
            for (int i = 1; i <= 20; i++) {
                try {
                    Thread.sleep(100); // Sleep for 1 second before producing the next item
                    box.producer(i);
             
                  } catch (Exception e) {}
            }
        });

      
        Thread t2 = new Thread(() -> {
            //create a loop to consume values
            for (int i = 1; i <= 20; i++) {
                try {
                    Thread.sleep(70); // Sleep for 1 second before consuming the next item
                    box.consumer(i);
                } catch (Exception e) {} 
                
            }
        });

        //start both threads
        t1.start();
        t2.start();


        
    }
}

//create a class
class Box {
   volatile Integer item;
   volatile Boolean flag = false; // flag tells value is available or not
//Create a function to put value in box
   synchronized void producer(int value) throws InterruptedException {
    while(flag == true) {
        wait();
    }
    item = value;
    flag = true;
    notify();
    System.out.println("Producer produces " + item);
   }

   synchronized void consumer(int value) throws InterruptedException {
     while(flag == false) {
        wait();
    }
    System.out.println("Consumer consumes " + item);
    item = null;
    flag = false;
    notify();
   }

}
    

