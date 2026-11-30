class Cashier {
    private Map<Integer, Integer> m = new HashMap<>();
    private int n, d, c = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.d = discount;
        for (int i = 0; i < products.length; i++) {
            m.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        double b = 0;
        for (int i = 0; i < product.length; i++) {
            b += m.get(product[i]) * amount[i];
        }
        return ++c % n == 0 ? b * (100 - d) / 100.0 : b;
    }
}