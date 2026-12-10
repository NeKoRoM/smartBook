package com.fasterxml.jackson.databind.util;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class ViewMatcher implements Serializable {

    /* JADX INFO: renamed from: b */
    protected static final ViewMatcher f71630b = new ViewMatcher();

    /* JADX INFO: loaded from: classes5.dex */
    private static final class Multi extends ViewMatcher implements Serializable {

        /* JADX INFO: renamed from: c */
        private final Class[] f71631c;

        public Multi(Class[] clsArr) {
            this.f71631c = clsArr;
        }

        @Override // com.fasterxml.jackson.databind.util.ViewMatcher
        /* JADX INFO: renamed from: b */
        public boolean mo65712b(Class cls) {
            int length = this.f71631c.length;
            for (int i3 = 0; i3 < length; i3++) {
                Class cls2 = this.f71631c[i3];
                if (cls == cls2 || cls2.isAssignableFrom(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class Single extends ViewMatcher {

        /* JADX INFO: renamed from: c */
        private final Class f71632c;

        public Single(Class cls) {
            this.f71632c = cls;
        }

        @Override // com.fasterxml.jackson.databind.util.ViewMatcher
        /* JADX INFO: renamed from: b */
        public boolean mo65712b(Class cls) {
            Class cls2 = this.f71632c;
            return cls == cls2 || cls2.isAssignableFrom(cls);
        }
    }

    /* JADX INFO: renamed from: a */
    public static ViewMatcher m65711a(Class[] clsArr) {
        int length;
        if (clsArr != null && (length = clsArr.length) != 0) {
            return length != 1 ? new Multi(clsArr) : new Single(clsArr[0]);
        }
        return f71630b;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo65712b(Class cls) {
        return false;
    }
}
