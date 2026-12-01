class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a, lb = b, lc = c;
        
        // Precompute pairwise and triplet LCMs
        long ab = lcm(la, lb);
        long ac = lcm(la, lc);
        long bc = lcm(lb, lc);
        long abc = lcm(la, bc);
        
        long left = 1;
        long right = 2_000_000_000L; // Problem guarantees answer <= 2 * 10^9
        
        while (left < right) {
            long mid = left + (right - left) / 2;
            
            // Count how many numbers <= mid are divisible by a, b, or c
            long count = (mid / la) + (mid / lb) + (mid / lc)
                       - (mid / ab) - (mid / ac) - (mid / bc)
                       + (mid / abc);
            
            if (count >= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        
        return (int) left;
    }
    
    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }
    
    private long lcm(long x, long y) {
        // Divide before multiplying to prevent 64-bit overflow
        return (x / gcd(x, y)) * y;
    }
}

