package org.anugraha.indigo.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class UserDocs_TraineePage {
	
	 private WebDriver driver;
	
	// ====================== BECOME USER FLOW ======================

		    //** Link for navigating to "Become User" page */
		    @FindBy(xpath = "//a[@href='superUser.get']")
		    private WebElement becomeUserLink;

		    //** Text box for entering user name in Become User flow */
		    @FindBy(xpath = "//input[@name='username']")
		    private WebElement becomeUserTextbox;

		    //** Button to confirm and become a user after entering username */
		    @FindBy(xpath = "//button[@id='update']")
		    private WebElement becomeUserButton;

		    // ====================== USER DOCS NAVIGATION ======================

		    //** Side menu link for navigating to "User Docs" */
		    @FindBy(xpath = "//span[@class='site-menu-title' and normalize-space(text())='User Docs']")
		    private WebElement userDocsMenu;

		    //** Tab for Training documents */
		    @FindBy(css = "li#TrainingDiv > a.tab-link")
		    private WebElement trainingTab;

		    //** Tab for Other documents */
		    @FindBy(css = "li#OthersDiv > a.tab-link")
		    private WebElement othersTab;

		    //** Search input field in User Docs table */
		    private By searchBox = By.cssSelector("div > input.form-control.search_field");
		    
		    // X icon to close the upload document modal
		    @FindBy(css = "button.close > span#upload_display")
		    private WebElement xIcon;
		    
		    // Icon for the profile
		    @FindBy(css = "a > span.avatar.avatar-online")
		    private WebElement profileIcon;
		    
		    // button for to logout the user
		    @FindBy(css = "a[role='menuitem']")
		    private WebElement logoutButton;
		    
		    

		    // ====================== UPLOAD DOCUMENT MODAL ======================

		    //** Upload button (icon) to add a new document */
		    @FindBy(css = "div.ind-app.text-center > i.fas.fa-upload")
		    private WebElement uploadButton;

		    //** Drop down to select document type */
		    @FindBy(css = "select.form-control#DocumentType")
		    private WebElement documentTypeDropdown;

		    //** Input field for entering license/document number */
		    @FindBy(css = "tr#licenseNumber > td > input.form-control")
		    private WebElement licenseNumberTextbox;

		    //** Input field for entering place of issue */
		    @FindBy(css = "input.form-control#placeOfIssue")
		    private WebElement placeOfIssueTextbox;

		    //** Input field for date of issue */
		    @FindBy(css = "input.form-control#dateOfIssue")
		    private WebElement dateOfIssueTextbox;

		    //** Input field for date of expiry */
		    @FindBy(css = "input.form-control#dateOfExpiry")
		    private WebElement dateOfExpiryTextbox;

		    //** File chooser input (Choose File) for uploading document */
		    @FindBy(css = "tr#uploaddocumentfield > td > input.form-control")
		    private WebElement chooseFileInput;

		    //** Cancel button in Upload Document modal */
		    @FindBy(xpath = "//button[@class='btn btn-cancel' and @type='submit']")
		    private WebElement cancelButton;

		    //** Submit button in Upload Document modal */
		    @FindBy(xpath = "//button[@class='btn btn-save' and @onclick='handleSubmit();']")
		    private WebElement submitButton;

		    //** OK button after successful submit */
		    @FindBy(css = "div#popup > span.button.b-close")
		    private WebElement submitOkButton;
		    
		 // File row (first uploaded file)
		    @FindBy(css = "ul#fileList li.file-item")
		    private WebElement uploadedFileRow;

		    // Delete icon inside the row
		    @FindBy(css = "ul#fileList li.file-item div.file-actions img[src*='delete.png']")
		    private WebElement deleteIcon;
		    
		 // ===== Success/Failure Messages =====
		    @FindBy(css = "div#popup")
		    private WebElement popupMessageBox;

		    

	
    //========Constructor========
	public UserDocs_TraineePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	//========Getters========
	
	  public WebElement getBecomeUserLink() { 
		  return becomeUserLink; 
		  }
	  
	    public WebElement getBecomeUserTextbox() { 
	    	return becomeUserTextbox;
	    	}
	    
	    public WebElement getBecomeUserButton() { 
	    	return becomeUserButton; 
	    	}
	    
	    public WebElement getUserDocsMenu() { 
	    	return userDocsMenu; 
	    	}
	    
	    public WebElement getTrainingTab() { 
	    	return trainingTab; 
	    	}
	    
	    public WebElement getOthersTab() { 
	    	return othersTab; 
	    	}
	    
	    public By getSearchBox() { 
	    	return searchBox; 
	    	}
	    
	    public WebElement getUploadButton() { 
	    	return uploadButton; 
	    	}
	    
	    public WebElement getDocumentTypeDropdown() { 
	    	return documentTypeDropdown; 
	    	}
	    
	    public WebElement getLicenseNumberTextbox() { 
	    	return licenseNumberTextbox; 
	    	}
	    
	    public WebElement getPlaceOfIssueTextbox() { 
	    	return placeOfIssueTextbox; 
	    	}
	    
	    public WebElement getDateOfIssueTextbox() { 
	    	return dateOfIssueTextbox; 
	    	}
	    
	    public WebElement getDateOfExpiryTextbox() { 
	    	return dateOfExpiryTextbox; 
	    	}
	    
	    public WebElement getChooseFileInput() { 
	    	return chooseFileInput; 
	    	}
	    
	    public WebElement getCancelButton() { 
	    	return cancelButton; 
	    	}
	    
	    public WebElement getSubmitButton() { 
	    	return submitButton; 
	    	}
	    
	    public WebElement getSubmitOkButton() { 
	    	return submitOkButton; 
	    	}
	    
	    public WebElement getXIcon() {
	    	return xIcon;
	    }
	    
	    public WebElement getProfileIcon() {
	        return profileIcon;
	    }

	    public WebElement getLogoutButton() {
	        return logoutButton;
	    }
	    
	    public WebElement getUploadedFileRow() {
	        return uploadedFileRow;
	    }

	    public WebElement getDeleteIcon() {
	        return deleteIcon;
	    }
	    
	    
	    

	    
	        
	    
	    
	 // ====== Reusable Table Action ======
		public void clickViewButtonForDoc(String docName) {
			String xpath = "//button[contains(@class,'viewfilesdata') and @data-doc='" + docName + "']";
			driver.findElement(By.xpath(xpath)).click();
		}
		
		// ===== Helpers for Assertions =====

		/** Checks if User Docs menu is visible */
		public boolean isUserDocsMenuVisible() {
		    return new WebDriverWait(driver, Duration.ofSeconds(10))
		            .until(ExpectedConditions.visibilityOf(userDocsMenu)).isDisplayed();
		}

		/** Wait for popup and return its message */
		public String getPopupMessage() {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    return wait.until(ExpectedConditions.visibilityOf(popupMessageBox)).getText().trim();
		}

		/** Checks if upload success message is displayed */
		public boolean isUploadSuccessMessageDisplayed() {
		    return getPopupMessage().toLowerCase().contains("uploaded successfully");
		}

		/** Checks if update success message is displayed */
		public boolean isUpdateSuccessMessageDisplayed() {
		    return getPopupMessage().toLowerCase().contains("updated successfully");
		}

		/** Checks if document status is visible in table */
		public String getDocumentStatusForUser(String docType) {
		    String xpath = "//table[@id='UserdataTable']//tr[td[normalize-space()='\" + docType + \"']]//td/span";
		    return driver.findElement(By.xpath(xpath)).getText().trim();
		}

		/** Checks if approved document is accessible (View button visible) */
		public boolean isApprovedDocumentAccessible(String docType) {
		    String xpath = "//tr[td[normalize-space()='" + docType + "']]//button[contains(@class,'viewfilesdata')]";
		    return driver.findElement(By.xpath(xpath)).isDisplayed();
		}

}
	
