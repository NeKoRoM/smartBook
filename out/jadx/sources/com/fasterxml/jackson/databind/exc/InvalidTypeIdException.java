package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JavaType;

/* JADX INFO: loaded from: classes6.dex */
public class InvalidTypeIdException extends MismatchedInputException {

    /* JADX INFO: renamed from: g */
    protected final JavaType f70777g;

    /* JADX INFO: renamed from: h */
    protected final String f70778h;

    public InvalidTypeIdException(JsonParser jsonParser, String str, JavaType javaType, String str2) {
        super(jsonParser, str);
        this.f70777g = javaType;
        this.f70778h = str2;
    }

    /* JADX INFO: renamed from: y */
    public static InvalidTypeIdException m64367y(JsonParser jsonParser, String str, JavaType javaType, String str2) {
        return new InvalidTypeIdException(jsonParser, str, javaType, str2);
    }
}
