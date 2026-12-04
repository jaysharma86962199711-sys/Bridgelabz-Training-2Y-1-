public class QueueImp {

    int arr[] = new int[5];
    int front;
    int rear;
    int size;
    public void enQueue(int data){

    if(arr.length==rear){
        System.out.println("stack is full");
    }
    arr[rear]=data;
    rear++;
    size++;

}
public void display(){
        for(int i=front;i<rear;i++){
            System.out.println(arr[i]+"");
        }
    System.out.println();
}
public void deQueue(){
        if(size==0){
            System.out.println("queue if Empty");
            return;
        }
        int data = arr[front];
        front++;
        size--;
    System.out.println(data +"Element removed");
}
    public static void main(String[]args){
         QueueImp q1 = new QueueImp();

        q1.enQueue(1);
        q1.enQueue(2);
        q1.enQueue(3);
        q1.enQueue(4);

    }
}
