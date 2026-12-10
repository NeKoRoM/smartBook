package com.google.common.p200io;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes9.dex */
@ElementTypesAreNonnullByDefault
@Beta
@GwtIncompatible
public final class Closer implements Closeable {

    /* JADX INFO: renamed from: f */
    private static final Suppressor f87831f;

    /* JADX INFO: renamed from: b */
    final Suppressor f87832b;

    /* JADX INFO: renamed from: c */
    private final Deque f87833c = new ArrayDeque(4);

    /* JADX INFO: renamed from: d */
    private Throwable f87834d;

    /* JADX INFO: loaded from: classes7.dex */
    @VisibleForTesting
    static final class LoggingSuppressor implements Suppressor {

        /* JADX INFO: renamed from: a */
        static final LoggingSuppressor f87835a = new LoggingSuppressor();

        LoggingSuppressor() {
        }

        @Override // com.google.common.io.Closer.Suppressor
        /* JADX INFO: renamed from: a */
        public void mo81542a(Closeable closeable, Throwable th, Throwable th2) {
            Logger logger = Closeables.f87830a;
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(closeable);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 42);
            sb.append("Suppressing exception thrown when closing ");
            sb.append(strValueOf);
            logger.log(level, sb.toString(), th2);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @VisibleForTesting
    static final class SuppressingSuppressor implements Suppressor {

        /* JADX INFO: renamed from: a */
        private final Method f87836a;

        private SuppressingSuppressor(Method method) {
            this.f87836a = method;
        }

        /* JADX INFO: renamed from: b */
        static SuppressingSuppressor m81543b() {
            try {
                return new SuppressingSuppressor(Throwable.class.getMethod("addSuppressed", Throwable.class));
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // com.google.common.io.Closer.Suppressor
        /* JADX INFO: renamed from: a */
        public void mo81542a(Closeable closeable, Throwable th, Throwable th2) {
            if (th == th2) {
                return;
            }
            try {
                this.f87836a.invoke(th, th2);
            } catch (Throwable unused) {
                LoggingSuppressor.f87835a.mo81542a(closeable, th, th2);
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @VisibleForTesting
    interface Suppressor {
        /* JADX INFO: renamed from: a */
        void mo81542a(Closeable closeable, Throwable th, Throwable th2);
    }

    static {
        Suppressor suppressorM81543b = SuppressingSuppressor.m81543b();
        if (suppressorM81543b == null) {
            suppressorM81543b = LoggingSuppressor.f87835a;
        }
        f87831f = suppressorM81543b;
    }

    Closer(Suppressor suppressor) {
        this.f87832b = (Suppressor) Preconditions.m79303q(suppressor);
    }

    /* JADX INFO: renamed from: a */
    public static Closer m81539a() {
        return new Closer(f87831f);
    }

    /* JADX INFO: renamed from: b */
    public Closeable m81540b(Closeable closeable) {
        if (closeable != null) {
            this.f87833c.addFirst(closeable);
        }
        return closeable;
    }

    /* JADX INFO: renamed from: c */
    public RuntimeException m81541c(Throwable th) throws Throwable {
        Preconditions.m79303q(th);
        this.f87834d = th;
        Throwables.m79385m(th, IOException.class);
        throw new RuntimeException(th);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        Throwable th = this.f87834d;
        while (!this.f87833c.isEmpty()) {
            Closeable closeable = (Closeable) this.f87833c.removeFirst();
            try {
                closeable.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                } else {
                    this.f87832b.mo81542a(closeable, th, th2);
                }
            }
        }
        if (this.f87834d != null || th == null) {
            return;
        }
        Throwables.m79385m(th, IOException.class);
        throw new AssertionError(th);
    }
}
