package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;

/* JADX INFO: loaded from: classes2.dex */
public class FailingDeserializer extends StdDeserializer<Object> {

    /* JADX INFO: renamed from: g */
    protected final String f70527g;

    public FailingDeserializer(Class cls, String str) {
        super(cls);
        this.f70527g = str;
    }

    public FailingDeserializer(String str) {
        this(Object.class, str);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws MismatchedInputException {
        deserializationContext.m63028I0(this, this.f70527g, new Object[0]);
        return null;
    }
}
