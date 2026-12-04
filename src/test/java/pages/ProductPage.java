package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ProductPage {
    WebDriver driver;
    WebDriverWait wait;
    By productFoundMessage = By.xpath("//small[@class='products-found']");
    By addToCartButton = By.xpath("//div[@class='shelf-item__buy-btn']");
    By cartIcon = By.xpath("//div[@class='float-cart__content']");
    By cartCount = By.xpath("//span[@class='bag__quantity']");
    By sortDropdown = By.cssSelector(".sort select");
    By productTitle = By.cssSelector(".shelf-item__title"); //list of product titles
    By productPrice = By.cssSelector(".shelf-item__price .val b"); //list of product prices
    By productImage = By.cssSelector(".shelf-item__thumb img"); //list of product images
    By productCard = By.cssSelector(".shelf-item"); //list of product items

    //Sign-in
    By signInButtonBy = By.id("signin");
    By loggedInUsernameBy = By.className("username");
    String expectedLogoutText = "Logout";

    public ProductPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    //Get the actual product count message displayed on the page
    public String getActualProductCount(int expectedCount) {
        String expectedTextMessage = expectedCount + " Product(s) found.";
        wait.until(ExpectedConditions.textToBe(productFoundMessage, expectedTextMessage));
        return driver.findElement(productFoundMessage).getText();
    }

    /***********************************************Product Details****************************************************/
    public String getActualProductTitle(int index) {
        List<WebElement> productTitles = driver.findElements(productTitle);
        return productTitles.get(index).getText();
    }
    /* public String getExpectedProductTitle(int index){
        return driver.findElements(productTitle).get(index).getText();
    }*/
    public String getActualProductPrice(int index) {
        List<WebElement> productPrices = driver.findElements(productPrice);
        return productPrices.get(index).getText();
    }

    public String getActualProductImage(int index) {
        List<WebElement> productImages = driver.findElements(productImage);
        return productImages.get(index).getAttribute("src");
    }

    public List<WebElement> getAllProduct() {
        return driver.findElements(productCard);
    }
    public int productCount() {
        return getAllProduct().size();
    }

    /***********************************************FILTER PRODUCT BY BRAND********************************************/

    //Get the brand filter element based on the brand name
    public By getBrandFilterElement(String brand) {
        return By.xpath("//input[@value='"+brand+"']/following-sibling::span");
    }

    //Filter Products by brand name
    public void selectBrandFilters(String[] brands) {
        for (String brand : brands) {
            driver.findElement(getBrandFilterElement(brand)).click();
        }
    }

   // Check if the product titles match the selected brand filters
    public boolean isProductNameEqualToBrand(String[] brands){
        return wait.until(driver1 -> {
            List<WebElement> productTitles = driver.findElements(productTitle);
            if (productTitles.isEmpty()) {
                return false;
            }
            for (WebElement title : productTitles) {
                String titleText = title.getText().toLowerCase();
                boolean brandMatched = false;
                for (String brand : brands) {
                    if (matcheBrandWithActualTitle(titleText, brand.toLowerCase())) {
                       brandMatched = true;
                        break;
                    }
                }
                if (!brandMatched) {
                    return false;
                }
            }
            return true;
        });
    }
    private boolean matcheBrandWithActualTitle(String titleText, String brand) {
        switch (brand) {
            case "apple":
                return titleText.contains("iphone");
            case "samsung":
                return titleText.contains("galaxy");
            case "google":
                return titleText.contains("pixel");
            case "oneplus":
                return titleText.contains("one plus");
            default:
                return titleText.contains(brand);
        }
    }
    /******************************************ٍSORTING PRICES**********************************************************/
    //Sort Products by price
    public void selectPriceByText(String text) {
        WebElement dropdownElement = driver.findElement(sortDropdown);
        Select select = new Select(dropdownElement);
        select.selectByVisibleText(text);
    }
    public String getSelectedPriceOption() {
        WebElement dropdownElement = driver.findElement(sortDropdown);
        Select select = new Select(dropdownElement);
        return select.getFirstSelectedOption().getText();
    }
    //Get all product prices to check the sorting functionality
    public List<Double> getAllProductPrices(){
        List<WebElement> priceElements = driver.findElements(productPrice);
        List<Double> actualPrices = new ArrayList<>();
        for (WebElement priceElement: priceElements){
            actualPrices.add(Double.valueOf(priceElement.getText()));
        }
        //System.out.println("Actual Prices: " + actualPrices);
        return actualPrices;
    }
    //Are products are sorted in ascending order
    public boolean isPriceSortedAscending(){
        wait.until(driver1 -> {
            List<Double> prices = getAllProductPrices();
            if (prices.isEmpty()) {
                return false;
            }
            for (int i = 0; i < prices.size() - 1; i++) {
                if (prices.get(i) > prices.get(i + 1)) {
                    return false;
                }
            }
            System.out.println("Ascending Prices: " + prices);
            return true;
        });
        return true;

    }
    //Are products are sorted in descending order
    public boolean isPriceSortedDescending(){
       wait.until(driver1 -> {
            List<Double> prices = getAllProductPrices();
            if (prices.isEmpty()) {
                return false;
            }
            for (int i = 0; i < prices.size() - 1; i++) {
                if (prices.get(i) < prices.get(i + 1)) {
                    return false;
                }
            }
            System.out.println("Descending Prices: " + prices);
            return true;
        });
       return true;

    }
    /*************************************************CART*************************************************************/
    //Click on the add to cart button of the first product
    public void clickAddToCartButton() {
        driver.findElement(addToCartButton).click();
    }

    public String getActualCartCount(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartCount));
        return driver.findElement(cartCount).getText();
    }

   /*************************************************Sign-in & Logout****************************************************/

   public SignInPage navigateToSignInPage() {
       wait.until(ExpectedConditions.elementToBeClickable(signInButtonBy)).click();
       return new SignInPage(driver);
   }

    public String getLoggedInUsername() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loggedInUsernameBy)).getText();
    }

    public String getSignInButtonText() {
        return driver.findElement(signInButtonBy).getText();
    }

    public String getExpectedLogoutText() {
        return expectedLogoutText;
    }

    public boolean isUserLoggedIn() {
        return !driver.findElements(loggedInUsernameBy).isEmpty();
    }

    public void clickLogout() {
        driver.findElement(signInButtonBy).click();
    }



}
