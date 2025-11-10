public class ProductSales implements iProductSales{

    private String[] products ={"Microphone", "Speakers","Mixing Desk"};
    private int[][] sales = {
                            {300,250},
                            {150,200},
                            {700,600}
                            };
    private int SALESLIMIT = 500;



    public int[][] GetProductSales() {
        return sales;
    }


    public int GetTotalSales() {
        int total = 0;
        for (int i = 0; i < sales.length; i++) {
            for (int j = 0; j < sales[i].length; j++) {
                total += sales[i][j];
            }
        }
        return total;
    }


    public int GetSalesOverLimit() {
        int overlimit = 0;
        for (int i = 0; i < sales.length; i++) {
            for (int j = 0; j < sales[i].length; j++) {
                if (sales[i][j] > SALESLIMIT )
                    overlimit++;
            }
        }
        return overlimit;
    }


    public int GetSalesUnderLimit() {
        int underlimit= 0;
        for (int i = 0; i < sales.length ; i++) {
            for (int j = 0; j < sales[i].length; j++) {
                if (sales[i][j] <= SALESLIMIT)
                    underlimit++;
            }
        }
        return underlimit;
    }


    public int GetProductProcessed() {
        return sales[0].length;
    }


    public double GetAverageSales() {
        int total = GetTotalSales();
        int count = 0;
        for (int i = 0; i < sales.length; i++) {
            count += sales[i].length;
        }
        return (double) total/count;
    }
}
