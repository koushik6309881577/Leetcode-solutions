/*class StockSpanner {

    ArrayList<Integer> arr = new ArrayList<>();

    public StockSpanner() {

    }

    public int next(int price) {

        arr.add(price);

        int count = 1;

        for(int i = arr.size()-2; i >= 0; i--) {

            if(arr.get(i) <= price)
                count++;
            else
                break;
        }

        return count;
    }
}*/
class StockSpanner {
Stack<int []>s= new Stack<>();
        int i=0;
    public StockSpanner() {
        
        
        
    }
    
    public int next(int price) {
        int span;
        while(!s.isEmpty() && price>=s.peek()[0])
        {
            s.pop();
        
        

        }
        if(s.isEmpty())
        span=i+1;
        else
        span=i-s.peek()[1];
        
    
            s.push(new int[]{price,i});

        
        
        
        i++;
        return span;

        
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */