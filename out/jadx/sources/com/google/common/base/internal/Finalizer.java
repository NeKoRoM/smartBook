package com.google.common.base.internal;

import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public class Finalizer implements Runnable {

    /* JADX INFO: renamed from: f */
    private static final Logger f86132f = Logger.getLogger(Finalizer.class.getName());

    /* JADX INFO: renamed from: g */
    private static final Constructor f86133g;

    /* JADX INFO: renamed from: h */
    private static final Field f86134h;

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f86135i = 0;

    /* JADX INFO: renamed from: b */
    private final WeakReference f86136b;

    /* JADX INFO: renamed from: c */
    private final PhantomReference f86137c;

    /* JADX INFO: renamed from: d */
    private final ReferenceQueue f86138d;

    static {
        Constructor constructorM79392b = m79392b();
        f86133g = constructorM79392b;
        f86134h = constructorM79392b == null ? m79394d() : null;
    }

    /* JADX INFO: renamed from: a */
    private boolean m79391a(Reference reference) {
        Method methodM79393c = m79393c();
        if (methodM79393c == null) {
            return false;
        }
        do {
            reference.clear();
            if (reference == this.f86137c) {
                return false;
            }
            try {
                methodM79393c.invoke(reference, null);
            } catch (Throwable th) {
                f86132f.log(Level.SEVERE, "Error cleaning up after reference.", th);
            }
            reference = this.f86138d.poll();
        } while (reference != null);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private static Constructor m79392b() {
        try {
            return Thread.class.getConstructor(ThreadGroup.class, Runnable.class, String.class, Long.TYPE, Boolean.TYPE);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private Method m79393c() {
        Class cls = (Class) this.f86136b.get();
        if (cls == null) {
            return null;
        }
        try {
            return cls.getMethod("finalizeReferent", null);
        } catch (NoSuchMethodException e3) {
            throw new AssertionError(e3);
        }
    }

    /* JADX INFO: renamed from: d */
    private static Field m79394d() {
        try {
            Field declaredField = Thread.class.getDeclaredField("inheritableThreadLocals");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            f86132f.log(Level.INFO, "Couldn't access Thread.inheritableThreadLocals. Reference finalizer threads will inherit thread local values.");
            return null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (m79391a(this.f86138d.remove())) {
        }
    }
}
