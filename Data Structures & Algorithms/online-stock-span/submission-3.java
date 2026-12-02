class StockSpanner {
    private Stack<int[]> stock;
    public StockSpanner() {
        stock=new Stack<>();
    }
    
    public int next(int price) {
        int spam=1;
        while(!stock.isEmpty() && stock.peek()[0]<=price){
            spam+=stock.pop()[1];
        }
        stock.push(new int[]{price,spam});

        return spam;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */