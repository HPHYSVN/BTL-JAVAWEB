package com.laptopshop.auth.dto;

public record ApiErrorResponse(String code, String message, String traceId) {
}
