Object key = new Object();
        Queue<Integer> queue = new LinkedList<Integer>();
        Thread producer = new Thread( new Runnable() {
            public void run()
            {
                int count = 0;
                while (true) {
                    synchronized (key)
                    {
                        queue.offer(count++);
                        try{
                            Thread.sleep(1000);
                            System.out.println("Momo has been prepared.");
                        } catch(Exception e){}
                    }
                }
            }
        });