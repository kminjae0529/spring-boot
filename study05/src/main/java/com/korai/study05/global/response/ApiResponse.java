package com.korai.study05.global.response;

import com.korai.study05.global.exception.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ApiResponse<T> {
    //공용으로 응답할 때 사용하럭임
    private boolean success;
    private String code;
    private String message;
    private T data; //개발자모드에서 보이는 데이터가 이거임

    public static <T> ApiResponse<T> ok(T data){
        //템플릿을 하나 잡아둔거이고, 공통 response임
        //T data 여기서 T는 data 타입이 되는거임, 매개변수에 의해서 , 스태틱 메서드에서의 제네릭임
        return new ApiResponse<>(true, "Success", "요청성공", data);
    }

    public static <T> ApiResponse<T> ok(){
        return new ApiResponse<>(true, "Success", "요청성공", null);
    }

    public static <T> ApiResponse<T> fail(ErrorCode errorCode) {
        return new ApiResponse<>(false, errorCode.name(), errorCode.getMessage(), null);
    }

    public static <T> ApiResponse<T> fail(ErrorCode errorCode,  T data) {
        return new ApiResponse<>(false, errorCode.name(), errorCode.getMessage(), data);
    }


}
