import java.lang.*;
import java.util.Arrays;
public class Array implements Cloneable {
    private int[] anarray = {1,2,3,4,5,6};
    private int value = 1;
    public void increment( ){
        for(int i=0 ; i<anarray.length ;i++)
        {
            anarray[i] = anarray[i] + 2;
        }
        value++;
    }
    public String toString(){
        return "Array : "+Arrays.toString(anarray) +"Value : "+value;
    }
    public Object clone() throws CloneNotSupportedException{
        return super.clone();
    }

}
