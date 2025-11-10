
public class Main {
    public static void main(String[] args) {


        int[][] sales = {
                        {300, 150, 700},
                        {250, 200, 600}
                        };

        ProductSales prodsale = new ProductSales();

        int total = prodsale.TotalSales(sales);
        double average = prodsale.AverageSales(sales);
        int max = prodsale.MaxSale(sales);
        int min = prodsale.MinSale(sales);


        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("________________________________________________");
        System.out.println("Total sales:   " + total);
        System.out.println("Average sales: " + Math.round(average));
        System.out.println("Maximum sale:  " + max);
        System.out.println("Minimum sale:  " + min);
        System.out.println("________________________________________________");

    }
}