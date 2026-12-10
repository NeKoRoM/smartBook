package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;

/* JADX INFO: loaded from: classes.dex */
public class AsPropertyTypeSerializer extends AsArrayTypeSerializer {

    /* JADX INFO: renamed from: c */
    protected final String f71058c;

    public AsPropertyTypeSerializer(TypeIdResolver typeIdResolver, BeanProperty beanProperty, String str) {
        super(typeIdResolver, beanProperty);
        this.f71058c = str;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.TypeSerializerBase, com.fasterxml.jackson.databind.jsontype.TypeSerializer
    /* JADX INFO: renamed from: b */
    public String mo64805b() {
        return this.f71058c;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeSerializer, com.fasterxml.jackson.databind.jsontype.TypeSerializer
    /* JADX INFO: renamed from: c */
    public JsonTypeInfo.EnumC9477As mo64806c() {
        return JsonTypeInfo.EnumC9477As.PROPERTY;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeSerializer
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public AsPropertyTypeSerializer mo64804a(BeanProperty beanProperty) {
        return this.f71090b == beanProperty ? this : new AsPropertyTypeSerializer(this.f71089a, beanProperty, this.f71058c);
    }
}
