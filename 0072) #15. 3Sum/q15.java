import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class q15 {
    public static void main(String[] args) {
        
    }
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        Set<List<Integer>> uniqueTriplets = new HashSet<>();
         for(int i =0 ; i<nums.length ; i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
            int j = i+1;
            int k = n-1;
            while(j<k){
                int sum = nums[i] + nums[j] + nums[k];
                if(sum > 0){
                    k--;
                }
                else if (sum < 0){
                    j++;
                }
                else{
                    List<Integer> triplet = Arrays.asList(nums[i], nums[j], nums[k]);
                    uniqueTriplets.add(triplet);
                    k--;
                    j++;
                    while((j<k) && nums[j-1]==nums[j]) j++;
                    while((j<k) && nums[k+1]==nums[j]) j--;
                }
            }
         }
         return new ArrayList<>(uniqueTriplets);
    }
}
