package com.fasterxml.jackson.core.exc;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;

/* JADX INFO: loaded from: classes3.dex */
public class InputCoercionException extends StreamReadException {

    /* JADX INFO: renamed from: f */
    protected final JsonToken f69578f;

    /* JADX INFO: renamed from: g */
    protected final Class f69579g;

    public InputCoercionException(JsonParser jsonParser, String str, JsonToken jsonToken, Class cls) {
        super(jsonParser, str);
        this.f69578f = jsonToken;
        this.f69579g = cls;
    }
}
