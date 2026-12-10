package org.apache.commons.p422io.input;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
final class ByteBufferCleaner {

    /* JADX INFO: renamed from: a */
    private static final Cleaner f184907a = m162639b();

    /* JADX INFO: loaded from: classes9.dex */
    private interface Cleaner {
        /* JADX INFO: renamed from: a */
        void mo162641a(ByteBuffer byteBuffer);
    }

    private static final class Java8Cleaner implements Cleaner {

        /* JADX INFO: renamed from: a */
        private final Method f184908a;

        /* JADX INFO: renamed from: b */
        private final Method f184909b;

        private Java8Cleaner() {
            this.f184909b = Class.forName("sun.misc.Cleaner").getMethod("clean", null);
            this.f184908a = Class.forName("sun.nio.ch.DirectBuffer").getMethod("cleaner", null);
        }

        @Override // org.apache.commons.io.input.ByteBufferCleaner.Cleaner
        /* JADX INFO: renamed from: a */
        public void mo162641a(ByteBuffer byteBuffer) throws IllegalAccessException, InvocationTargetException {
            Object objInvoke = this.f184908a.invoke(byteBuffer, null);
            if (objInvoke != null) {
                this.f184909b.invoke(objInvoke, null);
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class Java9Cleaner implements Cleaner {

        /* JADX INFO: renamed from: a */
        private final Object f184910a;

        /* JADX INFO: renamed from: b */
        private final Method f184911b;

        private Java9Cleaner() throws NoSuchFieldException, ClassNotFoundException {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            this.f184910a = declaredField.get(null);
            this.f184911b = cls.getMethod("invokeCleaner", ByteBuffer.class);
        }

        @Override // org.apache.commons.io.input.ByteBufferCleaner.Cleaner
        /* JADX INFO: renamed from: a */
        public void mo162641a(ByteBuffer byteBuffer) throws IllegalAccessException, InvocationTargetException {
            this.f184911b.invoke(this.f184910a, byteBuffer);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m162638a(ByteBuffer byteBuffer) {
        try {
            f184907a.mo162641a(byteBuffer);
        } catch (Exception e3) {
            throw new IllegalStateException("Failed to clean direct buffer.", e3);
        }
    }

    /* JADX INFO: renamed from: b */
    private static Cleaner m162639b() {
        try {
            return new Java8Cleaner();
        } catch (Exception e3) {
            try {
                return new Java9Cleaner();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to initialize a Cleaner.", e3);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    static boolean m162640c() {
        return f184907a != null;
    }
}
