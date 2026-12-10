package ru.sberbank.mobile.clickstream.utils;

/* JADX INFO: loaded from: classes2.dex */
public final class Preconditions {
    /* JADX INFO: renamed from: a */
    public static Object m165884a(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public static Object m165885b(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }
}
