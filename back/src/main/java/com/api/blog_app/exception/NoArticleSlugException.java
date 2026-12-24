package com.api.blog_app.exception;

public class NoArticleSlugException extends RuntimeException {

    public NoArticleSlugException(String slug){         super("Aucun article trouvé avec le slug:" + slug);     }
}
