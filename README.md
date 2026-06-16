# JWT Authentication & Authorization(RBAC And PBAC)

This repository contains my implementation of JWT authentication and authorization using Spring Security. I created this while learning how Spring Security works internally.

### What I implemented:

* User registration and login
* JWT token generation and validation
* Role-based authorization  (ADMIN, STAFF, GUEST)
* Permission-based access using hasAuthority() and @PreAuthorize
* Roles and permissions defined using enums
* MongoDB integration with Spring Data MongoDB
* Lombok to reduce boilerplate code

### Authentication Flow:

1. User data is saved in MongoDB.
2. After successful authentication, a JWT token is generated.
3. The token is verified for every protected API request.
4. Access is granted based on the user's roles and permissions.

## TechStack
Java  
Spring Boot  
Spring Security  
JWT(JSON Web Token)  
MongoDB  
Spring Data MongoDB  
Lombok  
Maven 
