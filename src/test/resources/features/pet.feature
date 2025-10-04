Feature: Testing targets:
        1. Automating four request types i.e POST, GET, PUT, DELETE 
        2. Asserting status codes 200, 404, 405
        3. Asserting that the record created with the POST matches with the response of the GET

  Scenario: Create a payload, send POST request, and validate 200 response
    Given User creates the payLoad
    When User sends a POST request to endpoint
    Then User asserts response code should be 200

  Scenario: Get the created record and validate the response matches the POST data
    When User sends a GET request to endpoint
    Then User asserts response code should be 200
    And User validates the response should match the created payLoad data

  Scenario: Update the record using PUT request and verify success
    Given User updates the pet name to "Aditya Singh"
    When User sends a PUT request to endpoint
    Then User asserts response code should be 200

  Scenario: Get the updated record and validate the response
    When User sends a GET request to endpoint
    Then User asserts response code should be 200
    And User validates the response should match the updated payLoad data

  Scenario: Delete the record using DELETE request and verify success
    When User sends a DELETE request to endpoint
    Then User asserts response code should be 200

  Scenario: Validate that the record is deleted successfully
    When User sends a GET request to endpoint after delete
    Then User asserts response code should be 404

  Scenario: Validate 405 status code using GET request on an endpoint that allows only POST and PUT
    When User sends GET request to endpoint that allows only POST and PUT
    Then User asserts response code should be 405
