Feature: Scenario with DataTable

@dataTable
   Scenario: Add employees with DataTable
   
   When I login to the HRM website
   And  I want to add Employees
        | FirstName| MiddleName| LastName |
        | Betul    | M         | Karatas  |
        | Asli     | A         | Albayrak |
        | Max      | A         | Taylor   |
   Then I validate employee is added
    