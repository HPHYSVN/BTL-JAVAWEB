package com.laptopshop.notification.dto;

public record ApiErrorResponse(String code, String message, String traceId) {
}
