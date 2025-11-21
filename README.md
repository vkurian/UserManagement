# User Management API — Spring Boot (Lesson 4 Assignment)

This is a small Spring Boot project demonstrating my understanding of:

- Request DTOs  
- Response DTOs  
- Services  
- Controllers  
- Clean Architecture  

The project is part of my Spring Boot learning journey (Lesson 4 Assignment #2).

---

## 🚀 Project Overview

This API follows real-world backend architecture:


The project shows how data flows inside a clean Spring Boot application and how to separate responsibilities between layers.

---

## 📦 Features Implemented

### ✔ Create User (POST `/api/user/create`)

The API accepts a JSON body with:

```json
{
  "name": "John",
  "email": "john@example.com",
  "age": 22
}
 and returns a cleane response.

{
  "userId": 4823,
  "name": "John",
  "email": "john@example.com",
  "isAdult": true
}



