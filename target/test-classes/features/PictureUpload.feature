@UploadPicture
Feature: Uploading Picture Functionality

   Scenario: Upload Picture
    
     Given  I log in to the application as an Admin
     When   I click on PIM menu
     And    I click on Add Employee 
     And    I enter firstname
     Then   I enter lastname
     And    I choosed the location
     And    I click on save button
     Then   I click on the employee image
     And    I upload an image in the employee photo
     And    I click on save button in the upload picture page
     Then   I validate that I uploaded the image