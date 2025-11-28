package org.anugraha.indigo.pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
// LOGIN PAGE
public class LoginPage {
	 @FindBy(css = "input.inputMaterial[name='userName']")
	    private WebElement usernameField;
	    
	    @FindBy(css = "input.inputMaterial[name='password']")
	    private WebElement passwordField;
	    
	    @FindBy(xpath = "//input[@type='submit']")
	    private WebElement loginButton;
	    
//Constructor
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement username() {
		return usernameField;
	}
	public WebElement password() {
		return passwordField;
	}
	public WebElement login() {
		return loginButton;
	}
 
}