# E-Commerce Shopping Cart API

A Spring Boot REST API for managing products, shopping cart items, and orders.

## Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA
* MySQL
* Maven
* Lombok

## Modules

### Product Management

* Add Product
* Get Product By Id
* Get All Products
* Delete Product

### Cart Management

* Add Item To Cart
* View Cart
* Remove Item From Cart

### Order Management

* Place Order
* View Orders

## Project Structure

entity

* Product
* CartItem
* Order

repository

* ProductRepository
* CartItemRepository
* OrderRepository

service

* ProductService
* CartService
* OrderService

controller

* ProductController
* CartController
* OrderController

## Future Enhancements

* User Authentication
* JWT Security
* Payment Gateway Integration
* Inventory Management
* Order Tracking
