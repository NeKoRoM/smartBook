package com.fasterxml.jackson.core.type;

import com.fasterxml.jackson.core.JsonToken;

/* JADX INFO: loaded from: classes9.dex */
public class WritableTypeId {

    /* JADX INFO: renamed from: a */
    public Object f69902a;

    /* JADX INFO: renamed from: b */
    public Class f69903b;

    /* JADX INFO: renamed from: c */
    public Object f69904c;

    /* JADX INFO: renamed from: d */
    public String f69905d;

    /* JADX INFO: renamed from: e */
    public Inclusion f69906e;

    /* JADX INFO: renamed from: f */
    public JsonToken f69907f;

    /* JADX INFO: renamed from: g */
    public boolean f69908g;

    /* JADX INFO: loaded from: classes6.dex */
    public enum Inclusion {
        WRAPPER_ARRAY,
        WRAPPER_OBJECT,
        METADATA_PROPERTY,
        PAYLOAD_PROPERTY,
        PARENT_PROPERTY;

        /* JADX INFO: renamed from: a */
        public boolean m62776a() {
            return this == METADATA_PROPERTY || this == PAYLOAD_PROPERTY;
        }
    }

    public WritableTypeId(Object obj, JsonToken jsonToken) {
        this(obj, jsonToken, null);
    }

    public WritableTypeId(Object obj, JsonToken jsonToken, Object obj2) {
        this.f69902a = obj;
        this.f69904c = obj2;
        this.f69907f = jsonToken;
    }
}
