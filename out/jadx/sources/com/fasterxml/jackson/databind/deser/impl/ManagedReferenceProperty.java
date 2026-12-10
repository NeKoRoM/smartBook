package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public final class ManagedReferenceProperty extends SettableBeanProperty.Delegating {

    /* JADX INFO: renamed from: r */
    protected final String f70538r;

    /* JADX INFO: renamed from: s */
    protected final boolean f70539s;

    /* JADX INFO: renamed from: t */
    protected final SettableBeanProperty f70540t;

    public ManagedReferenceProperty(SettableBeanProperty settableBeanProperty, String str, SettableBeanProperty settableBeanProperty2, boolean z2) {
        super(settableBeanProperty);
        this.f70538r = str;
        this.f70540t = settableBeanProperty2;
        this.f70539s = z2;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty.Delegating, com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: F */
    public final void mo63769F(Object obj, Object obj2) {
        mo63770G(obj, obj2);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty.Delegating, com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: G */
    public Object mo63770G(Object obj, Object obj2) {
        if (obj2 != null) {
            if (!this.f70539s) {
                this.f70540t.mo63769F(obj2, obj);
            } else if (obj2 instanceof Object[]) {
                for (Object obj3 : (Object[]) obj2) {
                    if (obj3 != null) {
                        this.f70540t.mo63769F(obj3, obj);
                    }
                }
            } else if (obj2 instanceof Collection) {
                for (Object obj4 : (Collection) obj2) {
                    if (obj4 != null) {
                        this.f70540t.mo63769F(obj4, obj);
                    }
                }
            } else {
                if (!(obj2 instanceof Map)) {
                    throw new IllegalStateException("Unsupported container type (" + obj2.getClass().getName() + ") when resolving reference '" + this.f70538r + "'");
                }
                for (Object obj5 : ((Map) obj2).values()) {
                    if (obj5 != null) {
                        this.f70540t.mo63769F(obj5, obj);
                    }
                }
            }
        }
        return this.f70474q.mo63770G(obj, obj2);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty.Delegating
    /* JADX INFO: renamed from: Q */
    protected SettableBeanProperty mo63857Q(SettableBeanProperty settableBeanProperty) {
        throw new IllegalStateException("Should never try to reset delegate");
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty.Delegating, com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: n */
    public void mo63775n(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) {
        mo63769F(obj, this.f70474q.m63847m(jsonParser, deserializationContext));
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty.Delegating, com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: o */
    public Object mo63776o(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) {
        return mo63770G(obj, m63847m(jsonParser, deserializationContext));
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty.Delegating, com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: q */
    public void mo63777q(DeserializationConfig deserializationConfig) {
        this.f70474q.mo63777q(deserializationConfig);
        this.f70540t.mo63777q(deserializationConfig);
    }
}
