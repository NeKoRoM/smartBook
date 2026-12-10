package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.databind.SerializerProvider;

/* JADX INFO: loaded from: classes10.dex */
public final class WritableObjectId {

    /* JADX INFO: renamed from: a */
    public final ObjectIdGenerator f71293a;

    /* JADX INFO: renamed from: b */
    public Object f71294b;

    /* JADX INFO: renamed from: c */
    protected boolean f71295c = false;

    public WritableObjectId(ObjectIdGenerator objectIdGenerator) {
        this.f71293a = objectIdGenerator;
    }

    /* JADX INFO: renamed from: a */
    public Object m65152a(Object obj) {
        if (this.f71294b == null) {
            this.f71294b = this.f71293a.mo61825c(obj);
        }
        return this.f71294b;
    }

    /* JADX INFO: renamed from: b */
    public void m65153b(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, ObjectIdWriter objectIdWriter) {
        this.f71295c = true;
        if (jsonGenerator.mo61941i()) {
            Object obj = this.f71294b;
            jsonGenerator.mo61925X0(obj == null ? null : String.valueOf(obj));
            return;
        }
        SerializableString serializableString = objectIdWriter.f71249b;
        if (serializableString != null) {
            jsonGenerator.mo61974z0(serializableString);
            objectIdWriter.f71251d.mo63179f(this.f71294b, jsonGenerator, serializerProvider);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m65154c(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, ObjectIdWriter objectIdWriter) throws JsonGenerationException {
        if (this.f71294b == null) {
            return false;
        }
        if (!this.f71295c && !objectIdWriter.f71252e) {
            return false;
        }
        if (jsonGenerator.mo61941i()) {
            jsonGenerator.mo61929Z0(String.valueOf(this.f71294b));
            return true;
        }
        objectIdWriter.f71251d.mo63179f(this.f71294b, jsonGenerator, serializerProvider);
        return true;
    }
}
