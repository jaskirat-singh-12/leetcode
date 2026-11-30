class Cashier {

    int count = 0;
    HashMap<Integer, Integer> map = new HashMap<>();
    int nth, dis;
    double MOD = Math.pow(10, 5);

    public Cashier(int n, int discount, int[] products, int[] prices) {
        for(int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
        nth = n;
        dis = discount;
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill = 0;
        count++;

        for(int i = 0; i < product.length; i++) {
            bill += (map.get(product[i]) * amount[i]);
        }
        if(count == nth){
            count = 0;
            return bill * ((100.0 - dis) / 100.0);
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */