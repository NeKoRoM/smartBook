package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.AbstractC9490a;
import com.fasterxml.jackson.databind.deser.NullValueProvider;
import com.fasterxml.jackson.databind.util.AccessPattern;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class NullsConstantProvider implements NullValueProvider, Serializable {

    /* JADX INFO: renamed from: d */
    private static final NullsConstantProvider f70546d = new NullsConstantProvider(null);

    /* JADX INFO: renamed from: f */
    private static final NullsConstantProvider f70547f = new NullsConstantProvider(null);

    /* JADX INFO: renamed from: b */
    protected final Object f70548b;

    /* JADX INFO: renamed from: c */
    protected final AccessPattern f70549c;

    protected NullsConstantProvider(Object obj) {
        this.f70548b = obj;
        this.f70549c = obj == null ? AccessPattern.ALWAYS_NULL : AccessPattern.CONSTANT;
    }

    /* JADX INFO: renamed from: a */
    public static NullsConstantProvider m63987a(Object obj) {
        return obj == null ? f70547f : new NullsConstantProvider(obj);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m63988b(NullValueProvider nullValueProvider) {
        return nullValueProvider == f70546d;
    }

    /* JADX INFO: renamed from: c */
    public static NullsConstantProvider m63989c() {
        return f70547f;
    }

    /* JADX INFO: renamed from: d */
    public static NullsConstantProvider m63990d() {
        return f70546d;
    }

    @Override // com.fasterxml.jackson.databind.deser.NullValueProvider
    public /* synthetic */ Object getAbsentValue(DeserializationContext deserializationContext) {
        return AbstractC9490a.m63897a(this, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.deser.NullValueProvider
    public Object getNullValue(DeserializationContext deserializationContext) {
        return this.f70548b;
    }
}
