# Architecture Guide

## Muc tieu
- Microservices-first: tach service ngay tu dau.
- FE doc lap de migrate React theo tung page.
- Ho tro 2 che do DB: MySQL Docker va MySQL cai truc tiep.

## Service ownership
- auth-service -> auth_db
- user-service -> user_db
- product-service -> product_db
- order-service -> order_db
- payment-service -> payment_db

## Run mode
- local-direct: backend ket noi localhost:3306
- local-docker: backend ket noi mysql:3306 trong compose network

## API Gateway
Gateway o cong 8080 va route theo prefix:
- /api/auth/**
- /api/users/**
- /api/products/**
- /api/orders/**
- /api/payments/**
