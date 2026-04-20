package com.laptopshop.payment.dto;

public record ApiErrorResponse(String code, String message, String traceId) {
}
