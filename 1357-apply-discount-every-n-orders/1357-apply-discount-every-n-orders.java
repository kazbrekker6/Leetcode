class Cashier {
    private int n, discount, count = 0;
    private Map<Integer, Integer> priceMap = new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this. discount = discount;
        for(int i =0 ; i < products.length; i++){
            priceMap.put(products[i] , prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        int total = 0;
        for (int i = 0; i < product.length; i++)
            total += priceMap.get(product[i]) * amount[i];
        return count % n == 0 ? total * (1 - discount / 100.0) : total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */