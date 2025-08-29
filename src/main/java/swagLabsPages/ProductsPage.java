package swagLabsPages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductsPage
{
	@FindBy(xpath = "//select[@class='product_sort_container']")
	private WebElement sortDropdown;
	
	@FindBy(xpath = "//*[local-name()='svg' and @class='svg-inline--fa fa-shopping-cart fa-w-18 fa-3x ']")
	private WebElement addCart;
	
	@FindBy(xpath = "//button[text()='Open Menu']")
	private WebElement menu;
	
	@FindBy(xpath ="//div[text()='Sauce Labs Backpack']")
	private WebElement sauceLabsBackpack ;
	
	@FindBy(xpath ="//div[text()='Sauce Labs Bike Light']")
	private WebElement sauceLabsBackLight ;
	
	@FindBy(xpath ="//div[text()='Sauce Labs Bolt T-Shirt']")
	private WebElement sauceLabsBoltTshirt ;
	
	@FindBy(xpath ="//div[text()='Sauce Labs Fleece Jacket']")
	private WebElement sauceLabsFleeceJacket ;
	
	@FindBy(xpath ="//div[text()='Sauce Labs Onesie']")
	private WebElement sauceLabsOnesie ;
	
	@FindBy(xpath ="//div[text()='Test.allTheThings() T-Shirt (Red)']")
	private WebElement sauceLabsRedTshirt ;
	
	@FindBy(xpath = "//div[text()='29.99']/following-sibling::button[text()='ADD TO CART']")
	private WebElement slbAddtocart ;
	
	@FindBy(xpath = "//div[text()='9.99']/following-sibling::button[text()='ADD TO CART']")
	private WebElement slblAddtocart ;
	
	@FindBy(xpath = "//div[text()='9.99']/following-sibling::button[text()='ADD TO CART']")
	private WebElement slbtAddtocart ;
	
	
	

}
