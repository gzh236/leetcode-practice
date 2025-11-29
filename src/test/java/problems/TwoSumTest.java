package problems;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Two Sum")
class TwoSumTest {
    
    private final TwoSum solution = new TwoSum();
    
    @Test
    @DisplayName("Example 1: [2,7,11,15], target=9 → [0,1]")
    void testExample1() {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] result = solution.twoSum(nums, target);
        
        // Result should contain indices 0 and 1
        assertThat(result).containsExactlyInAnyOrder(0, 1);
    }
    
    @Test
    @DisplayName("Example 2: [3,2,4], target=6 → [1,2]")
    void testExample2() {
        int[] nums = {3, 2, 4};
        int target = 6;
        int[] result = solution.twoSum(nums, target);
        
        assertThat(result).containsExactlyInAnyOrder(1, 2);
    }
    
    @Test
    @DisplayName("Example 3: [3,3], target=6 → [0,1]")
    void testExample3() {
        int[] nums = {3, 3};
        int target = 6;
        int[] result = solution.twoSum(nums, target);
        
        assertThat(result).containsExactlyInAnyOrder(0, 1);
    }
    
    @Test
    @DisplayName("Edge case: Negative numbers")
    void testNegativeNumbers() {
        int[] nums = {-1, -2, -3, -4, -5};
        int target = -8;
        int[] result = solution.twoSum(nums, target);
        
        // -3 + -5 = -8, indices [2, 4]
        assertThat(result).containsExactlyInAnyOrder(2, 4);
    }
}
