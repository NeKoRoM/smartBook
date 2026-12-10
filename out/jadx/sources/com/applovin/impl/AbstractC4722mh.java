package com.applovin.impl;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.mh */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC4722mh {
    /* JADX INFO: renamed from: a */
    static Map m50137a() {
        return C5229w3.m53305a();
    }

    /* JADX INFO: renamed from: a */
    static Object[] m50138a(Object[] objArr, int i3) {
        return (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i3);
    }

    /* JADX INFO: renamed from: a */
    static Object[] m50139a(Object[] objArr, int i3, int i4, Object[] objArr2) {
        return Arrays.copyOfRange(objArr, i3, i4, objArr2.getClass());
    }
}
