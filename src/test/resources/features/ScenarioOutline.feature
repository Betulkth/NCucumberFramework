Feature: Scenario Outline Example

   
   @outline
   Scenario Outline:
   When I login with "<username>" and "<password>"
   And  Click on the Login button
   Then Validate that "<username>" is displayed
   And  Print Bye "<fullName>" on screen
   
   Examples:
      | username | password | fullName      |
      | betul    | btl1234  | Betul Karatas |
      | max      | mx1234   | Max Taylor    |
      | asli     | asl1234  | Asli Albayrak |
      