package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;

/* JADX INFO: loaded from: classes5.dex */
public interface Converter<IN, OUT> {

    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class None implements Converter<Object, Object> {
    }

    /* JADX INFO: renamed from: a */
    JavaType mo63984a(TypeFactory typeFactory);

    /* JADX INFO: renamed from: b */
    JavaType mo63985b(TypeFactory typeFactory);

    Object convert(Object obj);
}
