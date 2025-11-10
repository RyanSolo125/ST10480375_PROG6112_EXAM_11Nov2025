import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;



    public class ProductSalesTest {
        int[][] sales = {
                {300, 150, 700},
                {250, 200, 600}
        };

        ProductSales prodsale = new ProductSales();

        @Test
        public void CalculateTotalSales_ReturnsTotalSales(){
            int expectedTotal = 2200;
            int actualTotal = prodsale.TotalSales(sales);
            assertEquals(expectedTotal,actualTotal, "Should be 2200");
        }

        @Test
        public void AverageSales_ReturnsAverageProductSales() {
            double expectedAverage = 367;
            double actualAverage = prodsale.AverageSales(sales);
            assertEquals(expectedAverage,actualAverage, "Should be 367");
        }
    }


