package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.DeserializationContext;

/* JADX INFO: loaded from: classes11.dex */
public interface NullValueProvider {
    Object getAbsentValue(DeserializationContext deserializationContext);

    Object getNullValue(DeserializationContext deserializationContext);
}
