package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;

/* JADX INFO: loaded from: classes13.dex */
public class AsWrapperTypeSerializer extends TypeSerializerBase {
    public AsWrapperTypeSerializer(TypeIdResolver typeIdResolver, BeanProperty beanProperty) {
        super(typeIdResolver, beanProperty);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeSerializer
    /* JADX INFO: renamed from: c */
    public JsonTypeInfo.EnumC9477As mo64806c() {
        return JsonTypeInfo.EnumC9477As.WRAPPER_OBJECT;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeSerializer
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public AsWrapperTypeSerializer mo64804a(BeanProperty beanProperty) {
        return this.f71090b == beanProperty ? this : new AsWrapperTypeSerializer(this.f71089a, beanProperty);
    }
}
