Feature: Feature for Products API endpoint tests

  Background:
    * url 'http://localhost:8080/'
    * configure headers = { 'Content-Type': 'application/json' }

  Scenario: User can create a new product
    Given path '/products'
    And request read('classpath:features/requests/createValidProductRequest.json')
    When method POST
    Then status 201
    And match response.id == '#number'

  Scenario: User can get all products
    # the first 3 records in DB are prepopulated on server startup (see data.sql)
    * def seeded =
    """
    [
      { id: 1, name: 'Chrome Toaster', price: 100.0, createdAt: '#string' },
      { id: 2, name: 'Copper Kettle', price: 49.99,  createdAt: '#string' },
      { id: 3, name: 'Mixing Bowl',    price: 20.0,   createdAt: '#string' }
    ]
    """
    Given path '/products'
    When method GET
    Then status 200
    * match response contains seeded

  Scenario: Create product missing required field (name)
    * def incompleteProduct = read('classpath:features/requests/createProductWithMissingName.json')
    Given path '/products'
    And request incompleteProduct
    When method POST
    Then status 400
    And match response.errors[*].message contains '#notpresent'

  Scenario: Create product missing required field (price)
    * def incompleteProduct = read('classpath:features/requests/createProductWithMissingPrice.json')
    Given path '/products'
    And request incompleteProduct
    When method POST
    Then status 400
    And match response.errors[*].message contains '#notpresent'
