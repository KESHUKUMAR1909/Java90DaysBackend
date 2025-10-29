import java.util.stream.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.*;

public class DayStreams {
    public static void main(String args[]){
        List<Integer> list = Arrays.asList(1 ,2 , 5 , 6 , 3);
        Stream<Integer> st = list.stream();
        Stream<Integer> finalStream = st.filter(n->n%2==0).map(n->n*n).sorted();
        finalStream.forEach(n->System.out.println(n));

    }
}
