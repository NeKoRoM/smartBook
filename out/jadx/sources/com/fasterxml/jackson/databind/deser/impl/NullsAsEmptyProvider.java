package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.AbstractC9490a;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class NullsAsEmptyProvider implements NullValueProvider, Serializable {

    /* JADX INFO: renamed from: b */
    protected final JsonDeserializer f70545b;

    public NullsAsEmptyProvider(JsonDeserializer jsonDeserializer) {
        this.f70545b = jsonDeserializer;
    }

    @Override // com.fasterxml.jackson.databind.deser.NullValueProvider
    public /* synthetic */ Object getAbsentValue(DeserializationContext deserializationContext) {
        return AbstractC9490a.m63897a(this, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.deser.NullValueProvider
    public Object getNullValue(DeserializationContext deserializationContext) {
        return this.f70545b.getEmptyValue(deserializationContext);
    }
}
