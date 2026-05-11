package com.ruanzhu.uavmonitor.common;

public record ApiResponse<T>(boolean success, String message, T data, long timestamp) {
    public static <T> ApiResponse<T> ok(String message, T data) {
        return new ApiResponse<>(true, message, data, System.currentTimeMillis());
    }

    public static <T> ApiResponse<T> ok(T data) {
        return ok("操作成功", data);
    }

    public static <T> ApiResponse<T> fail(String message) {
        return new ApiResponse<>(false, message, null, System.currentTimeMillis());
    }
}

