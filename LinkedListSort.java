

class LinkedListNode{
    
    int info ;
    int pointer ;

    LinkedListNode(int d , int n){
        info= d;
        pointer =n;
    }
}
public class LinkedListSort {

    public static void main(String[] args) {
        LinkedListNode[] list ={
           new LinkedListNode(3, 2),
            new LinkedListNode(1, 3),
            new LinkedListNode(4, -1),
            
            new LinkedListNode(2, 0)
        };
        int StartIndex =-1;
        boolean Next []=new boolean[list.length];

        for (LinkedListNode node : list){
            if(node.pointer!=-1){
                Next[node.pointer] =true;
            }
        }
        
        for(int i=0;i<list.length;i++){
            if(!Next[i]){
                StartIndex=i;
                break;
            }
        }

        int index =StartIndex;
        while( index != -1){
            System.out.println(list[index].info +"");
            index=list[index].pointer;

        }

    }
}