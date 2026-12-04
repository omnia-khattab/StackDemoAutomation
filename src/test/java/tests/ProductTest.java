package tests;

import baseTests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.ProductPage;

public class ProductTest extends BaseTest {
    //verify that the product page is loaded correctly
    @Test
    public void verifyProductPageIsLoadedCorrectly(){
        productPage = new ProductPage(driver);
        Assert.assertEquals(productPage.getActualProductCount(25),"25 Product(s) found.","The product page is not loaded correctly");
    }

    /*@Test
    public void verifyThatExactProductDetailsIsDisplayedCorrectly(){
        productPage = new ProductPage(driver);
        Assert.assertEquals(productPage.getActualProductTitle(0),"iPhone 12","The product title is not displayed correctly");
        Assert.assertEquals(productPage.getActualProductPrice(0),"799","The product price is not displayed correctly");
        Assert.assertTrue(productPage.getActualProductImage(0).contains("/static/iPhone12-device-info.png"),"The product image is not displayed correctly");
    }*/
    @DataProvider(name="users")
    public Object[][] users(){
        return new Object[][]{
                {"demouser","testingisfun99"},
                {"image_not_loading_user","testingisfun99"}
        };
    }
    @Test(dataProvider = "users")
    public void verifyThatEveryProductDetailsAreDisplayedCorrectly(String username, String password){
        //Add login here to check the test functionality when the user = image_not_loading_user
        signInPage = productPage.navigateToSignInPage();
        signInPage.loginBy(username, password);
        productPage = new ProductPage(driver);
        for(int i=0;i<productPage.productCount();i++){
            Assert.assertNotNull(productPage.getActualProductTitle(i),"The product title not displayed for product index: "+i);
            Assert.assertNotNull(productPage.getActualProductPrice(i),"The product price not displayed for product index: "+i);
            Assert.assertTrue(productPage.getActualProductImage(i).contains("/static/"),"The product image not displayed for product index: "+i);
        }
    }

    @Test
    public void verifyThatTheBrandFilterIsWorkingCorrectly(){
        String[] brands = {"Apple", "Samsung", "Google", "OnePlus"};
    }
    @DataProvider(name = "brandFilters")
    public Object[][] brandFilters() {
        return new Object[][]{
                {new String[] {"Apple"},9},
                {new String[]{"Samsung"},7},
                {new String[]{"Google"},3},
                {new String[]{"OnePlus"},6},
                {new String[]{"OnePlus","Samsung"},13},
                {new String[]{"Apple","Google"},12},
                {new String[]{"Apple","OnePlus"},15},
                {new String[]{"Apple","Samsung","Google"},19},
                {new String[]{"Apple","Samsung","Google","OnePlus"},25}
        };
    }
    @Test(dataProvider = "brandFilters")
    public void verifyThatSelectingMultipleBrandsIsWorkingCorrectly(String[] brands,int productCount) {
        productPage = new ProductPage(driver);
        productPage.selectBrandFilters(brands);
        Assert.assertTrue(
                productPage.getActualProductCount(productCount).contains(
                        productCount + " Product(s) found."
                ),
                "incorrect product count for the selected brands"
        );
        Assert.assertTrue(
                productPage.isProductNameEqualToBrand(brands),
                "Not all products are from the selected brands"
        );
    }

    //Test to verify that the product sorting by price is working correctly
    @DataProvider(name="priceSorting")
    public Object[][] priceSorting(){
        return new Object[][]{
                {"Lowest to highest"},
                {"Highest to lowest"}
        };
    }
    @Test(dataProvider = "priceSorting")
    public void verifyThatProductSortingIsWorkingCorrectly(String sortOption){
        productPage = new ProductPage(driver);
        productPage.selectPriceByText(sortOption);
        Assert.assertEquals(productPage.getSelectedPriceOption(), sortOption, "The product sorting functionality is not working correctly");

        if (sortOption.equals("Lowest to highest")) {
            Assert.assertTrue(productPage.isPriceSortedAscending(), "Products prices are not sorted in an ascending order");
        } else {
            Assert.assertTrue(productPage.isPriceSortedDescending(), "Products prices are not sorted in a descending order");
        }
    }

    //Test Sorting and Filter Together
    @DataProvider(name = "sortAndFilter")
    public Object[][] sortAndFilter() {
        return new Object[][]{
                {new String[] {"Apple"},"Lowest to highest",9},
                {new String[]{"Apple"},"Highest to lowest",9},
                {new String[]{"Google"},"Lowest to highest",3},
                {new String[]{"OnePlus"},"Highest to lowest",6},
                {new String[]{"OnePlus","Samsung"},"Lowest to highest",13},
                {new String[]{"Apple","Google"},"Highest to lowest",12},
                {new String[]{"Apple","OnePlus"},"Highest to lowest",15},
                {new String[]{"Apple","Samsung","Google"},"Highest to lowest",19}
        };
    }
    @Test(dataProvider = "sortAndFilter")
    public void verifyThatSortingAndFilterAreWorkingTogether(String[] brands, String sortOption, int productCount){
        productPage = new ProductPage(driver);
        productPage.selectBrandFilters(brands);
        productPage.selectPriceByText(sortOption);
        Assert.assertEquals(
                productPage.getSelectedPriceOption(), sortOption,
                "The product sorting by price is not working correctly"
        );
        Assert.assertTrue(
                productPage.getActualProductCount(productCount).contains(
                        productCount + " Product(s) found."
                ),
                "incorrect product count for the selected brands"
        );
        Assert.assertTrue(
                productPage.isProductNameEqualToBrand(brands),
                "Not all products are from the selected brands"
        );
        if(sortOption.equals("Lowest to highest")){
            Assert.assertTrue(productPage.isPriceSortedAscending(),"Products prices are not sorted in an ascending order");
        }else{
            Assert.assertTrue(productPage.isPriceSortedDescending(),"Products prices are not sorted in a descending order");
        }
    }
    @Test
    public void verifyThatProductAddedToCartAndCartCountIsUpdated(){
        productPage = new ProductPage(driver);
        productPage.clickAddToCartButton();
        Assert.assertEquals(
                productPage.getActualCartCount(), "1",
                "The cart count is not updated correctly after adding product to the cart"
        );
    }

}
