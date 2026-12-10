package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.util.ClassUtil;

/* JADX INFO: loaded from: classes6.dex */
public class MismatchedInputException extends JsonMappingException {

    /* JADX INFO: renamed from: f */
    protected Class f70779f;

    protected MismatchedInputException(JsonParser jsonParser, String str) {
        this(jsonParser, str, (JavaType) null);
    }

    protected MismatchedInputException(JsonParser jsonParser, String str, JsonLocation jsonLocation) {
        super(jsonParser, str, jsonLocation);
    }

    protected MismatchedInputException(JsonParser jsonParser, String str, JavaType javaType) {
        super(jsonParser, str);
        this.f70779f = ClassUtil.m65515d0(javaType);
    }

    protected MismatchedInputException(JsonParser jsonParser, String str, Class cls) {
        super(jsonParser, str);
        this.f70779f = cls;
    }

    /* JADX INFO: renamed from: v */
    public static MismatchedInputException m64368v(JsonParser jsonParser, JavaType javaType, String str) {
        return new MismatchedInputException(jsonParser, str, javaType);
    }

    /* JADX INFO: renamed from: w */
    public static MismatchedInputException m64369w(JsonParser jsonParser, Class cls, String str) {
        return new MismatchedInputException(jsonParser, str, cls);
    }

    /* JADX INFO: renamed from: x */
    public MismatchedInputException m64370x(JavaType javaType) {
        this.f70779f = javaType.m63133s();
        return this;
    }
}
