package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.jsontype.TypeIdResolver;

/* JADX INFO: loaded from: classes.dex */
public class AsExternalTypeSerializer extends TypeSerializerBase {

    /* JADX INFO: renamed from: c */
    protected final String f71055c;

    public AsExternalTypeSerializer(TypeIdResolver typeIdResolver, BeanProperty beanProperty, String str) {
        super(typeIdResolver, beanProperty);
        this.f71055c = str;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.TypeSerializerBase, com.fasterxml.jackson.databind.jsontype.TypeSerializer
    /* JADX INFO: renamed from: b */
    public String mo64805b() {
        return this.f71055c;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeSerializer
    /* JADX INFO: renamed from: c */
    public JsonTypeInfo.EnumC9477As mo64806c() {
        return JsonTypeInfo.EnumC9477As.EXTERNAL_PROPERTY;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.TypeSerializer
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public AsExternalTypeSerializer mo64804a(BeanProperty beanProperty) {
        return this.f71090b == beanProperty ? this : new AsExternalTypeSerializer(this.f71089a, beanProperty, this.f71055c);
    }
}
