package com.fasterxml.jackson.databind.module;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.ValueInstantiators;
import com.fasterxml.jackson.databind.type.ClassKey;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class SimpleValueInstantiators extends ValueInstantiators.Base implements Serializable {

    /* JADX INFO: renamed from: b */
    protected HashMap f71113b;

    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiators.Base, com.fasterxml.jackson.databind.deser.ValueInstantiators
    /* JADX INFO: renamed from: a */
    public ValueInstantiator mo63896a(DeserializationConfig deserializationConfig, BeanDescription beanDescription, ValueInstantiator valueInstantiator) {
        ValueInstantiator valueInstantiator2 = (ValueInstantiator) this.f71113b.get(new ClassKey(beanDescription.m62957q()));
        return valueInstantiator2 == null ? valueInstantiator : valueInstantiator2;
    }
}
