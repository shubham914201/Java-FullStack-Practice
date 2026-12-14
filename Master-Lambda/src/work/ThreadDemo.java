package work;

public class ThreadDemo {
    public static void main(String[] args) {
		// first thread: thread - JOHN
    	
    	Runnable  thread1=()->{
    		
    		// this is the body of thread
    		for(int i=0;i<=1;i++) {
    			System.out.println(i);
    			try {
    			Thread.sleep(10);
    			}catch(InterruptedException e) {
    				e.printStackTrace();
    			}
    		}
    	};
    	Thread t1=new Thread(thread1);
    	t1.setName("John");
    	
    	t1.start();
        System.out.println(t1.getName());
	}
}
