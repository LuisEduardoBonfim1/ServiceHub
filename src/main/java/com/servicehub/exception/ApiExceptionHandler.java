package com.servicehub.exception;
import jakarta.servlet.http.HttpServletRequest; import org.springframework.http.*; import org.springframework.security.access.AccessDeniedException; import org.springframework.security.authentication.BadCredentialsException; import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*; import java.time.LocalDateTime; import java.util.LinkedHashMap; import java.util.Map;
@RestControllerAdvice public class ApiExceptionHandler {
 @ExceptionHandler(ResourceNotFoundException.class) ResponseEntity<ErrorResponse> notFound(ResourceNotFoundException e,HttpServletRequest r){return response(HttpStatus.NOT_FOUND,e.getMessage(),r,null);}
 @ExceptionHandler(ConflictException.class) ResponseEntity<ErrorResponse> conflict(ConflictException e,HttpServletRequest r){return response(HttpStatus.CONFLICT,e.getMessage(),r,null);}
 @ExceptionHandler({AccessDeniedException.class}) ResponseEntity<ErrorResponse> forbidden(Exception e,HttpServletRequest r){return response(HttpStatus.FORBIDDEN,"Acesso negado",r,null);}
 @ExceptionHandler({BadCredentialsException.class}) ResponseEntity<ErrorResponse> unauthorized(Exception e,HttpServletRequest r){return response(HttpStatus.UNAUTHORIZED,"Credenciais inválidas",r,null);}
 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<ErrorResponse> validation(MethodArgumentNotValidException e,HttpServletRequest r){ Map<String,String> fields=new LinkedHashMap<>(); e.getBindingResult().getFieldErrors().forEach(x->fields.put(x.getField(),x.getDefaultMessage())); return response(HttpStatus.BAD_REQUEST,"Dados da requisição são inválidos",r,fields); }
 @ExceptionHandler(Exception.class) ResponseEntity<ErrorResponse> generic(Exception e,HttpServletRequest r){return response(HttpStatus.INTERNAL_SERVER_ERROR,"Ocorreu um erro interno",r,null);}
 private ResponseEntity<ErrorResponse> response(HttpStatus s,String msg,HttpServletRequest r,Map<String,String> f){return ResponseEntity.status(s).body(new ErrorResponse(LocalDateTime.now(),s.value(),s.getReasonPhrase(),msg,r.getRequestURI(),f));}
}
