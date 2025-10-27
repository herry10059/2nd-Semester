// sort linked list
class LinkedListNode{
    int data ;
    int index ;

    LinkedListNode(int d , int n){
        data = d;
        index = n;
    } 
    

}


public class Linked{
    public static void main(String[] args) {
        LinkedListNode[] list = {
            new LinkedListNode(3, 2),
            new LinkedListNode(1, 3),
            new LinkedListNode(4, -1),
            new LinkedListNode(2, 0)
        };

        int StartIndex = -1;
        boolean[] Next = new boolean[list.length];

        for (LinkedListNode node : list) {
            if (node.index != -1) {
                Next[node.index] = true;
            }
    }
    for (int i = 0; i < list.length; i++) {
            if (!Next[i]) {
                StartIndex = i;
                break;
            }
        }

        int index = StartIndex;
        while (index != -1) {
            System.out.println(list[index].data + " ");
            index = list[index].index;
        }
}
}