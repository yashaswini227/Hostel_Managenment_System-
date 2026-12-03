package com.yashaswini.hostel.controller;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.time.Instant;
import java.util.*;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<Map<String,Object>> validation(MethodArgumentNotValidException ex){
  Map<String,String> errors=new LinkedHashMap<>(); ex.getBindingResult().getFieldErrors().forEach(e->errors.put(e.getField(),e.getDefaultMessage()));
  return ResponseEntity.badRequest().body(Map.of("timestamp",Instant.now().toString(),"status",400,"error","Validation failed","fieldErrors",errors));
 }
 @ExceptionHandler(ResponseStatusException.class)
 public ResponseEntity<Map<String,Object>> status(ResponseStatusException ex){
  int code=ex.getStatusCode().value(); return ResponseEntity.status(ex.getStatusCode()).body(Map.of("timestamp",Instant.now().toString(),"status",code,"error",ex.getReason()==null?"Request failed":ex.getReason()));
 }
 @ExceptionHandler(Exception.class)
 public ResponseEntity<Map<String,Object>> general(Exception ex){
  return ResponseEntity.status(500).body(Map.of("timestamp",Instant.now().toString(),"status",500,"error","Unexpected server error"));
 }
}
