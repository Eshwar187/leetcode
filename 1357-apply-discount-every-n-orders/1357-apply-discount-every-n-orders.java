class Cashier {
    private int n, discount, count;
    private int[] prices;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.prices = new int[201];

        for (int i = 0; i < products.length; i++) {
            this.prices[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            bill += prices[product[i]] * amount[i];
        }

        count++;

        if (count % n == 0) {
            bill *= (100 - discount) / 100.0;
        }

        return bill;
    }
}