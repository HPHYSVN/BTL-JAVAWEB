package com.laptopshop.user.dto;

public record ApiErrorResponse(String code, String message, String traceId) {
}
