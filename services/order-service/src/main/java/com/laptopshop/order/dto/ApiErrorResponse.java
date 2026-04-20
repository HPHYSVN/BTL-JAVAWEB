package com.laptopshop.order.dto;

public record ApiErrorResponse(String code, String message, String traceId) {
}
