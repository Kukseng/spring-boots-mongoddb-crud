//package com.istad.itpmongodb.exception;
//
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.http.converter.HttpMessageNotReadableException;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@RestControllerAdvice
//
//public class ResponseException {
//
//    @ExceptionHandler(HttpMessageNotReadableException.class)
//    public ResponseEntity<?> handleException(Exception e){
//        Map<String,Object> map = new HashMap<>();
//        map.put("message", e.getMessage());
//       map.put("status", HttpStatus.BAD_REQUEST);
//       map.put("timestamp", System.currentTimeMillis());
//        map.put("code", HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
//        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(map);
//
//    }
//
//}
