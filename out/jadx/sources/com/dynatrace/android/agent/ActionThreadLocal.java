package com.dynatrace.android.agent;

import com.dynatrace.android.agent.util.Utility;
import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.Vector;

/* JADX INFO: loaded from: classes13.dex */
public final class ActionThreadLocal {

    /* JADX INFO: renamed from: a */
    private static final String f68344a = Global.f68522a + "ActionThreadLocal";

    /* JADX INFO: renamed from: b */
    private static final ThreadLocal f68345b = new ThreadLocal<Vector<DTXActionImpl>>() { // from class: com.dynatrace.android.agent.ActionThreadLocal.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Vector initialValue() {
            return new Vector();
        }
    };

    /* JADX INFO: renamed from: a */
    static final boolean m60850a(DTXActionImpl dTXActionImpl) {
        m60854e();
        if (dTXActionImpl == null || dTXActionImpl.m60988u()) {
            return false;
        }
        return ((Vector) f68345b.get()).add(dTXActionImpl);
    }

    /* JADX INFO: renamed from: b */
    public static final synchronized void m60851b() {
        Vector vector;
        try {
            ThreadLocal threadLocal = f68345b;
            synchronized (threadLocal) {
                vector = new Vector((Collection) threadLocal.get());
            }
            for (int i3 = 0; i3 < vector.size(); i3++) {
                DTXActionImpl dTXActionImpl = (DTXActionImpl) vector.get(i3);
                if (dTXActionImpl != null && !dTXActionImpl.m60988u()) {
                    dTXActionImpl.mo60995d();
                }
            }
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61510s(f68344a, "Expected exception? It depends on what you expect!", e3);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final DTXActionImpl m60852c() {
        m60854e();
        try {
            return (DTXActionImpl) ((Vector) f68345b.get()).lastElement();
        } catch (NoSuchElementException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    static final boolean m60853d(DTXActionImpl dTXActionImpl) {
        boolean zRemove = ((Vector) f68345b.get()).remove(dTXActionImpl);
        m60854e();
        return zRemove;
    }

    /* JADX INFO: renamed from: e */
    static final synchronized void m60854e() {
        try {
            Vector vector = new Vector((Collection) f68345b.get());
            for (int i3 = 0; i3 < vector.size(); i3++) {
                try {
                    ThreadLocal threadLocal = f68345b;
                    DTXActionImpl dTXActionImpl = (DTXActionImpl) ((Vector) threadLocal.get()).get(i3);
                    if (dTXActionImpl != null && dTXActionImpl.m60988u()) {
                        ((Vector) threadLocal.get()).remove(dTXActionImpl);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
            vector.clear();
        } catch (Throwable th) {
            throw th;
        }
    }
}
