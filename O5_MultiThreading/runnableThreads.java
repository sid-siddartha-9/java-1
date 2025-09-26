class MyRunnableTask implements Runnable
{
    private String name;
    public MyRunnableTask(String name)
    {
        this.name = name;
    }

    public void run()
    {
        System.out.println(name + " is running on thread : "+ Thread.currentThread().getName());
    }
}
public class runnableThreads {
    public static void main(String[] args) {
        MyRunnableTask task1 = new MyRunnableTask("TASK 1");
        MyRunnableTask task2 = new MyRunnableTask("TASK 2");
        MyRunnableTask task3 = new MyRunnableTask("TASK 3");

        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task2);
        Thread thread3 = new Thread(task3);

        thread1.start();
        thread2.start();
        thread3.start();
    }
}
