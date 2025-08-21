package br.com.alissonsilva.gestao_vagas.exceptions;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionHandlerController {

    private MessageSource messageSource;

    public ExceptionHandlerController(MessageSource messageSource) {
        this.messageSource = messageSource;
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ErrorMessageDTO>> handleMathodArgumentNotValidException(MethodArgumentNotValidException e) {

        List<ErrorMessageDTO> errorMessages = new ArrayList<>();
       //tratamento
       e.getBindingResult().getFieldErrors().forEach(error -> {
          String message = messageSource.getMessage(error, LocaleContextHolder.getLocale());

         ErrorMessageDTO err = new ErrorMessageDTO(message, error.getField());
         errorMessages.add(err);
       });

       return new ResponseEntity<>(errorMessages, HttpStatus.BAD_REQUEST);
    }
}
