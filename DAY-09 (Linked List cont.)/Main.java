public class Main{
    //PROBLEM-61 (Rotate List)
    //PROBLEM-143 (Reorder List)-on my own
    public void reorderList(ListNode head) {
        if(head == null) return;
        ListNode temp = head;
        int length = 1;
        while(temp.next!=null){
            length++;
            temp = temp.next;
        }
        ListNode t = head;
        int i = 0;
        if(length%2 == 1){
            while(i<length/2){
                ListNode lastprev = lastPrevNode(head);
                lastprev.next.next = t.next;
                t.next = lastprev.next;
                lastprev.next = null;
                if(t.next == null) break;
                t = t.next.next;
                i++;
            }
        }
        else{
            while(i<(length/2)-1){
                ListNode lastprev = lastPrevNode(head);
                lastprev.next.next = t.next;
                t.next = lastprev.next;
                lastprev.next = null;
                if(t.next == null) break;
                t = t.next.next;
                i++;
            }
        }
        ListNode a = head;
        while(a!=null){
            System.out.print(a.val + " ");
            a = a.next;
        }
    }
    public ListNode lastPrevNode(ListNode head){
        ListNode temp = head;
        while(temp.next.next!=null){
            temp = temp.next;
        }
        return temp;
    }
    //PROBLEM-1019 (Next Greater Node in Linked List) - on my own
    public int[] nextLargerNodes(ListNode head) {
        ListNode temp = head;
        int length = 1;
        while(temp.next!=null){
            length++;
            temp = temp.next;
        }
        int[] arr = new int[length];
        for(int i = 0;i<length;i++){
            arr[i] = 0;
        }
        ListNode t = head;
        for(int i = 0;i<arr.length-1;i++){
            ListNode a = t.next;
            while(a!=null){
                if(a.val>t.val) {
                    arr[i] = a.val;
                    break;
                }
                a = a.next;
            }
            t = t.next;
        }
        return arr;
    }
    //PROBLEM-1669 (Merge in between linked lists) - on my own
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode temp1 = list1;
        ListNode temp2 = list1;
        int i = 0;
        while(i<a-1){
            temp1 = temp1.next;
            temp2 = temp2.next;
            i++;
        }
        for(i = 0;i<(b-a)+1;i++){
            temp2 = temp2.next;
        }
        temp1.next = list2;
        while(temp1.next!=null){
            temp1 = temp1.next;
        }
        temp1.next = temp2.next;

        return list1;
    }
    //PROBLEM-2487 (Remove Nodes from Linked List)-TLE
    public static void main(String[] args) {
        
    }
}