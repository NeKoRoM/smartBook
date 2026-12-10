package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.databind.JsonSerializable;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;

/* JADX INFO: loaded from: classes14.dex */
public class RawValue implements JsonSerializable {

    /* JADX INFO: renamed from: b */
    protected Object f71568b;

    public RawValue(String str) {
        this.f71568b = str;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: a */
    public void mo63173a(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) {
        Object obj = this.f71568b;
        if (obj instanceof JsonSerializable) {
            ((JsonSerializable) obj).mo63173a(jsonGenerator, serializerProvider, typeSerializer);
        } else if (obj instanceof SerializableString) {
            mo63174e(jsonGenerator, serializerProvider);
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m65625b(JsonGenerator jsonGenerator) {
        Object obj = this.f71568b;
        if (obj instanceof SerializableString) {
            jsonGenerator.mo61955o1((SerializableString) obj);
        } else {
            jsonGenerator.mo61960r1(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m65626c(JsonGenerator jsonGenerator) {
        Object obj = this.f71568b;
        if (obj instanceof JsonSerializable) {
            jsonGenerator.mo61924W0(obj);
        } else {
            m65625b(jsonGenerator);
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializable
    /* JADX INFO: renamed from: e */
    public void mo63174e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
        Object obj = this.f71568b;
        if (obj instanceof JsonSerializable) {
            ((JsonSerializable) obj).mo63174e(jsonGenerator, serializerProvider);
        } else {
            m65625b(jsonGenerator);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RawValue)) {
            return false;
        }
        Object obj2 = this.f71568b;
        Object obj3 = ((RawValue) obj).f71568b;
        if (obj2 == obj3) {
            return true;
        }
        return obj2 != null && obj2.equals(obj3);
    }

    public int hashCode() {
        Object obj = this.f71568b;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return String.format("[RawValue of type %s]", ClassUtil.m65522h(this.f71568b));
    }
}
