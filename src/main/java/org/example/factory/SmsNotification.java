package org.example.factory;

public class SmsNotification implements Notification{
    @Override
    public void send() {
        System.out.println(" send sms notification");
        int[] nums = {0, -1, 4, 2, 3, -3, -4};
        //o/p = {-1, -3, -4,0, 2, 3, 4};
        int r = nums.length-1;
        int l = 0;
        while (l <r) {
           while (nums[l] >=0 && l < r)
                l++;

            while(nums[r] < 0 && r > l)
                r--;

            if(l < r) {
               int temp = nums[l];
               nums[l] = nums[r];
               nums[r] = temp;
               l++;
               r--;
            }
        }
        for (int i = 0; i< nums.length; i++){
            System.out.println(nums[i]);
        }

    }
}
