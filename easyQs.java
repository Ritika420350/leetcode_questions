// #1
public int[] twoSum(int[] nums, int target){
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

// #9
//approach-1

public boolean isPalindrome(int x){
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


// #13

public int romanToInt(String s){
        HashMap<Character, Integer> map = new HashMap<>();  //creating hashmap
        //adding fixed values in hashmap
        map.put('I',1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int sum = map.get(s.charAt(0));  //adding 1st char value in sum

        for(int i=1; i<s.length(); i++){ // traverse on given string
            char preCh = s.charAt(i-1);  
            char currCh = s.charAt(i);

            int preVal = map.get(preCh);  //preCh value 
            int currVal = map.get(currCh);  //currCh value

            if((preCh == 'I' && (currCh == 'V' || currCh == 'X')) ||
                    (preCh == 'X' && (currCh == 'L' || currCh == 'C')) ||
                    (preCh == 'C' && (currCh == 'D' || currCh == 'M')))
            {
                sum -= 2 * preVal;  // formula for IV = 4, IX = 9 || XL = 40, XC = 90 || CD = 400 || CM = 900
            }

            sum += currVal; // else add direct values from hashmap

        }
        return sum;
    }


// #14

public String longestCommonPrefix(String[] strs) {
        StringBuilder prefix = new StringBuilder(strs[0]);  //adding first element of array
        StringBuilder temp = new StringBuilder();    //adding individual characters of string
        
        
        for(int i=1; i<strs.length; i++){
            String str = strs[i];

            if(str.length() == 0){  //if string is empty
            return "";
            }
            
            temp.setLength(0);  //empty temp
            int minLength = Math.min(str.length(), prefix.length());
            int j = 0;
            while(j<minLength){   // comparing element till shorter length
                if(str.charAt(j) == prefix.charAt(j)){
                    temp.append(str.charAt(j));
                    j++;
                }
                else {
                    break;
                }
            }
            prefix.setLength(0);   //empty prefix
            prefix.append(temp);   //add temp value to prefix
        }
        return prefix.toString();
    }


// #20

public boolean isValid(String s){
        Stack<Character> stack = new Stack<>();

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch == '(' || ch == '{' || ch == '['){
                stack.push(ch);
            }
            else{
                if(stack.isEmpty()){
                    return false;
                }

                char top = stack.pop();  //pop every opening parentheses
                if(ch == ')' && top != '('){  // ')' && '(' = true ')' && 'anything else' = false
                    return false;
                }
                else if (ch == '}' && top != '{') {  // '}' && '{' = true '{' && 'anything else' = false
                    return false;
                }
                else if (ch == ']' && top != '[') {   // ']' && '[' = true ']' && 'anything else' = false
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }


// #21

public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(-1);  // creating dummy node
        ListNode list3 = dummy;            // storing dummy
        
        while (list1 != null && list2 != null){   // list1 and list2 are not empty
            if(list1.val < list2.val){
                list3.next = new ListNode(list1.val);  //add list1 value to list3
                list3 = list3.next;                    //move list3 forward 
                list1 = list1.next;                    //move list1 forward
            }
            else if(list1.val > list2.val){
                list3.next = new ListNode(list2.val);  //add list2 value to list3
                list3 = list3.next;
                list2 = list2.next;                    //move list2 forward
            }
            else{   // if values are equal then add list1 value first then list2
                list3.next = new ListNode(list1.val); 
                list3 = list3.next;
                list3.next = new ListNode(list2.val);
                list3 = list3.next;

                list1 = list1.next; 
                list2 = list2.next;
            }
        }
        
        while (list1 != null){               // copy rest elements of list1 if left
            list3.next = new ListNode(list1.val);
            list3 = list3.next;
            list1 = list1.next;
        }
        while (list2 != null){               // copy rest elements of list2 if left
            list3.next = new ListNode(list2.val);
            list3 = list3.next;
            list2 = list2.next;
        }
        return dummy.next;   //return head of list3
    }


//#26

public int removeDuplicates(int[] nums){
        int k = 0;   //unique element
        int i = k+1;  // for iteration
        while(i<nums.length){
            if(nums[k] != nums[i]){  // if not equal = unique
                k++;                 // make space
                nums[k] = nums[i];   // store the ith element
            }else{           //if equal = not unique
                i++;        // move i forward
            }
        }
        return k+1;   // return length of unique elements
    }


//#27

public int removeElement(int[] nums, int val) {
        int k = -1, i = 0;  //k is element holder, i is iterator
        while (i<nums.length) { 
            if(nums[i] != val){    // if element is not equal to val
                k++;               // make space
                nums[k] = nums[i]; // store the element
            }
            i++;
        }
        return k+1;  //return number of array's all element except val
    }



//#28

//approach-1
public int strStr(String hayStack, String needle) {
        if(hayStack.length() < needle.length()) {//if haystack length is shorter there is no possibility for needle(not partly) existence
            return -1;
        }

        for(int i=0; i<=hayStack.length()-needle.length(); i++) {  //iterate haystack till maximum starting index
            int j = 0;
            while (j<needle.length() && hayStack.charAt(i+j) == needle.charAt(j)) {  //if characters are equal
                j++;                                                                 // then increase j
            }
            if(j == needle.length()) { // if needle exist in haystack
                return i;
            }
        }
        return -1; // if not exist
    }


//approach-2

public int strStr(String haystack, String needle) {
        return haystack.indexOf(needle);  // return first index of string(needle) in string(haystack)
    }



//#35

//approach-1 (time complexity => O(n))
public int searchInsert(int[] nums, int target) {
        if(target < nums[0]) {  // if target is less than array's elements
            return 0;
        }
        int i = 0;
        while (i<nums.length) {
            if(nums[i] == target) {  //if target exist
                return i;
            }
            i++;
        }
        int j = 1;
        if(i == nums.length) {   // if target not exist
            while (j<nums.length) {
                if(nums[j-1] < target && target < nums[j]) {   //find the position where it should be
                    return j;
                }
                j++;
            }
        }
        return j;    // if target is grater then last element of array return last index + 1
    }


//approach-2
public int searchInsert(int[] nums, int target) {  //shorter version of approach-1
        for(int i=0; i<nums.length; i++) {
            if(nums[i] >= target) {
                return i;
            }
        }
        return nums.length;
    }



// approach-3 (time complexity => O(logn)) -> satisfied leetcode t.c condition
public int searchInsert(int[] nums, int target) {
        int low = 0, high = nums.length-1;

        while(low <= high) {
            int mid = low + (high - low)/2;
            if (nums[mid] > target) {
                high = mid - 1;
            }
            else if (nums[mid] < target) {
                low = mid + 1;
            }
            else {     //if nums[mid] == target
                return mid;  
            }
        }
        return low;   //if element is lesser than array's element return 0th index if greater return nums.length index
    }


//#58

public int lengthOfLastWord(String s) {
        String[] words = s.split(" ");   //store individual word in array form
        int n = words.length-1;         //last index of array
        String lastWord = words[n];    //last word of array
        return lastWord.length();     //length of last word
    }


//#66

public int[] plusOne(int[] digits) {
        int n = digits.length-1;   //last index of array
        int carry = 0;

        if(digits[n] == 9) {  //if last element = 9
            digits[n] += 1;   //increase by 1
            // addition logic (right to left)
            for(int i=n; i>=0; i--) {
                int num = digits[i] + carry;

                int digit = num % 10;
                carry = num / 10;

                digits[i] = digit;
            }
            if(carry > 0) {    // if carry left
                int[] result = new int[digits.length + 1];  //creating new array
                result[0] = carry;
                for(int i=0; i<digits.length; i++) {  //coping rest elements digits -> result
                    result[i+1] = digits[i];
                }
                return result;
            }
        }else {   //if last element != 9
            digits[n] += 1;
        }
        return digits;
    }


//#69

public int mySqrt (int x) {
        if(x < 2) return x;  // because x is non-negative integer if x < 2 means x == 0 or 1

        long i = 1;    //if x is close to 2^31 so using int will exceed the 32-bit int limit, 
                      //causing an integer overflow and producing negative/incorrect numbers

        while(i*i <= x) { //when i will be greater than, x loop will stop
            i++;
        }
        return (int)(i-1);  //casting into int and return it
    }


//#88 t.c = O(m+n)

public void merge(int[] nums1, int m, int[] nums2, int n) {  //sort form right to left

        int i = m-1, j = n-1, x = nums1.length-1;

        while(i>=0 && j>=0) {        //comparing element 
            if(nums1[i] > nums2[j]) {
                nums1[x--] = nums1[i--];
            }else{
                nums1[x--] = nums2[j--];
            }
        }

        while (j>=0) {           //if nums[2] element left then copy-paste
            nums1[x--] = nums2[j--];
        }

    }













