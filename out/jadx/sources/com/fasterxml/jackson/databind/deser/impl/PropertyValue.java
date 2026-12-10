package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.deser.SettableAnyProperty;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import java.io.IOException;

/* JADX INFO: loaded from: classes11.dex */
public abstract class PropertyValue {

    /* JADX INFO: renamed from: a */
    public final PropertyValue f70567a;

    /* JADX INFO: renamed from: b */
    public final Object f70568b;

    /* JADX INFO: loaded from: classes14.dex */
    static final class Any extends PropertyValue {

        /* JADX INFO: renamed from: c */
        final SettableAnyProperty f70569c;

        /* JADX INFO: renamed from: d */
        final String f70570d;

        public Any(PropertyValue propertyValue, Object obj, SettableAnyProperty settableAnyProperty, String str) {
            super(propertyValue, obj);
            this.f70569c = settableAnyProperty;
            this.f70570d = str;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.PropertyValue
        /* JADX INFO: renamed from: a */
        public void mo64008a(Object obj) throws IOException {
            this.f70569c.m63834j(obj, this.f70570d, this.f70568b);
        }
    }

    static final class Map extends PropertyValue {

        /* JADX INFO: renamed from: c */
        final Object f70571c;

        public Map(PropertyValue propertyValue, Object obj, Object obj2) {
            super(propertyValue, obj);
            this.f70571c = obj2;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.PropertyValue
        /* JADX INFO: renamed from: a */
        public void mo64008a(Object obj) {
            ((java.util.Map) obj).put(this.f70571c, this.f70568b);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class Regular extends PropertyValue {

        /* JADX INFO: renamed from: c */
        final SettableBeanProperty f70572c;

        public Regular(PropertyValue propertyValue, Object obj, SettableBeanProperty settableBeanProperty) {
            super(propertyValue, obj);
            this.f70572c = settableBeanProperty;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.PropertyValue
        /* JADX INFO: renamed from: a */
        public void mo64008a(Object obj) {
            this.f70572c.mo63769F(obj, this.f70568b);
        }
    }

    protected PropertyValue(PropertyValue propertyValue, Object obj) {
        this.f70567a = propertyValue;
        this.f70568b = obj;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo64008a(Object obj);
}
