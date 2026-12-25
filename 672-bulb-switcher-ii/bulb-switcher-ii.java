import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {

        n = Math.min(n, 6);

        Set<Integer> set = new HashSet<>();
        set.add((1 << n) - 1);

        for (int p = 0; p < presses; p++) {

            Set<Integer> next = new HashSet<>();

            for (int mask : set) {

                // Button 1: All bulbs
                next.add(mask ^ ((1 << n) - 1));

                // Button 2: Even positions
                int even = 0;
                for (int i = 1; i <= n; i++)
                    if (i % 2 == 0)
                        even |= (1 << (i - 1));

                next.add(mask ^ even);

                // Button 3: Odd positions
                int odd = 0;
                for (int i = 1; i <= n; i++)
                    if (i % 2 == 1)
                        odd |= (1 << (i - 1));

                next.add(mask ^ odd);

                // Button 4: Positions 1, 4, 7...
                int third = 0;
                for (int i = 1; i <= n; i++)
                    if (i % 3 == 1)
                        third |= (1 << (i - 1));

                next.add(mask ^ third);
            }

            set = next;
        }

        return set.size();
    }
}