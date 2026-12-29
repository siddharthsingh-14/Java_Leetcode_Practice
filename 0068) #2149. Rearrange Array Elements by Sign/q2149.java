import java.util.ArrayList;

class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        ArrayList<Integer> postive = new ArrayList<>();
        ArrayList<Integer> negative = new ArrayList<>();
        for(int i =0 ; i<n ; i++){
            if(nums[i]>0){
                postive.add(nums[i]);
            }
            else{
                negative.add(nums[i]);
            }
        }
        int[] result = new int[n];
        if(postive.size()>negative.size()){
            for(int i = 0; i<negative.size();i++){
                result[i*2]= postive.get(i);
                result[i*2 +1]= negative.get(i);
            }
            int index = 2*negative.size();
            for(int i =index;i<n;i++){
                result[i]=postive.get(index);
            }
        }
        else{
            for(int i = 0; i<postive.size();i++){
                result[i*2]= postive.get(i);
                result[i*2 +1]= negative.get(i);
            }
            int index = 2*postive.size();
            for(int i = index;i<n;i++){
                result[i]=negative.get(index);
            }
        }
        return result;        
    }

}

