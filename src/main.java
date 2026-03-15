public class main {
    public static void main(String[] args) throws InterruptedException {

        //Task16
        classRunnable r = new classRunnable();
        Thread t = new Thread(r);
        System.out.println("TASK16 ");
        t.start();
        t.join();

        System.out.println("--------------------------------");
        //Task17
        System.out.println("TASK17 ");
        classThread t1 = new classThread();
        t1.start();
        t1.join();

        //TASK18
        System.out.println("--------------------------------");
        System.out.println("TASK18 ");
        int[] arr = {3, 7, 2, 9, 5};
        int max = arr[0];
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        System.out.println("max = " + max);



    }
}
