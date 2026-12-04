// #2
public ListNode addTwoNumbers(ListNode l1, ListNode l2){
        int carry = 0;
        ListNode dummy = new ListNode(-1);  // result liked list
        ListNode l3 = dummy;   //points to the last node

        while (l1 != null || l2 != null || carry != 0){
            int val1 = (l1 != null) ? l1.val : 0;  //ternary operator
            int val2 = (l2 != null) ? l2.val : 0;

            int sum = val1 + val2 + carry;   //sum of l1 node and l2 node
            int digit = sum % 10;            // if sum = 10 then digit is 0
            carry = sum/10;                  // and carry is 1

            l3.next = new ListNode(digit);  //adding node in l3
            l3 = l3.next;                //move forward

            if(l1 != null){   //move forward in l1
                l1 = l1.next;
            }
            if(l2 != null){   //move forward in l2
                l2 = l2.next;
            }
        }
        return dummy.next;   //return result linked list 1st node(head)
    }
