import java.awt.*;

public class GenericEx <T>{
    //<T> Generic
    T value;
    GenericEx(T value){
        this.value = value;
    }
    void getValue(){
        System.out.println(this.value);
//        return value;
    }

    public static void main(String[] args) {
        GenericEx<Integer> genericEx = new GenericEx(2);
        genericEx.getValue();
    }

    public static <T> T dothing(T value){
        return value;
    }

    public void print(List val){
        System.out.println(val);
    }

}
