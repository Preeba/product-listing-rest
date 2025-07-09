# Product Service

A simple Spring Boot-based REST API for managing and listing products.

## Prerequistes
- Java 21+
- Gradle (or use the included `gradlew` wrapper)

## Build Instructions

To build the application, run:

```bash
  ./gradlew clean build
```

To start the app, run:
```bash
    ./gradlew bootRun
```

## API Endpoints

| Method |   Path    | Description                                                                                               |
|:------:|:---------:|:----------------------------------------------------------------------------------------------------------|
|  GET   | /products | List all products. Returns every product as an array of JSON objects.                                     |
|  POST  | /products | Create a new product. Expetcs a JSON body with name and price. Returns created product with generated id. |
| POST   | /sales   | Creates a new sale object (not persisted), showing the total price of the sale.                           |

## Design Decisions
* Use of Long vs UUID for ID fields. If it's a distributed system, I would have opted for UUID
* Use of BigDecimal for price on Product and other calculated attributes on Sale.  As per industry standard, BigDecimal is used for accounting purpose where rough estimates may not give correct results.
* Used gradle dependencies for lombok to avoid writing boilerplate code

## Future Enhancements
- Add support for additional CRUD operations (eg. GET /products{id}, DELETE, PUT etc )
- Track product stock level, prevent sale if inventory in low/insufficient. Auto-update stock after a sale
- Protect endpoints (only admin can add products)
- Persist each sale as an order in database. Have an order service (all CRUD operations, /orders, /orders/{id} etc). Handle tax calculation
- Payment integration
- Handle refunds & cancellation, validations, exception handling
- User engagement - notification on discounts/sale promotion, reviews, order status, ratings on products etc
- API documentation 
- pagination & filtering & sorting, additional tests (both at service layer and controller layer), add logging to help with debugging
- Support for versioning, authentication and authorization