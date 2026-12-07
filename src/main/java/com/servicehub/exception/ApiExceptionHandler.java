package com.servicehub.exception;
import jakarta.servlet.http.HttpServletRequest; import org.springframework.http.*; import org.springframework.security.access.AccessDeniedException; import org.springframework.security.authentication.BadCredentialsException; import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*; import java.net.URI; import java.util.*;
@RestControllerAdvice public class ApiExceptionHandler {
 @ExceptionHandler(ResourceNotFoundException.class) ProblemDetail notFound(ResourceNotFoundException e,HttpServletRequest r){return problem(HttpStatus.NOT_FOUND,"not-found",e.getMessage(),r);}
 @ExceptionHandler(ConflictException.class) ProblemDetail conflict(ConflictException e,HttpServletRequest r){return problem(HttpStatus.CONFLICT,"conflict",e.getMessage(),r);}
 @ExceptionHandler(InvalidStateTransitionException.class) ProblemDetail transition(InvalidStateTransitionException e,HttpServletRequest r){return problem(HttpStatus.CONFLICT,"invalid-transition",e.getMessage(),r);}
 @ExceptionHandler(AccessDeniedException.class) ProblemDetail forbidden(Exception e,HttpServletRequest r){return problem(HttpStatus.FORBIDDEN,"forbidden","Acesso negado",r);}
 @ExceptionHandler(BadCredentialsException.class) ProblemDetail unauthorized(Exception e,HttpServletRequest r){return problem(HttpStatus.UNAUTHORIZED,"unauthorized","Credenciais inválidas",r);}
 @ExceptionHandler(MethodArgumentNotValidException.class) ProblemDetail validation(MethodArgumentNotValidException e,HttpServletRequest r){ ProblemDetail p=problem(HttpStatus.BAD_REQUEST,"validation","Dados da requisição são inválidos",r); p.setProperty("errors",e.getBindingResult().getFieldErrors().stream().map(x->Map.of("field",x.getField(),"message",x.getDefaultMessage())).toList());return p; }
 @ExceptionHandler(Exception.class) ProblemDetail generic(Exception e,HttpServletRequest r){return problem(HttpStatus.INTERNAL_SERVER_ERROR,"internal-error","Erro interno. Informe o X-Request-Id ao suporte.",r);}
 static ProblemDetail problem(HttpStatus s,String type,String msg,HttpServletRequest r){ProblemDetail p=ProblemDetail.forStatusAndDetail(s,msg);p.setType(URI.create("urn:servicehub:problem:"+type));p.setTitle(s.getReasonPhrase());p.setInstance(URI.create(r.getRequestURI()));return p;}
}
