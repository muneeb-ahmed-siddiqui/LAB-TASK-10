    import java.util.Arrays;

    public class Array implements Cloneable{
        private String[]anarray ={"Lexus","Dodge","BMW"};
        private float value = 1;

        public void alter(int index , String updated){
            anarray[index] = updated;
            value++;
        }

        @Override
        
        public String toString(){
            
            return "Array : "+Arrays.toString(anarray)+ "\n Value :"+value ;
        }
        public Object clone() throws CloneNotSupportedException{
            Array newArray = (Array) super.clone();
            newArray.anarray = anarray.clone();
            return newArray;
        }
    }