
import java.util.*;

class Solution {
    public List<Integer> splitIntoFibonacci(String num) {

        List<Integer> list = new ArrayList<>();
        backtrack(num, 0, list);

        return list;
    }

    private boolean backtrack(String num, int index, List<Integer> list) {

        // Base case: entire string is used
        if (index == num.length()) {
            return list.size() >= 3;
        }

        long current = 0;

        for (int i = index; i < num.length(); i++) {

            // Leading zero condition
            if (i > index && num.charAt(index) == '0') {
                break;
            }

            current = current * 10 + (num.charAt(i) - '0');

            // Integer overflow condition
            if (current > Integer.MAX_VALUE) {
                break;
            }

            int size = list.size();

            // Check Fibonacci condition
            if (size >= 2) {
                long sum = (long) list.get(size - 1)
                         + list.get(size - 2);

                if (current < sum) {
                    continue;
                }

                if (current > sum) {
                    break;
                }
            }

            list.add((int) current);

            if (backtrack(num, i + 1, list)) {
                return true;
            }

            // Backtrack
            list.remove(list.size() - 1);
        }

        return false;
    }
}
