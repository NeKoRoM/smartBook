package com.fasterxml.jackson.core.p195io;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;

/* JADX INFO: loaded from: classes5.dex */
public class JsonEOFException extends JsonParseException {

    /* JADX INFO: renamed from: f */
    protected final JsonToken f69646f;

    public JsonEOFException(JsonParser jsonParser, JsonToken jsonToken, String str) {
        super(jsonParser, str);
        this.f69646f = jsonToken;
    }
}
