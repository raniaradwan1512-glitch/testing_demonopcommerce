package pages;
import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }



    // Locators
    @FindBy(css = "a[href='/books']")
    private WebElement booksCategory;

    @FindBy(linkText = "First Prize Pies")
    private WebElement book;

    @FindBy(id = "add-to-cart-button-37")
    private WebElement addToCartButton;

    @FindBy(className = "qty-input")
    private WebElement quantityField;

    @FindBy(css = "span[id^='price-value']")
    private WebElement priceField;

    @FindBy(className = "product-name")
    private WebElement productNameField;

    @FindBy(className = "product-unit-price")
    private WebElement productUnitPriceField;

    @FindBy(className = "ico-cart")
    private WebElement cartButton;

    @FindBy(className = "remove-btn")
    private WebElement removeItemButton;

    @FindBy(name = "continueshopping")
    private WebElement continueShoppingButton;

    @FindBy(className = "product-subtotal")
    private WebElement subTotalCartPage;

    @FindBy(xpath = "//*[contains(text(),'Your Shopping Cart is empty!')]")
    private WebElement emptyCart;





    public class ProductInfo {
        public String name;
        public String price;
        public String quantity;

        public ProductInfo(String name, String price, String quantity) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }
    }

    // Actions
    public void moveToProduct() {
        click(booksCategory);
        click(book);
    }
    public void moveToCart() {
        refreshPage(cartButton);
        click(cartButton);
    }
    public ProductInfo addToCart(String quantity) {
        setText(quantityField, quantity);
        String productName=getText(productNameField);
        String price=getText(priceField);
        click(addToCartButton);

        return new ProductInfo(productName,price,quantity);
    }



    public Boolean changeQuantity(String amount) throws InterruptedException {
        setTextEnter(quantityField, amount);
        String price = getText(productUnitPriceField);
        String subTotal = getText(subTotalCartPage);
        String quantity = getValue(quantityField);
        if (subTotal.equals(price) && !quantity.equals((amount))) {
            wait.until(driver ->
                    !subTotal.equals(price)
            );
        }
        double priceDouble = Double.parseDouble(price.replace("$", ""));
        double subTotalDouble = Double.parseDouble(subTotal.replace("$", ""));
        return Math.abs(subTotalDouble - (priceDouble * 3)) < 0.01 && quantity.equals("3");


    }

    public boolean isAdded(ProductInfo info) {
        String productName = getText(productNameField);
        String quantity = getValue(quantityField);
        String price = getText(productUnitPriceField);

        return (
                productName.equals(info.name)&
                price.equals(info.price)&
                quantity.equals(info.quantity)
                        );
    }

    public boolean isCartEmpty() {
        return isDisplayed(emptyCart);
    }

    public boolean isCartContainItems(){
        return isDisplayed(quantityField);
    }

    public void emptyCart(){
        moveToCart();
        click(removeItemButton);
    }

}

