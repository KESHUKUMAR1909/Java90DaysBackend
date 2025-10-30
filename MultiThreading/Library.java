package MultiThreading;

class Book implements Runnable {
    String res1 = new String("JAVA");
    String res2 = new String("SQL");

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        try {
            if (name.equals("Stu1")) {
                synchronized (res1) {
                    System.out.println("Student 1 locked " + res1);
                    Thread.sleep(2000); // give time for other thread
                    synchronized (res2) {
                        System.out.println("Student 1 locked " + res2);
                    }
                }
            } else {
                synchronized (res2) {
                    System.out.println("Student 2 locked " + res2);
                    Thread.sleep(2000); // give time for other thread
                    synchronized (res1) {
                        System.out.println("Student 2 locked " + res1);
                    }
                }
            }
        } catch (InterruptedException e) {
            System.out.println("Exception occurred");
        }
    }
}

public class Library {
    public static void main(String[] args) {
        Book b = new Book();
        Thread t1 = new Thread(b);
        Thread t2 = new Thread(b);
        t1.setName("Stu1");
        t2.setName("Stu2");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("main thread completed work");
    }
}
