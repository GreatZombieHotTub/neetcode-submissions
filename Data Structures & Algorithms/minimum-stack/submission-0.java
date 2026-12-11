class MinStack {
    private Node top;
    

    public MinStack() { //constructor
        
    }
    
    public void push(int val) {
        if(top==null){
            top=new Node(val,val,null);
        }
        else{
            Node curr;
            curr=new Node(val, Math.min(top.min,val), top);
            top=curr;
        }
        
    }
    
    public void pop() {
        top=top.next;
        
    }
    
    public int top() {
        return top.val;
        
    }
    
    public int getMin() {
        return top.min;
        
    }

    private class Node{
        int val;
        int min;
        Node next;

        Node(int a, int b, Node c){
            this.val=a;
            this.min=b;
            this.next=c;
        }

    }
}
