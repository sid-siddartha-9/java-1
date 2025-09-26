import java.util.*;

public class producerConsumer 
{
    public static void main(String[] args) {
        Object key = new Object();
        Queue<Integer> queue = new LinkedList<Integer>();
        int size = 10;
        Thread producer = new Thread( new Runnable() {
            public void run()
            {
                int count = 0;
                while (true) {
                    synchronized (key)
                    {
                        try{
                            while(queue.size() == size)
                                key.wait();
                            queue.offer(count++);
                            key.notifyAll();
                                Thread.sleep(1000);
                                System.out.println("Momo has been prepared.");
                        } catch(Exception e){}
                    }
                }
            }
        });

        Thread consumer = new Thread(new Runnable() {
            public void run()
            {
                while (true) {
                    synchronized (key)
                    {
                        try{
                                while(queue.size() == 0)
                                    key.wait();
                                queue.poll();
                                key.notifyAll();
                                Thread.sleep(800);
                                System.out.println("Momo consumed, plate Size : "+queue.size());
                        } catch(Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        });

        producer.start();
        consumer.start();
    }
}


