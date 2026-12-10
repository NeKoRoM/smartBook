package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;

/* JADX INFO: loaded from: classes.dex */
public interface ValueInstantiators {

    /* JADX INFO: loaded from: classes5.dex */
    public static class Base implements ValueInstantiators {
        @Override // com.fasterxml.jackson.databind.deser.ValueInstantiators
        /* JADX INFO: renamed from: a */
        public ValueInstantiator mo63896a(DeserializationConfig deserializationConfig, BeanDescription beanDescription, ValueInstantiator valueInstantiator) {
            return valueInstantiator;
        }
    }

    /* JADX INFO: renamed from: a */
    ValueInstantiator mo63896a(DeserializationConfig deserializationConfig, BeanDescription beanDescription, ValueInstantiator valueInstantiator);
}
