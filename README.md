# Hello REST API Messaging App - BridgeLabz

A Spring Boot REST API project demonstrating various HTTP methods.

## Author
Kartikeya

## Use Cases
| Branch | HTTP Method | Endpoint |
|--------|-------------|----------|
| UC1-hello-get | GET | `/hello` |
| UC2-hello-query-param | GET | `/hello/query?name=Mark` |
| UC3-hello-path-variable | GET | `/hello/param/{name}` |
| UC4-hello-post-body | POST | `/hello/post` |
| UC5-hello-put | PUT | `/hello/put/{firstName}?lastName=Taylor` |

## Run
```
mvn spring-boot:run
```

## CURL Commands
```
curl localhost:8080/hello -w "\n"
curl localhost:8080/hello/query?name=Mark -w "\n"
curl localhost:8080/hello/param/Mark -w "\n"
curl -X POST -H "Content-Type: application/json" -d "{\"firstName\": \"Mark\",\"lastName\": \"Taylor\"}" "http://localhost:8080/hello/post" -w "\n"
curl -X PUT localhost:8080/hello/put/Mark/?lastName=Taylor -w "\n"
```
