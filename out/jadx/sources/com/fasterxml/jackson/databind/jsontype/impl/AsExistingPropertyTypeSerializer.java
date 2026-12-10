package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;

/* JADX INFO: loaded from: classes3.dex */
public class AsExistingPropertyTypeSerializer extends AsPropertyTypeSerializer {
    public AsExistingPropertyTypeSerializer(TypeIdResolver typeIdResolver, BeanProperty beanProperty, String str) {
        super(typeIdResolver, beanProperty, str);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeSerializer, com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeSerializer, com.fasterxml.jackson.databind.jsontype.TypeSerializer
    /* JADX INFO: renamed from: c */
    public JsonTypeInfo.EnumC9477As mo64806c() {
        return JsonTypeInfo.EnumC9477As.EXISTING_PROPERTY;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeSerializer
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AsExistingPropertyTypeSerializer mo64804a(BeanProperty beanProperty) {
        return this.f71090b == beanProperty ? this : new AsExistingPropertyTypeSerializer(this.f71089a, beanProperty, this.f71058c);
    }
}
