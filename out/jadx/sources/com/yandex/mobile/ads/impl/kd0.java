package com.yandex.mobile.ads.impl;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.AsyncTimeout;
import okio.Buffer;
import okio.BufferedSource;
import okio.Sink;
import okio.Source;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class kd0 {

    /* JADX INFO: renamed from: a */
    private final int f154589a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final dd0 f154590b;

    /* JADX INFO: renamed from: c */
    private long f154591c;

    /* JADX INFO: renamed from: d */
    private long f154592d;

    /* JADX INFO: renamed from: e */
    private long f154593e;

    /* JADX INFO: renamed from: f */
    private long f154594f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final ArrayDeque<nb0> f154595g;

    /* JADX INFO: renamed from: h */
    private boolean f154596h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final C21923b f154597i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final C21922a f154598j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final C21924c f154599k;

    /* JADX INFO: renamed from: l */
    @NotNull
    private final C21924c f154600l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private g20 f154601m;

    /* JADX INFO: renamed from: n */
    @Nullable
    private IOException f154602n;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kd0$a */
    /* JADX INFO: loaded from: classes4.dex */
    @SourceDebugExtension
    public final class C21922a implements Sink {

        /* JADX INFO: renamed from: b */
        private boolean f154603b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final Buffer f154604c = new Buffer();

        /* JADX INFO: renamed from: d */
        private boolean f154605d;

        public C21922a(boolean z2) {
            this.f154603b = z2;
        }

        /* JADX INFO: renamed from: a */
        private final void m138163a(boolean z2) throws IOException {
            long jMin;
            boolean z3;
            kd0 kd0Var = kd0.this;
            synchronized (kd0Var) {
                try {
                    kd0Var.m138156o().enter();
                    while (kd0Var.m138155n() >= kd0Var.m138154m() && !this.f154603b && !this.f154605d && kd0Var.m138144d() == null) {
                        try {
                            kd0Var.m138161t();
                        } catch (Throwable th) {
                            kd0Var.m138156o().m138171a();
                            throw th;
                        }
                    }
                    kd0Var.m138156o().m138171a();
                    kd0Var.m138139b();
                    jMin = Math.min(kd0Var.m138154m() - kd0Var.m138155n(), this.f154604c.size());
                    kd0Var.m138145d(kd0Var.m138155n() + jMin);
                    z3 = z2 && jMin == this.f154604c.size();
                    Unit unit = Unit.f175455a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            kd0.this.m138156o().enter();
            try {
                kd0.this.m138142c().m135387a(kd0.this.m138147f(), z3, this.f154604c, jMin);
            } finally {
                kd0.this.m138156o().m138171a();
            }
        }

        /* JADX INFO: renamed from: a */
        public final boolean m138164a() {
            return this.f154605d;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m138165b() {
            return this.f154603b;
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            kd0 kd0Var = kd0.this;
            if (v12.f159687f && Thread.holdsLock(kd0Var)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + kd0Var);
            }
            kd0 kd0Var2 = kd0.this;
            synchronized (kd0Var2) {
                if (this.f154605d) {
                    return;
                }
                boolean z2 = kd0Var2.m138144d() == null;
                Unit unit = Unit.f175455a;
                if (!kd0.this.m138152k().f154603b) {
                    if (this.f154604c.size() > 0) {
                        while (this.f154604c.size() > 0) {
                            m138163a(true);
                        }
                    } else if (z2) {
                        kd0.this.m138142c().m135387a(kd0.this.m138147f(), true, (Buffer) null, 0L);
                    }
                }
                synchronized (kd0.this) {
                    this.f154605d = true;
                    Unit unit2 = Unit.f175455a;
                }
                kd0.this.m138142c().flush();
                kd0.this.m138133a();
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public final void flush() throws IOException {
            kd0 kd0Var = kd0.this;
            if (v12.f159687f && Thread.holdsLock(kd0Var)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + kd0Var);
            }
            kd0 kd0Var2 = kd0.this;
            synchronized (kd0Var2) {
                kd0Var2.m138139b();
                Unit unit = Unit.f175455a;
            }
            while (this.f154604c.size() > 0) {
                m138163a(false);
                kd0.this.m138142c().flush();
            }
        }

        @Override // okio.Sink
        @NotNull
        /* JADX INFO: renamed from: timeout */
        public final Timeout getTimeout() {
            return kd0.this.m138156o();
        }

        @Override // okio.Sink
        public final void write(@NotNull Buffer source, long j3) throws IOException {
            Intrinsics.m151744j(source, "source");
            kd0 kd0Var = kd0.this;
            if (!v12.f159687f || !Thread.holdsLock(kd0Var)) {
                this.f154604c.write(source, j3);
                while (this.f154604c.size() >= 16384) {
                    m138163a(false);
                }
            } else {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + kd0Var);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kd0$b */
    /* JADX INFO: loaded from: classes8.dex */
    @SourceDebugExtension
    public final class C21923b implements Source {

        /* JADX INFO: renamed from: b */
        private final long f154607b;

        /* JADX INFO: renamed from: c */
        private boolean f154608c;

        /* JADX INFO: renamed from: d */
        @NotNull
        private final Buffer f154609d = new Buffer();

        /* JADX INFO: renamed from: e */
        @NotNull
        private final Buffer f154610e = new Buffer();

        /* JADX INFO: renamed from: f */
        private boolean f154611f;

        public C21923b(long j3, boolean z2) {
            this.f154607b = j3;
            this.f154608c = z2;
        }

        /* JADX INFO: renamed from: a */
        private final void m138166a(long j3) {
            kd0 kd0Var = kd0.this;
            if (!v12.f159687f || !Thread.holdsLock(kd0Var)) {
                kd0.this.m138142c().m135393b(j3);
                return;
            }
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + kd0Var);
        }

        /* JADX INFO: renamed from: a */
        public final void m138167a(@NotNull BufferedSource source, long j3) throws IOException {
            boolean z2;
            boolean z3;
            long size;
            Intrinsics.m151744j(source, "source");
            kd0 kd0Var = kd0.this;
            if (v12.f159687f && Thread.holdsLock(kd0Var)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + kd0Var);
            }
            while (j3 > 0) {
                synchronized (kd0.this) {
                    z2 = this.f154608c;
                    z3 = this.f154610e.size() + j3 > this.f154607b;
                    Unit unit = Unit.f175455a;
                }
                if (z3) {
                    source.skip(j3);
                    kd0.this.m138135a(g20.f152618g);
                    return;
                }
                if (z2) {
                    source.skip(j3);
                    return;
                }
                long j4 = source.read(this.f154609d, j3);
                if (j4 == -1) {
                    throw new EOFException();
                }
                j3 -= j4;
                kd0 kd0Var2 = kd0.this;
                synchronized (kd0Var2) {
                    try {
                        if (this.f154611f) {
                            size = this.f154609d.size();
                            this.f154609d.clear();
                        } else {
                            boolean z4 = this.f154610e.size() == 0;
                            this.f154610e.writeAll(this.f154609d);
                            if (z4) {
                                Intrinsics.m151742h(kd0Var2, "null cannot be cast to non-null type java.lang.Object");
                                kd0Var2.notifyAll();
                            }
                            size = 0;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (size > 0) {
                    m138166a(size);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final boolean m138168a() {
            return this.f154611f;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m138169b() {
            return this.f154608c;
        }

        /* JADX INFO: renamed from: c */
        public final void m138170c() {
            this.f154608c = true;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            long size;
            kd0 kd0Var = kd0.this;
            synchronized (kd0Var) {
                this.f154611f = true;
                size = this.f154610e.size();
                this.f154610e.clear();
                Intrinsics.m151742h(kd0Var, "null cannot be cast to non-null type java.lang.Object");
                kd0Var.notifyAll();
                Unit unit = Unit.f175455a;
            }
            if (size > 0) {
                m138166a(size);
            }
            kd0.this.m138133a();
        }

        @Override // okio.Source
        public final long read(@NotNull Buffer sink, long j3) throws IOException {
            IOException iOExceptionM138146e;
            boolean z2;
            long j4;
            Intrinsics.m151744j(sink, "sink");
            long j5 = 0;
            if (j3 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
            }
            while (true) {
                kd0 kd0Var = kd0.this;
                synchronized (kd0Var) {
                    kd0Var.m138150i().enter();
                    try {
                        if (kd0Var.m138144d() != null) {
                            iOExceptionM138146e = kd0Var.m138146e();
                            if (iOExceptionM138146e == null) {
                                g20 g20VarM138144d = kd0Var.m138144d();
                                Intrinsics.m151741g(g20VarM138144d);
                                iOExceptionM138146e = new wv1(g20VarM138144d);
                            }
                        } else {
                            iOExceptionM138146e = null;
                        }
                        if (this.f154611f) {
                            throw new IOException("stream closed");
                        }
                        z2 = false;
                        if (this.f154610e.size() > j5) {
                            Buffer buffer = this.f154610e;
                            j4 = buffer.read(sink, Math.min(j3, buffer.size()));
                            kd0Var.m138143c(kd0Var.m138149h() + j4);
                            long jM138149h = kd0Var.m138149h() - kd0Var.m138148g();
                            if (iOExceptionM138146e == null && jM138149h >= kd0Var.m138142c().m135402g().m136437b() / 2) {
                                kd0Var.m138142c().m135383a(kd0Var.m138147f(), jM138149h);
                                kd0Var.m138140b(kd0Var.m138149h());
                            }
                        } else {
                            if (!this.f154608c && iOExceptionM138146e == null) {
                                kd0Var.m138161t();
                                z2 = true;
                            }
                            j4 = -1;
                        }
                        kd0Var.m138150i().m138171a();
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        kd0Var.m138150i().m138171a();
                        throw th;
                    }
                    throw th;
                }
                if (!z2) {
                    if (j4 != -1) {
                        m138166a(j4);
                        return j4;
                    }
                    if (iOExceptionM138146e == null) {
                        return -1L;
                    }
                    throw iOExceptionM138146e;
                }
                j5 = 0;
            }
        }

        @Override // okio.Source
        @NotNull
        /* JADX INFO: renamed from: timeout */
        public final Timeout getTimeout() {
            return kd0.this.m138150i();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kd0$c */
    /* JADX INFO: loaded from: classes9.dex */
    public final class C21924c extends AsyncTimeout {
        public C21924c() {
        }

        /* JADX INFO: renamed from: a */
        public final void m138171a() throws IOException {
            if (exit()) {
                throw newTimeoutException(null);
            }
        }

        @Override // okio.AsyncTimeout
        @NotNull
        protected final IOException newTimeoutException(@Nullable IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // okio.AsyncTimeout
        protected final void timedOut() {
            kd0.this.m138135a(g20.f152620i);
            kd0.this.m138142c().m135407l();
        }
    }

    public kd0(int i3, @NotNull dd0 connection, boolean z2, boolean z3, @Nullable nb0 nb0Var) {
        Intrinsics.m151744j(connection, "connection");
        this.f154589a = i3;
        this.f154590b = connection;
        this.f154594f = connection.m135403h().m136437b();
        ArrayDeque<nb0> arrayDeque = new ArrayDeque<>();
        this.f154595g = arrayDeque;
        this.f154597i = new C21923b(connection.m135402g().m136437b(), z3);
        this.f154598j = new C21922a(z2);
        this.f154599k = new C21924c();
        this.f154600l = new C21924c();
        if (nb0Var == null) {
            if (!m138157p()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (m138157p()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(nb0Var);
        }
    }

    /* JADX INFO: renamed from: b */
    private final boolean m138132b(g20 g20Var, IOException iOException) {
        if (v12.f159687f && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (this.f154601m != null) {
                return false;
            }
            if (this.f154597i.m138169b() && this.f154598j.m138165b()) {
                return false;
            }
            this.f154601m = g20Var;
            this.f154602n = iOException;
            Intrinsics.m151742h(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            Unit unit = Unit.f175455a;
            this.f154590b.m135395c(this.f154589a);
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138133a() throws IOException {
        boolean z2;
        boolean zM138158q;
        if (v12.f159687f && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                z2 = !this.f154597i.m138169b() && this.f154597i.m138168a() && (this.f154598j.m138165b() || this.f154598j.m138164a());
                zM138158q = m138158q();
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            if (zM138158q) {
                return;
            }
            this.f154590b.m135395c(this.f154589a);
        } else {
            g20 rstStatusCode = g20.f152620i;
            Intrinsics.m151744j(rstStatusCode, "rstStatusCode");
            if (m138132b(rstStatusCode, null)) {
                this.f154590b.m135392b(this.f154589a, rstStatusCode);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138134a(long j3) {
        this.f154594f += j3;
        if (j3 > 0) {
            Intrinsics.m151742h(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138135a(@NotNull g20 errorCode) {
        Intrinsics.m151744j(errorCode, "errorCode");
        if (m138132b(errorCode, null)) {
            this.f154590b.m135397c(this.f154589a, errorCode);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138136a(@NotNull g20 rstStatusCode, @Nullable IOException iOException) throws IOException {
        Intrinsics.m151744j(rstStatusCode, "rstStatusCode");
        if (m138132b(rstStatusCode, iOException)) {
            this.f154590b.m135392b(this.f154589a, rstStatusCode);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138137a(@NotNull nb0 headers, boolean z2) {
        boolean zM138158q;
        Intrinsics.m151744j(headers, "headers");
        if (v12.f159687f && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                if (this.f154596h && z2) {
                    this.f154597i.getClass();
                } else {
                    this.f154596h = true;
                    this.f154595g.add(headers);
                }
                if (z2) {
                    this.f154597i.m138170c();
                }
                zM138158q = m138158q();
                Intrinsics.m151742h(this, "null cannot be cast to non-null type java.lang.Object");
                notifyAll();
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zM138158q) {
            return;
        }
        this.f154590b.m135395c(this.f154589a);
    }

    /* JADX INFO: renamed from: a */
    public final void m138138a(@NotNull BufferedSource source, int i3) throws IOException {
        Intrinsics.m151744j(source, "source");
        if (!v12.f159687f || !Thread.holdsLock(this)) {
            this.f154597i.m138167a(source, i3);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    /* JADX INFO: renamed from: b */
    public final void m138139b() throws IOException {
        if (this.f154598j.m138164a()) {
            throw new IOException("stream closed");
        }
        if (this.f154598j.m138165b()) {
            throw new IOException("stream finished");
        }
        if (this.f154601m != null) {
            IOException iOException = this.f154602n;
            if (iOException != null) {
                throw iOException;
            }
            g20 g20Var = this.f154601m;
            Intrinsics.m151741g(g20Var);
            throw new wv1(g20Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m138140b(long j3) {
        this.f154592d = j3;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m138141b(@NotNull g20 errorCode) {
        Intrinsics.m151744j(errorCode, "errorCode");
        if (this.f154601m == null) {
            this.f154601m = errorCode;
            Intrinsics.m151742h(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final dd0 m138142c() {
        return this.f154590b;
    }

    /* JADX INFO: renamed from: c */
    public final void m138143c(long j3) {
        this.f154591c = j3;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final synchronized g20 m138144d() {
        return this.f154601m;
    }

    /* JADX INFO: renamed from: d */
    public final void m138145d(long j3) {
        this.f154593e = j3;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final IOException m138146e() {
        return this.f154602n;
    }

    /* JADX INFO: renamed from: f */
    public final int m138147f() {
        return this.f154589a;
    }

    /* JADX INFO: renamed from: g */
    public final long m138148g() {
        return this.f154592d;
    }

    /* JADX INFO: renamed from: h */
    public final long m138149h() {
        return this.f154591c;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final C21924c m138150i() {
        return this.f154599k;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final C21922a m138151j() {
        synchronized (this) {
            try {
                if (!this.f154596h && !m138157p()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f154598j;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final C21922a m138152k() {
        return this.f154598j;
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    public final C21923b m138153l() {
        return this.f154597i;
    }

    /* JADX INFO: renamed from: m */
    public final long m138154m() {
        return this.f154594f;
    }

    /* JADX INFO: renamed from: n */
    public final long m138155n() {
        return this.f154593e;
    }

    @NotNull
    /* JADX INFO: renamed from: o */
    public final C21924c m138156o() {
        return this.f154600l;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m138157p() {
        return this.f154590b.m135394b() == ((this.f154589a & 1) == 1);
    }

    /* JADX INFO: renamed from: q */
    public final synchronized boolean m138158q() {
        try {
            if (this.f154601m != null) {
                return false;
            }
            if (this.f154597i.m138169b() || this.f154597i.m138168a()) {
                if ((this.f154598j.m138165b() || this.f154598j.m138164a()) && this.f154596h) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    public final C21924c m138159r() {
        return this.f154599k;
    }

    @NotNull
    /* JADX INFO: renamed from: s */
    public final synchronized nb0 m138160s() throws IOException {
        nb0 nb0VarRemoveFirst;
        this.f154599k.enter();
        while (this.f154595g.isEmpty() && this.f154601m == null) {
            try {
                m138161t();
            } catch (Throwable th) {
                this.f154599k.m138171a();
                throw th;
            }
        }
        this.f154599k.m138171a();
        if (this.f154595g.isEmpty()) {
            IOException iOException = this.f154602n;
            if (iOException != null) {
                throw iOException;
            }
            g20 g20Var = this.f154601m;
            Intrinsics.m151741g(g20Var);
            throw new wv1(g20Var);
        }
        nb0VarRemoveFirst = this.f154595g.removeFirst();
        Intrinsics.m151743i(nb0VarRemoveFirst, "removeFirst(...)");
        return nb0VarRemoveFirst;
    }

    /* JADX INFO: renamed from: t */
    public final void m138161t() throws InterruptedIOException {
        try {
            Intrinsics.m151742h(this, "null cannot be cast to non-null type java.lang.Object");
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: u */
    public final C21924c m138162u() {
        return this.f154600l;
    }
}
