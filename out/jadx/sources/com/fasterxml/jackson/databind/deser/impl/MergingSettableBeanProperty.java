package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;

/* JADX INFO: loaded from: classes11.dex */
public class MergingSettableBeanProperty extends SettableBeanProperty.Delegating {

    /* JADX INFO: renamed from: r */
    protected final AnnotatedMember f70541r;

    protected MergingSettableBeanProperty(SettableBeanProperty settableBeanProperty, AnnotatedMember annotatedMember) {
        super(settableBeanProperty);
        this.f70541r = annotatedMember;
    }

    /* JADX INFO: renamed from: R */
    public static MergingSettableBeanProperty m63986R(SettableBeanProperty settableBeanProperty, AnnotatedMember annotatedMember) {
        return new MergingSettableBeanProperty(settableBeanProperty, annotatedMember);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty.Delegating, com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: F */
    public void mo63769F(Object obj, Object obj2) {
        if (obj2 != null) {
            this.f70474q.mo63769F(obj, obj2);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty.Delegating, com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: G */
    public Object mo63770G(Object obj, Object obj2) {
        return obj2 != null ? this.f70474q.mo63770G(obj, obj2) : obj;
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty.Delegating
    /* JADX INFO: renamed from: Q */
    protected SettableBeanProperty mo63857Q(SettableBeanProperty settableBeanProperty) {
        return new MergingSettableBeanProperty(settableBeanProperty, this.f70541r);
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty.Delegating, com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: n */
    public void mo63775n(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) {
        Object objMo64452o = this.f70541r.mo64452o(obj);
        Object objM63847m = objMo64452o == null ? this.f70474q.m63847m(jsonParser, deserializationContext) : this.f70474q.m63848p(jsonParser, deserializationContext, objMo64452o);
        if (objM63847m != objMo64452o) {
            this.f70474q.mo63769F(obj, objM63847m);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.SettableBeanProperty.Delegating, com.fasterxml.jackson.databind.deser.SettableBeanProperty
    /* JADX INFO: renamed from: o */
    public Object mo63776o(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) {
        Object objMo64452o = this.f70541r.mo64452o(obj);
        Object objM63847m = objMo64452o == null ? this.f70474q.m63847m(jsonParser, deserializationContext) : this.f70474q.m63848p(jsonParser, deserializationContext, objMo64452o);
        return (objM63847m == objMo64452o || objM63847m == null) ? obj : this.f70474q.mo63770G(obj, objM63847m);
    }
}
