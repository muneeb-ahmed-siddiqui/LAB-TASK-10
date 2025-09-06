public class Driver extends Array {
    public static void run(){
        try {
            Array arr1= new Array();
            Array arr2 = (Array) arr1.clone();
            System.out.println("Original :"+arr1);
            System.out.println("Cloned :"+arr2);
            arr2.alter(0, "Audi");
            System.out.println("Cloned after modification :"+arr2);
            //check whether arr1 changed 
            System.out.println("Original after modification of Cloned :"+arr1);
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            
        }
    }
}
