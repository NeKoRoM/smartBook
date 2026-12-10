package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;

/* JADX INFO: loaded from: classes13.dex */
public abstract class TypeSerializerBase extends TypeSerializer {

    /* JADX INFO: renamed from: a */
    protected final TypeIdResolver f71089a;

    /* JADX INFO: renamed from: b */
    protected final BeanProperty f71090b;

    protected TypeSerializerBase(TypeIdResolver typeIdResolver, BeanProperty beanProperty) {
        this.f71089a = typeIdResolver;
        this.f71090b = beanProperty;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeSerializer
    /* JADX INFO: renamed from: b */
    public String mo64805b() {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeSerializer
    /* JADX INFO: renamed from: g */
    public WritableTypeId mo64810g(JsonGenerator jsonGenerator, WritableTypeId writableTypeId) {
        m64856i(writableTypeId);
        return jsonGenerator.m61926X1(writableTypeId);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeSerializer
    /* JADX INFO: renamed from: h */
    public WritableTypeId mo64811h(JsonGenerator jsonGenerator, WritableTypeId writableTypeId) {
        return jsonGenerator.m61931a2(writableTypeId);
    }

    /* JADX INFO: renamed from: i */
    protected void m64856i(WritableTypeId writableTypeId) {
        if (writableTypeId.f69904c == null) {
            Object obj = writableTypeId.f69902a;
            Class cls = writableTypeId.f69903b;
            writableTypeId.f69904c = cls == null ? m64858k(obj) : m64859l(obj, cls);
        }
    }

    /* JADX INFO: renamed from: j */
    protected void m64857j(Object obj) {
    }

    /* JADX INFO: renamed from: k */
    protected String m64858k(Object obj) {
        String strMo64792a = this.f71089a.mo64792a(obj);
        if (strMo64792a == null) {
            m64857j(obj);
        }
        return strMo64792a;
    }

    /* JADX INFO: renamed from: l */
    protected String m64859l(Object obj, Class cls) {
        String strMo64796e = this.f71089a.mo64796e(obj, cls);
        if (strMo64796e == null) {
            m64857j(obj);
        }
        return strMo64796e;
    }
}
