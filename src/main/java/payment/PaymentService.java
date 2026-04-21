package payment;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * A payment service receives a list of transactions and must return only successful
 * transactions sorted by amount. How would you implement this in Java
 *
 * */

enum Status {
    SUCCESS,
    FAILED
}
record Trasaction(BigDecimal amount, Status status) {

}
public class PaymentService {
    int val;

    @Override
    public boolean equals(Object obj) {
        return this.val == ((PaymentService)obj).val;
    }

    // hashcode

    static void main() {
        List<Integer> numbers =
                Arrays.asList(1, 2, 3, 2, 4, 5, 1, 6);
        System.out.println(
                numbers.stream()
                        .collect(Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        ))
                        .entrySet()
                        .stream()
                        .filter(entry -> entry.getValue() > 1)
                        .toList()
        );
    }



    // RAM -> stack, Heap ( -string pool)
    public List<Trasaction> getSuccessTransactions(List<Trasaction> trasactions) {
        String s1 = "New"; //
        String s2 = new String("New");
        if(s1 == s2) { // false

        }

        if(s1.equals(s2)) { // true

        }

       // trasactions.parallelStream() // depend upon core

//        return trasactions.stream()
//                .filter(x -> x.status().equals(SUCCESS))
//                .sorted()
//                .toList();
        return null;

    }
}
