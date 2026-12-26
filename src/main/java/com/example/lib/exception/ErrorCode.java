package com.example.lib.exception;

import org.springframework.http.HttpStatus;

/** Project sử dụng khai báo enum mã lỗi riêng bằng cách implement interface này. */
public interface ErrorCode {
    String code();
    String message();
    HttpStatus status();
}
