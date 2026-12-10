package com.google.gson.internal;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes13.dex */
public final class Primitives {
    /* JADX INFO: renamed from: a */
    public static boolean m87222a(Type type) {
        return (type instanceof Class) && ((Class) type).isPrimitive();
    }

    /* JADX INFO: renamed from: b */
    public static Class m87223b(Class cls) {
        if (cls == Integer.TYPE) {
            return Integer.class;
        }
        if (cls == Float.TYPE) {
            return Float.class;
        }
        if (cls == Byte.TYPE) {
            return Byte.class;
        }
        if (cls == Double.TYPE) {
            return Double.class;
        }
        if (cls == Long.TYPE) {
            return Long.class;
        }
        if (cls == Character.TYPE) {
            return Character.class;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.class;
        }
        if (cls == Short.TYPE) {
            return Short.class;
        }
        return cls == Void.TYPE ? Void.class : cls;
    }
}
