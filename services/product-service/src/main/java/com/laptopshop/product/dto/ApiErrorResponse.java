package com.laptopshop.product.dto;

public record ApiErrorResponse(String code, String message, String traceId) {
}
