package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.JsonParser;

/* JADX INFO: loaded from: classes7.dex */
public class InvalidFormatException extends MismatchedInputException {

    /* JADX INFO: renamed from: g */
    protected final Object f70775g;

    public InvalidFormatException(JsonParser jsonParser, String str, Object obj, Class cls) {
        super(jsonParser, str, cls);
        this.f70775g = obj;
    }

    /* JADX INFO: renamed from: y */
    public static InvalidFormatException m64365y(JsonParser jsonParser, String str, Object obj, Class cls) {
        return new InvalidFormatException(jsonParser, str, obj, cls);
    }
}
