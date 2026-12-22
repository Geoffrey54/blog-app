package com.api.blog_app.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class NoArticleException extends RuntimeException {

    public NoArticleException(Long id){
        super("Aucun article trouvé avec l'id:" + id);
    }
}
