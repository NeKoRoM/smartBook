package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.fasterxml.jackson.databind.introspect.ObjectIdInfo;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;

/* JADX INFO: loaded from: classes14.dex */
public class PropertyBasedObjectIdGenerator extends ObjectIdGenerators.PropertyGenerator {

    /* JADX INFO: renamed from: c */
    protected final BeanPropertyWriter f71253c;

    public PropertyBasedObjectIdGenerator(ObjectIdInfo objectIdInfo, BeanPropertyWriter beanPropertyWriter) {
        this(objectIdInfo.m64621f(), beanPropertyWriter);
    }

    protected PropertyBasedObjectIdGenerator(Class cls, BeanPropertyWriter beanPropertyWriter) {
        super(cls);
        this.f71253c = beanPropertyWriter;
    }

    @Override // com.fasterxml.jackson.annotation.ObjectIdGenerators.PropertyGenerator, com.fasterxml.jackson.annotation.ObjectIdGenerators.Base, com.fasterxml.jackson.annotation.ObjectIdGenerator
    /* JADX INFO: renamed from: a */
    public boolean mo61823a(ObjectIdGenerator objectIdGenerator) {
        if (objectIdGenerator.getClass() != getClass()) {
            return false;
        }
        PropertyBasedObjectIdGenerator propertyBasedObjectIdGenerator = (PropertyBasedObjectIdGenerator) objectIdGenerator;
        return propertyBasedObjectIdGenerator.mo61826d() == this.f69341b && propertyBasedObjectIdGenerator.f71253c == this.f71253c;
    }

    @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
    /* JADX INFO: renamed from: b */
    public ObjectIdGenerator mo61824b(Class cls) {
        return cls == this.f69341b ? this : new PropertyBasedObjectIdGenerator(cls, this.f71253c);
    }

    @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
    /* JADX INFO: renamed from: c */
    public Object mo61825c(Object obj) {
        try {
            return this.f71253c.m64976r(obj);
        } catch (RuntimeException e3) {
            throw e3;
        } catch (Exception e4) {
            throw new IllegalStateException("Problem accessing property '" + this.f71253c.getName() + "': " + e4.getMessage(), e4);
        }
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
