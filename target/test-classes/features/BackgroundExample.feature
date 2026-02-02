@Background
Feature: Background keyword example


   Background:
     Given PreconditionFirst
     And   PreconditionSecond

   Scenario: Example
   
     When  Test Step One
     And   Test Step Two
     Then  Validation One
     And   Validation Two
     
     Scenario: Example2
  
     When  Test Step One
     And   Test Step Two
     Then  Validation One
     And   Validation Two
     
     
     # Order of execution
     # Hooks -> @Before(setUp)
     # Background Steps
     # Scenario: Example1
     # Hooks -> @After(tearDown)
     # -------------------------
     # Hooks -> @Before(setUp)
     # Background Steps
     # Scenario: Example2
     # Hooks -> @After(tearDown)
     
  