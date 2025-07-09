Feature: Feature for Sales API endpoint tests

  Background:
    * url 'http://localhost:8080/'
    * configure headers = { 'Content-Type': 'application/json' }

  Scenario: Create sale successfully calculates grandTotal
    # --- create 2 products we can calculate sale
    Given path '/products'
    And request read('classpath:features/requests/createProduct1ForSaleRequest.json')
    When method POST
    Then status 201
    * def product1Id = response.id
    * def product1Price = response.price
#    * print "---Product 1--->", product1Id, product1Price


    Given path '/products'
    And request read('classpath:features/requests/createProduct2ForSaleRequest.json')
    When method POST
    Then status 201
    * def product2Id = response.id
    * def product2Price = response.price
#    * print "---Product 2--->", product2Id, product2Price

    # Build Sale request and then match response
    * def saleReq = read('classpath:features/requests/createSaleRequest.json')
    * set saleReq.items[0].productId = product1Id
    * set saleReq.items[1].productId = product2Id

    Given path '/sales'
    And request saleReq
    When method POST
    Then status 200
    * def expectedResponse = read('classpath:features/responses/createSaleResponse.json')

#    * print "--RESPONSE--->", response
    * match response == expectedResponse

  Scenario: Create sale successfully calculates grandTotal and proportional discount
    # --- create 2 products we can calculate sale
    Given path '/products'
    And request read('classpath:features/requests/createProduct1ForSaleRequest.json')
    When method POST
    Then status 201
    * def product1Id = response.id
    * def product1Price = response.price
#    * print "---Product 1--->", product1Id, product1Price


    Given path '/products'
    And request read('classpath:features/requests/createProduct2ForSaleRequest.json')
    When method POST
    Then status 201
    * def product2Id = response.id
    * def product2Price = response.price
#    * print "---Product 2--->", product2Id, product2Price

    # Build Sale request and then match response
    * def saleReq = read('classpath:features/requests/createSaleWithDiscountRequest.json')
    * set saleReq.items[0].productId = product1Id
    * set saleReq.items[1].productId = product2Id

    Given path '/sales'
    And request saleReq
    When method POST
    Then status 200
    * def expectedResponse = read('classpath:features/responses/createSaleWithDiscountResponse.json')

#    * print "--RESPONSE--->", response
    * match response == expectedResponse

  Scenario: sale fails when a product ID does not exist
    Given path '/sales'
    And request { items: [ { productId: 'does-not-exist', quantity: 1 } ] }
    When method post
    Then status 400