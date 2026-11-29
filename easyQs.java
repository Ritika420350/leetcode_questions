// #1
static int[] twoSum(int[] nums, int target){
  for(int i=0; i<nums.length-1; i++){
    for(int j=i+1; j<nums.length; j++){
      int sum = nums[i] + nums[j];
      if(sum == target){
        return new int[]{i,j};
      }
    }
  }
  return new int[]{};
}

// #2
//approach-1

static boolean isPalindrome(int x){
        if(x < 0){  // negative number is not palindrome
            return false;
        }
        if(x >= 0 && x < 10){  // for single digit
            return true;
        }

        int num = x;
        int c = 0;
        while(num > 0){    // count digit
            num = num / 10;
            c++;
        }           

        int first = (int) (x / Math.pow(10, c-1));  // access first digit
        int last = x % 10;                          // access last digit

        if(first != last){    //comparing if not equal
            return false;
        }

        int remFirst = (int)(x % Math.pow(10, c-1));  //remove first digit
        int remaining = remFirst / 10;   //after removing last digit remaining number

        return isPalindrome(remaining);
    }

// approach-2

static int reverse(int og, int newNum){
        if(og >= 0 && og < 10){     // for single digit
            return newNum * 10 + og;   //add directly into revNum
        }
        int lastDigit = og % 10;    // taking last digit
        newNum = newNum * 10 + lastDigit;   //adding to revNum
        int remaining = og / 10;      //removing last digit from og
        return reverse(remaining, newNum);
    }
static boolean isPalindrome(int x){
        if(x < 0){
            return false;
        }
        int revNum = reverse(x, 0);
        return x == revNum;
    }



