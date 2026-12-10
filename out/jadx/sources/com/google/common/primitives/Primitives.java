package com.google.common.primitives;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class Primitives {

    /* JADX INFO: renamed from: a */
    private static final Map f88118a;

    /* JADX INFO: renamed from: b */
    private static final Map f88119b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap(16);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(16);
        m81743a(linkedHashMap, linkedHashMap2, Boolean.TYPE, Boolean.class);
        m81743a(linkedHashMap, linkedHashMap2, Byte.TYPE, Byte.class);
        m81743a(linkedHashMap, linkedHashMap2, Character.TYPE, Character.class);
        m81743a(linkedHashMap, linkedHashMap2, Double.TYPE, Double.class);
        m81743a(linkedHashMap, linkedHashMap2, Float.TYPE, Float.class);
        m81743a(linkedHashMap, linkedHashMap2, Integer.TYPE, Integer.class);
        m81743a(linkedHashMap, linkedHashMap2, Long.TYPE, Long.class);
        m81743a(linkedHashMap, linkedHashMap2, Short.TYPE, Short.class);
        m81743a(linkedHashMap, linkedHashMap2, Void.TYPE, Void.class);
        f88118a = Collections.unmodifiableMap(linkedHashMap);
        f88119b = Collections.unmodifiableMap(linkedHashMap2);
    }

    /* JADX INFO: renamed from: a */
    private static void m81743a(Map map, Map map2, Class cls, Class cls2) {
        map.put(cls, cls2);
        map2.put(cls2, cls);
    }

    /* JADX INFO: renamed from: b */
    public static Class m81744b(Class cls) {
        Preconditions.m79303q(cls);
        Class cls2 = (Class) f88118a.get(cls);
        return cls2 == null ? cls : cls2;
    }
}
