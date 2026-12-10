package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.internal.Finalizer;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes8.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public class FinalizableReferenceQueue implements Closeable {

    /* JADX INFO: renamed from: f */
    private static final Logger f85993f = Logger.getLogger(FinalizableReferenceQueue.class.getName());

    /* JADX INFO: renamed from: g */
    private static final Method f85994g = m79232c(m79233d(new SystemLoader(), new DecoupledLoader(), new DirectLoader()));

    /* JADX INFO: renamed from: b */
    final ReferenceQueue f85995b;

    /* JADX INFO: renamed from: c */
    final PhantomReference f85996c;

    /* JADX INFO: renamed from: d */
    final boolean f85997d;

    /* JADX INFO: loaded from: classes7.dex */
    static class DecoupledLoader implements FinalizerLoader {
        DecoupledLoader() {
        }

        @Override // com.google.common.base.FinalizableReferenceQueue.FinalizerLoader
        /* JADX INFO: renamed from: a */
        public Class mo79235a() {
            try {
                return m79237c(m79236b()).loadClass("com.google.common.base.internal.Finalizer");
            } catch (Exception e3) {
                FinalizableReferenceQueue.f85993f.log(Level.WARNING, "Could not load Finalizer in its own class loader. Loading Finalizer in the current class loader instead. As a result, you will not be able to garbage collect this class loader. To support reclaiming this class loader, either resolve the underlying issue, or move Guava to your system class path.", (Throwable) e3);
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        URL m79236b() throws IOException {
            String strConcat = String.valueOf("com.google.common.base.internal.Finalizer".replace('.', '/')).concat(".class");
            URL resource = getClass().getClassLoader().getResource(strConcat);
            if (resource == null) {
                throw new FileNotFoundException(strConcat);
            }
            String string = resource.toString();
            if (string.endsWith(strConcat)) {
                return new URL(resource, string.substring(0, string.length() - strConcat.length()));
            }
            throw new IOException(string.length() != 0 ? "Unsupported path style: ".concat(string) : new String("Unsupported path style: "));
        }

        /* JADX INFO: renamed from: c */
        URLClassLoader m79237c(URL url) {
            return new URLClassLoader(new URL[]{url}, null);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static class DirectLoader implements FinalizerLoader {
        DirectLoader() {
        }

        @Override // com.google.common.base.FinalizableReferenceQueue.FinalizerLoader
        /* JADX INFO: renamed from: a */
        public Class mo79235a() {
            try {
                int i3 = Finalizer.f86135i;
                return Finalizer.class;
            } catch (ClassNotFoundException e3) {
                throw new AssertionError(e3);
            }
        }
    }

    interface FinalizerLoader {
        /* JADX INFO: renamed from: a */
        Class mo79235a();
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class SystemLoader implements FinalizerLoader {

        /* JADX INFO: renamed from: a */
        static boolean f85998a;

        SystemLoader() {
        }

        @Override // com.google.common.base.FinalizableReferenceQueue.FinalizerLoader
        /* JADX INFO: renamed from: a */
        public Class mo79235a() {
            if (f85998a) {
                return null;
            }
            try {
                ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
                if (systemClassLoader != null) {
                    try {
                        return systemClassLoader.loadClass("com.google.common.base.internal.Finalizer");
                    } catch (ClassNotFoundException unused) {
                    }
                }
                return null;
            } catch (SecurityException unused2) {
                FinalizableReferenceQueue.f85993f.info("Not allowed to access system class loader.");
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    static Method m79232c(Class cls) {
        try {
            return cls.getMethod("startFinalizer", Class.class, ReferenceQueue.class, PhantomReference.class);
        } catch (NoSuchMethodException e3) {
            throw new AssertionError(e3);
        }
    }

    /* JADX INFO: renamed from: d */
    private static Class m79233d(FinalizerLoader... finalizerLoaderArr) {
        for (FinalizerLoader finalizerLoader : finalizerLoaderArr) {
            Class clsMo79235a = finalizerLoader.mo79235a();
            if (clsMo79235a != null) {
                return clsMo79235a;
            }
        }
        throw new AssertionError();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    void m79234b() {
        if (this.f85997d) {
            return;
        }
        while (true) {
            Reference referencePoll = this.f85995b.poll();
            if (referencePoll == 0) {
                return;
            }
            referencePoll.clear();
            try {
                ((FinalizableReference) referencePoll).m79230a();
            } catch (Throwable th) {
                f85993f.log(Level.SEVERE, "Error cleaning up after reference.", th);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f85996c.enqueue();
        m79234b();
    }
}
