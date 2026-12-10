package com.fasterxml.jackson.core.exc;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.util.RequestPayload;

/* JADX INFO: loaded from: classes4.dex */
public abstract class StreamReadException extends JsonProcessingException {

    /* JADX INFO: renamed from: c */
    protected transient JsonParser f69580c;

    /* JADX INFO: renamed from: d */
    protected RequestPayload f69581d;

    protected StreamReadException(JsonParser jsonParser, String str) {
        super(str, jsonParser == null ? null : jsonParser.mo62030q());
        this.f69580c = jsonParser;
    }

    protected StreamReadException(JsonParser jsonParser, String str, Throwable th) {
        super(str, jsonParser == null ? null : jsonParser.mo62030q(), th);
        this.f69580c = jsonParser;
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, com.fasterxml.jackson.core.JacksonException
    /* JADX INFO: renamed from: e */
    public JsonParser mo61869c() {
        return this.f69580c;
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (this.f69581d == null) {
            return message;
        }
        return message + "\nRequest payload : " + this.f69581d.toString();
    }
}
