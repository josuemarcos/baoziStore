package com.baozi.baoziStore.common;

import com.baozi.baoziStore.dto.erro.ErroRespostaDTO;
import com.baozi.baoziStore.exception.RecordNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RecordNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErroRespostaDTO handleRecordNotFoundException(RecordNotFoundException ex) {
        return new ErroRespostaDTO(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage()
        );
    }
}
