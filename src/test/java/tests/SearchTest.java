package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductsPage;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class SearchTest extends BaseTest {

    @DataProvider(name = "keywords")
    public Object[][] keywords() {
        return new Object[][]{{"Tshirt"}, {"Jeans"}, {"Top"}};
    }

    @Test(dataProvider = "keywords",
            description = "Search products by keyword and verify results",
            priority = 3)
    public void searchReturnsMatchingProducts(String keyword) {
        ProductsPage products = new HomePage(driver).open()
                .goToProducts()
                .search(keyword);

        assertEquals(products.pageTitle().toUpperCase(), "SEARCHED PRODUCTS");

        List<String> names = products.productNames();
        assertFalse(names.isEmpty(), "Không có kết quả cho từ khóa: " + keyword);
        assertTrue(names.stream().anyMatch(n -> n.toLowerCase().contains(keyword.toLowerCase())),
                "Không có sản phẩm nào có tên chứa '" + keyword + "': " + names);
    }
}