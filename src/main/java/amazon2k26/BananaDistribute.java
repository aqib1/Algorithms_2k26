package amazon2k26;

public class BananaDistribute {
    /**
     * - At least 2 monkeys required.
     * - Each monkey should get more than 1 banana.
     * - All N bananas should be fully distributed
     * */
    static boolean distributeI(int N) {
        // as at least 2 monkeys required and one monkey should get more than two bananas, so
        // at least 4 bananas are required to give 2 banans to each two monkeys.
        if(N < 4)
            return false;

        // Now check all numbers (monkeys) from 2 till N which modulus against number is 0 then it's a valid pair.
        for(int monkeys = 2; monkeys <= N; monkeys++) {
            if(N % monkeys == 0 && N / monkeys > 1)
                return true;
        }

        // there is a problem in this approach is it will go through all group of monkeys till N
        // and in worst case, if N can not be equally distributed in monkeys group the time complexity
        // will be O(n) which will be not performant for a very large number.
        return false;
    }

    static boolean distributeII(int N) {
        // as at least 2 monkeys required and one monkey should get more than two bananas, so
        // at least 4 bananas are required to give 2 banans to each two monkeys.
        if(N < 4)
            return false;

        // Now check all numbers (monkeys) from 2 till N which modulus against number is 0 then it's a valid pair.
        for(int monkeys = 2; monkeys <= N / 2; monkeys++) {
            if(N % monkeys == 0)
                return true;
        }

        // there is a problem in this approach is it will go through all group of monkeys till N
        // and in worst case, if N can not be equally distributed in monkeys group the time complexity
        // will be O(n) which will be not performant for a very large number.
        return false;
    }

    static boolean distributeIII(int N) {
        if(N < 4)
            return false;

        // problem is in the condition where we do monkeys * monkeys and it will overflow in case of
        // extremely large number.
        for(int monkeys = 2; monkeys * monkeys <= N; monkeys++) {
            if(N % monkeys == 0)
                return true;
        }

        return false;
    }

    // Time complexity O(sqrt(N)) and space is O(1)
    static boolean distributeIV(int N) {
        if(N < 4)
            return false;

        for(int monkeys = 2; monkeys <= N / monkeys; monkeys++) {
            if(N % monkeys == 0)
                return true;
        }

        return false;
    }
}
