class Cashier {

    int n ;
    int discount;
    Map<Integer,Integer> map = new HashMap<>();
    int customerCount = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for(int i = 0;i < products.length;i++){
            int id = products[i];
            int price = prices[i];

            map.put(id , price);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        customerCount++;
        double bill = 0;

        for(int i =0;i < product.length;i++){
            int id = product[i];
            int count = amount[i];

            bill += (double) map.get(id) * count;
        }
        if(customerCount == n){
            customerCount = 0;

            bill = bill*((100 - discount) / 100.0);
        }
        return bill;

    }
}


/*class Cashier {
    private final int n;
    private final int discount;
    private final Map<Integer, Integer> map = new HashMap<>();
    private int customerCount = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }
    public double getBill(int[] product, int[] amount) {
        customerCount++;
        long subtotal = 0;

        for (int i = 0; i < product.length; i++) {
            subtotal += (long) map.get(product[i]) * amount[i];
        }
        if (customerCount == n) {
            customerCount = 0;
            return subtotal * ((100 - discount) / 100.0);
        }
        return subtotal;
    }
}*/

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */