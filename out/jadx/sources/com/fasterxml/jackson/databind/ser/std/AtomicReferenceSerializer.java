package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes14.dex */
public class AtomicReferenceSerializer extends ReferenceTypeSerializer<AtomicReference<?>> {
    protected AtomicReferenceSerializer(AtomicReferenceSerializer atomicReferenceSerializer, BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, NameTransformer nameTransformer, Object obj, boolean z2) {
        super(atomicReferenceSerializer, beanProperty, typeSerializer, jsonSerializer, nameTransformer, obj, z2);
    }

    public AtomicReferenceSerializer(ReferenceType referenceType, boolean z2, TypeSerializer typeSerializer, JsonSerializer jsonSerializer) {
        super(referenceType, z2, typeSerializer, jsonSerializer);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer
    /* JADX INFO: renamed from: D */
    public ReferenceTypeSerializer mo65160D(Object obj, boolean z2) {
        return new AtomicReferenceSerializer(this, this.f71379f, this.f71380g, this.f71381h, this.f71382i, obj, z2);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer
    /* JADX INFO: renamed from: E */
    protected ReferenceTypeSerializer mo65161E(BeanProperty beanProperty, TypeSerializer typeSerializer, JsonSerializer jsonSerializer, NameTransformer nameTransformer) {
        return new AtomicReferenceSerializer(this, beanProperty, typeSerializer, jsonSerializer, nameTransformer, this.f71384k, this.f71385l);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public Object mo65165z(AtomicReference atomicReference) {
        return atomicReference.get();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public Object mo65158A(AtomicReference atomicReference) {
        return atomicReference.get();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public boolean mo65159B(AtomicReference atomicReference) {
        return atomicReference.get() != null;
    }
}
