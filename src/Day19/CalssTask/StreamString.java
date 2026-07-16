package Day19.CalssTask;


import java.util.stream.Stream;

public class StreamString {
    public static void main(String[] args){
        Stream<String> s = Stream.of("rahul","keerthi","pravin","kishore");
        System.out.println(s.map(n->n.length()).reduce(0,(a,b)->a>b?a:b));
    }
}
