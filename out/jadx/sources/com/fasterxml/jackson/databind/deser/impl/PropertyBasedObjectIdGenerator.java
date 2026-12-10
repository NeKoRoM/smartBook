package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

/* JADX INFO: loaded from: classes2.dex */
public class PropertyBasedObjectIdGenerator extends ObjectIdGenerators.PropertyGenerator {
    public PropertyBasedObjectIdGenerator(Class cls) {
        super(cls);
    }

    @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
    /* JADX INFO: renamed from: b */
    public ObjectIdGenerator mo61824b(Class cls) {
        return cls == this.f69341b ? this : new PropertyBasedObjectIdGenerator(cls);
    }

    @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
    /* JADX INFO: renamed from: c */
    public Object mo61825c(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
    /* JADX INFO: renamed from: f */
    public ObjectIdGenerator.IdKey mo61828f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new ObjectIdGenerator.IdKey(getClass(), this.f69341b, obj);
    }

    @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
    /* JADX INFO: renamed from: i */
    public ObjectIdGenerator mo61830i(Object obj) {
        return this;
    }
}
