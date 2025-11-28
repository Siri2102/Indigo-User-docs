package org.anugraha.indigo.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UserDocs_AdminPage {
	
	 private WebDriver driver;
	
	// ===== Menu Navigation =====

	//Left-side menu option for navigating to User Docs.
	@FindBy(xpath = "//span[@class='site-menu-title' and normalize-space(text())='User Docs']")
	private WebElement userDocs;

	//Left-side menu option for navigating to Pending Docs.
	 
	@FindBy(xpath = "//span[@class='site-menu-title' and normalize-space(text())='Pending Docs']")
	private WebElement pendingDocs;

	//Left-side menu option for navigating to Approved Docs.
	 
	@FindBy(xpath = "//span[@class='site-menu-title' and normalize-space(text())='Approved Docs']")
	private WebElement approvedDocs;


	// ===== Filter Section =====

	//Dropdown element for selecting document status.
	 
	@FindBy(xpath = "//span[@class='filter-option pull-left' and normalize-space(text())= 'Pending']")
	private WebElement statusDropdown;

	//Dropdown element for selecting document type.
	 
	@FindBy(css = "div > button.btn.dropdown-toggle.bs-placeholder.btn-default[data-id='documentType']")
	private WebElement documentTypeDropdown;

	//Search button used to apply filters.
	 
	@FindBy(xpath = "//button[@class=\"btn btn-primary\" and normalize-space(text()) = 'Search']")
	private WebElement searchButton;
	
	// Textarea for entering comments
	@FindBy(css = "div > textarea#comments")
	private WebElement commentBox;

	// Button to reject the document
	@FindBy(css = "div > button.btn.btn-danger#b2")
	private WebElement rejectButton;

	// Button to approve the document
	@FindBy(css = "div > button.btn.btn-save#b1")
	private WebElement approveButton;

	// Button to cancel the action
	@FindBy(css = "div > button.btn.btn-cancel#currentTask_Cancel")
	private WebElement cancelButton;
	
	// OK button after successful Approve / Reject 
    @FindBy(css = "div#popup > span.button.b-close")
    private WebElement okButton;
    
 // ===== Success/Failure Messages =====
    @FindBy(css = "div#popup")
    private WebElement popupMessageBox;

    @FindBy(css = "a[href='adminRecordsShow.get'] div") 
    private WebElement adminDashboard;
	
	
	
	
	//========Constructor========
		public UserDocs_AdminPage(WebDriver driver) {
			this.driver = driver;
	        PageFactory.initElements(driver, this);
		}
		
		public WebElement getUserDocs() {
		    return userDocs;
		}

		public WebElement getPendingDocs() {
		    return pendingDocs;
		}

		public WebElement getApprovedDocs() {
		    return approvedDocs;
		}

		public WebElement getStatusDropdown() {
		    return statusDropdown;
		}

		public WebElement getDocumentTypeDropdown() {
		    return documentTypeDropdown;
		}

		public WebElement getSearchButton() {
		    return searchButton;
		}
		
		public WebElement getCommentBox() {
		    return commentBox;
		}

		public WebElement getRejectButton() {
		    return rejectButton;
		}

		public WebElement getApproveButton() {
		    return approveButton;
		}

		public WebElement getCancelButton() {
		    return cancelButton;
		}
		
		public WebElement getOkButon() {
		    return okButton;
		}
		
		
		
		public void selectDocFromDropdown(String docName) {
		    String xpath = "//a[@tabindex='0']//span[@class='text' and normalize-space()='" + docName + "']";
		    driver.findElement(By.xpath(xpath)).click();
		}
		
		// Reusable method to click the "View" button for a given Document Code (e.g., CA42)
		public void clickViewButtonByDocCode(String docCode) {
		    try {
		        // Step 1: Find the row using document code
		        String rowXpath = "//tr[td[normalize-space()='" + docCode + "']]";

		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		        // Re-locate the row to avoid stale reference
		        WebElement row = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(rowXpath)));

		        // Step 2: From that row, locate the View button fresh
		        WebElement viewBtn = row.findElement(By.xpath(".//button[contains(@class,'viewfilesdata')]"));

		        // Step 3: Wait until clickable and then click
		        wait.until(ExpectedConditions.elementToBeClickable(viewBtn)).click();

		        System.out.println("Clicked on View button for document code: " + docCode);

		    } catch (StaleElementReferenceException e) {
		        System.out.println("Retrying due to stale element for document code: " + docCode);
		        clickViewButtonByDocCode(docCode); // retry once
		    }
		}
		
		// ===== Helpers for Assertions =====
	    public boolean isAdminDashboardVisible() {
	        return new WebDriverWait(driver, Duration.ofSeconds(10))
	                .until(ExpectedConditions.visibilityOf(adminDashboard)).isDisplayed();
	    }

	    public String getPopupMessage() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        return wait.until(ExpectedConditions.visibilityOf(popupMessageBox)).getText().trim();
	    }

	    // Checks if rejection message is displayed
	    public boolean isRejectionSuccessMessageDisplayed() {
	        return getPopupMessage().contains("rejected successfully");
	    }

	    // Checks if approval message is displayed
	    public boolean isApprovalSuccessMessageDisplayed() {
	        return getPopupMessage().contains("approved successfully");
	    }

		

}
