/*
 * Problem: Contains Duplicate
 * 
 * Given an integer array nums, return true if any value appears more than once in the array, otherwise return false.
 * 
 * Example 1:
 * Input: nums = [1, 2, 3, 3]
 * Output: true
 * 
 * Example 2:
 * Input: nums = [1, 2, 3, 4]
 * Output: false
 * 
 * Example 3:
 * Input: nums = [1, 1, 1, 3, 3, 4, 3, 2, 4, 2]
 * Output: true
 * 
 * Constraints:
 * - 1 <= nums.length <= 10^5
 * - -10^9 <= nums[i] <= 10^9
 */

import java.util.HashSet;
import java.util.Set;

public class Contains_Duplicate {
    
    /**
     * Approach 1: Using HashSet
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        
        for (int num : nums) {
            if (seen.contains(num)) {
                return true;
            }
            seen.add(num);
        }
        
        return false;
    }
    
    /**
     * Approach 2: Optimized HashSet (early termination)
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public boolean containsDuplicateOptimized(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        
        for (int num : nums) {
            // If add() returns false, element already exists
            if (!seen.add(num)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Approach 3: Bit Manipulation (Limited Range)
     * 
     * This approach works only for arrays with a limited range of positive integers
     * that can fit within the bit representation (typically 0 to 63 for long).
     * 
     * The idea is to use each bit position to represent whether we've seen a particular number.
     * - If the bit at position 'num' is already set, we found a duplicate
     * - Otherwise, we set the bit at position 'num'
     * 
     * Limitations:
     * - Only works for non-negative integers within a small range (0 to 63 for long)
     * - Cannot handle negative numbers or large numbers
     * - Not suitable for the general case due to constraints (-10^9 <= nums[i] <= 10^9)
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1) - only using a single long variable
     */
    public boolean containsDuplicateBitManipulation(int[] nums) {
        // This approach only works for small non-negative integers (0-63)
        // Check if all numbers are in valid range first
        for (int num : nums) {
            if (num < 0 || num >= 64) {
                // Fall back to HashSet approach for numbers outside range
                return containsDuplicate(nums);
            }
        }
        
        long bitSet = 0; // Each bit represents if we've seen that number
        
        for (int num : nums) {
            // Create a mask with bit set at position 'num'
            long mask = 1L << num;
            
            // Check if this bit is already set (number already seen)
            if ((bitSet & mask) != 0) {
                return true; // Duplicate found
            }
            
            // Set the bit at position 'num' to mark it as seen
            bitSet |= mask;
        }
        
        return false; // No duplicates found
    }
    
    /**
     * Approach 4: Advanced Bit Manipulation using BitSet (For larger ranges)
     * 
     * For handling larger ranges including negative numbers, we can use Java's BitSet
     * which can dynamically grow and handle larger ranges more efficiently than long.
     * 
     * We offset negative numbers by adding 10^9 to map the range [-10^9, 10^9] 
     * to [0, 2*10^9], avoiding integer overflow issues.
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(k) where k is the range of unique numbers
     */
    public boolean containsDuplicateBitSet(int[] nums) {
        java.util.BitSet bitSet = new java.util.BitSet();
        
        for (int num : nums) {
            // Convert number to positive index to avoid overflow
            // Use long arithmetic to handle the conversion safely
            // Map range [-10^9, 10^9] to [0, 2*10^9]
            long index = (long)num + 1_000_000_000L; // Offset by 10^9
            
            // Ensure index is within valid range for BitSet
            if (index < 0 || index > 2_000_000_000L) {
                // This shouldn't happen given the problem constraints, but safety check
                throw new IllegalArgumentException("Number out of expected range: " + num);
            }
            
            // Check if this bit is already set
            if (bitSet.get((int)index)) {
                return true; // Duplicate found
            }
            
            // Set the bit at this index
            bitSet.set((int)index);
        }
        
        return false; // No duplicates found
    }
    
    // Test cases
    public static void main(String[] args) {
        Contains_Duplicate solution = new Contains_Duplicate();
        
        System.out.println("=== Testing HashSet Approaches ===");
        
        // Test case 1
        int[] nums1 = {1, 2, 3, 3};
        System.out.println("Test 1: " + solution.containsDuplicate(nums1)); // Expected: true
        
        // Test case 2
        int[] nums2 = {1, 2, 3, 4};
        System.out.println("Test 2: " + solution.containsDuplicate(nums2)); // Expected: false
        
        // Test case 3
        int[] nums3 = {1, 1, 1, 3, 3, 4, 3, 2, 4, 2};
        System.out.println("Test 3: " + solution.containsDuplicate(nums3)); // Expected: true
        
        // Edge case: single element
        int[] nums4 = {1};
        System.out.println("Test 4: " + solution.containsDuplicate(nums4)); // Expected: false
        
        System.out.println("\n=== Testing Bit Manipulation Approaches ===");
        
        // Test case for bit manipulation (small positive numbers)
        int[] numsSmall1 = {1, 2, 3, 3}; // Within range 0-63
        System.out.println("BitManip Test 1: " + solution.containsDuplicateBitManipulation(numsSmall1)); // Expected: true
        
        int[] numsSmall2 = {0, 1, 2, 5, 10}; // Within range 0-63
        System.out.println("BitManip Test 2: " + solution.containsDuplicateBitManipulation(numsSmall2)); // Expected: false
        
        int[] numsSmall3 = {63, 62, 61, 63}; // Edge of range
        System.out.println("BitManip Test 3: " + solution.containsDuplicateBitManipulation(numsSmall3)); // Expected: true
        
        // Test case with large numbers (falls back to HashSet)
        int[] numsLarge = {1000, 2000, 3000, 1000};
        System.out.println("BitManip Test 4 (fallback): " + solution.containsDuplicateBitManipulation(numsLarge)); // Expected: true
        
        System.out.println("\n=== Testing BitSet Approach ===");
        
        // Test BitSet approach with various ranges
        System.out.println("BitSet Test 1: " + solution.containsDuplicateBitSet(nums1)); // Expected: true
        System.out.println("BitSet Test 2: " + solution.containsDuplicateBitSet(nums2)); // Expected: false
        
        // Test with negative numbers
        int[] numsNegative = {-1, -2, -3, -1};
        System.out.println("BitSet Test 3 (negative): " + solution.containsDuplicateBitSet(numsNegative)); // Expected: true
        
        // Test with mixed positive and negative
        int[] numsMixed = {-100, 0, 100, 200, -100};
        System.out.println("BitSet Test 4 (mixed): " + solution.containsDuplicateBitSet(numsMixed)); // Expected: true
        
        System.out.println("\n=== Performance Comparison Notes ===");
        System.out.println("1. HashSet: Best general solution, O(n) time, O(n) space");
        System.out.println("2. Bit Manipulation (long): Fastest for small ranges (0-63), O(1) space");
        System.out.println("3. BitSet: Good for larger ranges, more memory efficient than HashSet for sparse data");
    }
}
