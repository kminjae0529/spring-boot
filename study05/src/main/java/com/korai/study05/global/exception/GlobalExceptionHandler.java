package com.korai.study05.global.exception;

import com.korai.study05.global.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<List<Map<String, String>>>> handleValid(MethodArgumentNotValidException e) {
        BeanPropertyBindingResult bindingResult = (BeanPropertyBindingResult) e.getBindingResult();
        List<FieldError> fieldErrors = bindingResult.getFieldErrors();
        List<Map<String, String>> fieldErrorList = new ArrayList<>();

        for (int i = 0; i < fieldErrors.size(); i++) {
            Map<String, String> fieldErrorMap = new LinkedHashMap<>();
            String fieldName = fieldErrors.get(i).getField();
            String message = fieldErrors.get(i).getDefaultMessage();
            fieldErrorMap.put("fieldName", fieldName);
            fieldErrorMap.put("message", message);
            fieldErrorList.add(fieldErrorMap);
        }

        return ResponseEntity
                .status(ErrorCode.FIELD_VALIDATION_ERROR.getStatus())
                .body(ApiResponse.fail(ErrorCode.FIELD_VALIDATION_ERROR, fieldErrorList));
    }


    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<Void>> handleBusiness(BusinessException e) {
        return ResponseEntity
                .status(e.getErrorCode().getStatus())
                .body(ApiResponse.fail(e.getErrorCode()));
    }

}
