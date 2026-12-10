package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.impl.ReadableObjectId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class UnresolvedForwardReference extends JsonMappingException {

    /* JADX INFO: renamed from: f */
    private ReadableObjectId f70475f;

    /* JADX INFO: renamed from: g */
    private List f70476g;

    public UnresolvedForwardReference(JsonParser jsonParser, String str) {
        super(jsonParser, str);
        this.f70476g = new ArrayList();
    }

    public UnresolvedForwardReference(JsonParser jsonParser, String str, JsonLocation jsonLocation, ReadableObjectId readableObjectId) {
        super(jsonParser, str, jsonLocation);
        this.f70475f = readableObjectId;
    }

    @Override // com.fasterxml.jackson.databind.JsonMappingException, com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (this.f70476g == null) {
            return message;
        }
        StringBuilder sb = new StringBuilder(message);
        Iterator it = this.f70476g.iterator();
        while (it.hasNext()) {
            sb.append(((UnresolvedId) it.next()).toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append('.');
        return sb.toString();
    }

    /* JADX INFO: renamed from: v */
    public void m63858v(Object obj, Class cls, JsonLocation jsonLocation) {
        this.f70476g.add(new UnresolvedId(obj, cls, jsonLocation));
    }

    @Override // java.lang.Throwable
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public synchronized UnresolvedForwardReference fillInStackTrace() {
        return this;
    }

    /* JADX INFO: renamed from: x */
    public ReadableObjectId m63860x() {
        return this.f70475f;
    }

    /* JADX INFO: renamed from: y */
    public Object m63861y() {
        return this.f70475f.m64022c().f69339d;
    }

    /* JADX INFO: renamed from: z */
    public UnresolvedForwardReference m63862z() {
        super.fillInStackTrace();
        return this;
    }
}
