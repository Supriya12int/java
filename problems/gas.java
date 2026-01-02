package problems;
class gas {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int total = 0;   // total petrol left
        int tank = 0;    // current petrol
        int start = 0;   // starting station

        for (int i = 0; i < gas.length; i++) {

            int diff = gas[i] - cost[i];
            total += diff;
            tank += diff;

            // if tank becomes negative
            if (tank < 0) {
                start = i + 1; // try next station
                tank = 0;      // reset tank
            }
        }

        if (total >= 0)
            return start;
        else
            return -1;
    }
}


//Input: gas = [1,2,3,4,5], cost = [3,4,5,1,2]
// Output: 3
//explanation: Start at station 3 (index 3) and fill up with 4 units of gas. Your tank = 0 + 4 = 4
// Travel to station 4. Your tank = 4 - 1 + 5 = 8
// Travel to station 0. Your tank = 8 - 2 + 1 = 7   