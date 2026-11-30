class Cashier {
    private final int n;
    private final int discount;
    private final int[] priceByProductId;
    private int customerCount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;
        this.priceByProductId = new int[201];
        for (int i = 0; i < products.length; i++) {
            this.priceByProductId[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;

        long subtotal = 0;
        for (int j = 0; j < product.length; j++) {
            int unitPrice = priceByProductId[product[j]];
            subtotal += (long) unitPrice * amount[j];
        }

        if (customerCount % n == 0) {
            return subtotal * ((100.0 - discount) / 100.0);
        }

        return (double) subtotal;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */