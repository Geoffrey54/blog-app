package com.api.blog_app.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class NoArticleSlugException extends RuntimeException {

    public NoArticleSlugException(String slug){         super("Aucun article trouvé avec le slug:" + slug);     }
}
