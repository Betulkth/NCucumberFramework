Feature: Dashboard Menu

   @menu
   Scenario: Dashboard menu items for Admin
   
      Given user is logged in valid credentials
      Then  I want to validate the items on the menu
      
      | Admin           |
      | PIM             |
      | My Info         |
      | Discipline      |
      | Reports Catalog |
      | More            |
      | Maintenance11   |