class Solution {
    public long subArrayRanges(int[] nums) {

        //By, using the Bruete force approch
        /*
        int n=nums.length;
        int sum=0;

        for(int i=0;i<n;i++){

            int min=nums[i];
            int max=nums[i];

            for(int j=i;j<n;j++){

                min=Math.min(min,nums[j]);
                max=Math.max(max,nums[j]);

                sum+=(max-min);
            }
        }
        return sum;
        */ 
        //which performs the operations in O(n^n)-O(n^2) values

        //Optimised approach using the stack
        return sumMax(nums) - sumMin(nums);
    }
     public long sumMax(int[] nums) {

        int n = nums.length;
        int[] stack = new int[n];
        int top = -1;
        long sum = 0;

        for (int i = 0; i <= n; i++) {

            while (top != -1 &&
                  (i == n || nums[stack[top]] <= nums[i])) {

                int mid = stack[top--];
                int left = top == -1 ? -1 : stack[top];

                long count = (long)(mid - left) * (i - mid);

                sum += count * nums[mid];
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        return sum;
    }

    public long sumMin(int[] nums) {

        int n = nums.length;
        int[] stack = new int[n];
        int top = -1;
        long sum = 0;

        for (int i = 0; i <= n; i++) {

            while (top != -1 &&
                  (i == n || nums[stack[top]] >= nums[i])) {

                int mid = stack[top--];
                int left = top == -1 ? -1 : stack[top];

                long count = (long)(mid - left) * (i - mid);

                sum += count * nums[mid];
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        return sum;
    }
}