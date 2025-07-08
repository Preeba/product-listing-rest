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

|   Method    |   Path    | Description                                                                                               |
|:-----------:|:---------:|:----------------------------------------------------------------------------------------------------------|
|     GET     | /products | List all products. Returns every product as an array of JSON objects.                                     |
|    POST     | /products | Create a new product. Expetcs a JSON body with name and price. Returns created product with generated id. |
| Mixing Bowl |    $20    |                                                                                                           |

