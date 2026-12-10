package io.reactivex.internal.functions;

import io.reactivex.functions.BiPredicate;

/* JADX INFO: loaded from: classes14.dex */
public final class ObjectHelper {

    /* JADX INFO: renamed from: a */
    static final BiPredicate f170760a = new BiObjectPredicate();

    static final class BiObjectPredicate implements BiPredicate<Object, Object> {
        BiObjectPredicate() {
        }

        @Override // io.reactivex.functions.BiPredicate
        /* JADX INFO: renamed from: a */
        public boolean mo149476a(Object obj, Object obj2) {
            return ObjectHelper.m149531c(obj, obj2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m149529a(int i3, int i4) {
        if (i3 < i4) {
            return -1;
        }
        return i3 > i4 ? 1 : 0;
    }

    /* JADX INFO: renamed from: b */
    public static int m149530b(long j3, long j4) {
        if (j3 < j4) {
            return -1;
        }
        return j3 > j4 ? 1 : 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m149531c(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: renamed from: d */
    public static Object m149532d(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: e */
    public static int m149533e(int i3, String str) {
        if (i3 > 0) {
            return i3;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i3);
    }
}
