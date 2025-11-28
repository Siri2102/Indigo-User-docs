package org.anugraha.indigo.tests;
import org.anugraha.indigo.base.Base;
import org.anugraha.indigo.dataproviders.DocumentDataProvider;
import org.openqa.selenium.support.ui.Select;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserDocsE2ETests extends Base {
	

    private static final Logger logger = LoggerFactory.getLogger(UserDocsE2ETests.class);
  

    // ----------------- REUSABLE METHODS -------------------

    private void loginAsUser(String userId) {
        logger.info("Logging in as trainee with ID: {}", userId);
        System.out.println(" Step 1: Navigating to become user...");
        util.clickWhenReady(traineePage.getBecomeUserLink());
        traineePage.getBecomeUserTextbox().sendKeys(userId);
        util.clickWhenReady(traineePage.getBecomeUserButton());
        System.out.println("✅ Became user 26958");
        util.clickWhenReady(traineePage.getUserDocsMenu());
        System.out.println("✅ Navigated to User Docs");
        Assert.assertTrue(traineePage.isUserDocsMenuVisible(), "User Docs page not loaded properly");
        logger.info("Successfully logged in as user: {}", userId);
    }

    private void loginAsAdmin() {
        logger.info("Logging in as Admin");
        Assert.assertTrue(adminPage.isAdminDashboardVisible(), "Admin Dashboard not visible");
        util.clickWhenReady(adminPage.getUserDocs());
        logger.info("Successfully logged in as Admin");
    }

    private void uploadDocument(String docType, String license, String filePath) {
        logger.info("Uploading document: {} with license: {}", docType, license);
        util.clickWhenReady(traineePage.getUploadButton());
        System.out.println("✅ Clicked upload button");
        util.clickWhenReady(traineePage.getDocumentTypeDropdown());
        new Select(traineePage.getDocumentTypeDropdown()).selectByVisibleText(docType);
        System.out.println("✅ Document type selected");
        traineePage.getLicenseNumberTextbox().sendKeys(license);
        System.out.println("✅ License number entered");
        traineePage.getChooseFileInput().sendKeys(filePath);
        System.out.println("✅ File selected for upload");
        util.clickWhenReady(traineePage.getSubmitButton());
        System.out.println("✅ Submit button clicked");
        Assert.assertTrue(traineePage.isUploadSuccessMessageDisplayed(), "Upload success message not shown");
        System.out.println("✅ Upload success message verified");
        util.clickWhenReady(traineePage.getSubmitOkButton());
        System.out.println("✅ Success message dismissed");
        util.clickWhenReady(traineePage.getTrainingTab());
        System.out.println("✅ Navigated to Training tab");
        traineePage.getDocumentStatusForUser(docType);
        Assert.assertEquals("Pending", "Document should be Pending after upload: " + docType + ". Found: ");
            System.out.println("✅ Document status verified as Pending");
        util.clickWhenReady(traineePage.getProfileIcon());
        util.clickWhenReady(traineePage.getLogoutButton());
        System.out.println("✅ Logged out successfully");
        logger.info("Successfully uploaded document: {}", docType);
    }

    private void rejectDocument(String docType, String comment) {
        logger.info("Rejecting document: {} with comment: {}", docType, comment);
        util.clickWhenReady(adminPage.getPendingDocs());
        adminPage.selectDocFromDropdown(docType);
        util.clickWhenReady(adminPage.getSearchButton());
        adminPage.clickViewButtonByDocCode(docType);
        adminPage.getCommentBox().sendKeys(comment);
        util.clickWhenReady(adminPage.getRejectButton());
        Assert.assertTrue(adminPage.isRejectionSuccessMessageDisplayed(), "Rejection message not shown");
        util.clickWhenReady(adminPage.getOkButon());
        logger.info("Successfully rejected document: {}", docType);
        
        
    }

    private void updateDocument(String docType, String newLicense, String newFilePath) {
        logger.info("Updating rejected document: {} with new license: {}", docType, newLicense);
        util.clickWhenReady(traineePage.getTrainingTab());
        util.sendKeys(traineePage.getSearchBox(), docType);
        traineePage.clickViewButtonForDoc(docType);
        traineePage.getLicenseNumberTextbox().clear();
        traineePage.getLicenseNumberTextbox().sendKeys(newLicense);
        util.hover(traineePage.getUploadedFileRow());
        util.clickWhenReady(traineePage.getDeleteIcon());
        traineePage.getChooseFileInput().sendKeys(newFilePath);
        util.clickWhenReady(traineePage.getSubmitButton());
        Assert.assertTrue(traineePage.isUpdateSuccessMessageDisplayed(), "Update success message not shown");
        util.clickWhenReady(traineePage.getSubmitOkButton());
        util.clickWhenReady(traineePage.getProfileIcon());
        util.clickWhenReady(traineePage.getLogoutButton());    
        logger.info("Successfully updated document: {}", docType);
    }

    private void approveDocument(String docType, String comment) {
        logger.info("Approving document: {} with comment: {}", docType, comment);
        util.clickWhenReady(adminPage.getPendingDocs());
        adminPage.selectDocFromDropdown(docType);
        util.clickWhenReady(adminPage.getSearchButton());
        adminPage.clickViewButtonByDocCode(docType);
        adminPage.getCommentBox().sendKeys(comment);
        util.clickWhenReady(adminPage.getApproveButton());
        Assert.assertTrue(adminPage.isApprovalSuccessMessageDisplayed(), "Approval message not shown");
        util.clickWhenReady(adminPage.getOkButon());
        util.clickWhenReady(adminPage.getApprovedDocs());
        logger.info("Successfully approved document: {}", docType);
    }

    private void verifyApprovedDocument(String userId, String docType) {
        logger.info("Verifying approved document {} ", docType);
        util.clickWhenReady(traineePage.getTrainingTab());
        util.sendKeys(traineePage.getSearchBox(), docType);
        Assert.assertEquals(traineePage.getDocumentStatusForUser(docType), "Approved", "User should see Approved status");
        traineePage.clickViewButtonForDoc(docType);
        Assert.assertTrue(traineePage.isApprovedDocumentAccessible(docType), "User should access approved document");
        logger.info("Successfully verified approved document: {} for user: {}", docType, userId);
    }

    
 // ----------------- E2E TEST -------------------
    @Test(dataProvider = "documentData", dataProviderClass = DocumentDataProvider.class)
    public void testEndToEndDocumentFlow(String userId, String docType, String license,
                                         String updatedLicense, String filePath, String updatedFilePath) {

        System.out.println("==== Running Test for User ID: " + userId + " | Doc Type: " + docType + " ====");
        logger.info("Starting E2E test for User: {}, Document: {}", userId, docType);

        // 1. User uploads document
        loginAsUser(userId);
        uploadDocument(docType, license, filePath);

        // 2. Admin rejects document
        loginAsAdmin();
        rejectDocument(docType, "Rejected due to invalid details");

        // 3. User updates rejected document
        loginAsUser(userId);
        updateDocument(docType, updatedLicense, updatedFilePath);

        // 4. Admin approves updated document
        loginAsAdmin();
        approveDocument(docType, "Verified and approved");

        // 5. User verifies approved document
        loginAsUser(userId);
        verifyApprovedDocument(userId, docType);

        System.out.println("==== Completed Test for User ID: " + userId + " ====");
    }
    
	}


    