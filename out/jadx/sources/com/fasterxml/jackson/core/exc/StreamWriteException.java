package com.fasterxml.jackson.core.exc;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;

/* JADX INFO: loaded from: classes12.dex */
public abstract class StreamWriteException extends JsonProcessingException {

    /* JADX INFO: renamed from: c */
    protected transient JsonGenerator f69582c;

    protected StreamWriteException(String str, JsonGenerator jsonGenerator) {
        super(str, null);
        this.f69582c = jsonGenerator;
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, com.fasterxml.jackson.core.JacksonException
    /* JADX INFO: renamed from: e */
    public JsonGenerator mo61869c() {
        return this.f69582c;
    }
}
