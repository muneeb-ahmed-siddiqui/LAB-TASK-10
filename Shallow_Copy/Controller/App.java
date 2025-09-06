public class App extends Array {
        public static void run(){
            try {
            Array v1 = new Array();
        Array v2 = (Array) v1.clone();
        System.out.println("v1 : "+v1);
        System.out.println("v2 :"+v2);
        v2.increment();
        //Checking if v1 changed 
        System.out.println("v2 :"+v2);
        System.out.println("v1 : "+v1);
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
    }
}
