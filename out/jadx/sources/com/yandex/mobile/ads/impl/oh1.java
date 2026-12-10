package com.yandex.mobile.ads.impl;

import androidx.core.app.NotificationCompat;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import kotlin.ExceptionsKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.AsyncTimeout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class oh1 implements InterfaceC21803il {

    /* JADX INFO: renamed from: b */
    @NotNull
    private final k81 f156309b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final lj1 f156310c;

    /* JADX INFO: renamed from: d */
    private final boolean f156311d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final rh1 f156312e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final i20 f156313f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final C22189c f156314g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final AtomicBoolean f156315h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private Object f156316i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private o20 f156317j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private ph1 f156318k;

    /* JADX INFO: renamed from: l */
    private boolean f156319l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private m20 f156320m;

    /* JADX INFO: renamed from: n */
    private boolean f156321n;

    /* JADX INFO: renamed from: o */
    private boolean f156322o;

    /* JADX INFO: renamed from: p */
    private boolean f156323p;

    /* JADX INFO: renamed from: q */
    private volatile boolean f156324q;

    /* JADX INFO: renamed from: r */
    @Nullable
    private volatile m20 f156325r;

    /* JADX INFO: renamed from: s */
    @Nullable
    private volatile ph1 f156326s;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.oh1$a */
    /* JADX INFO: loaded from: classes12.dex */
    @SourceDebugExtension
    public final class RunnableC22187a implements Runnable {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final InterfaceC22323ql f156327b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private volatile AtomicInteger f156328c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ oh1 f156329d;

        public RunnableC22187a(oh1 oh1Var, @NotNull InterfaceC22323ql responseCallback) {
            Intrinsics.m151744j(responseCallback, "responseCallback");
            this.f156329d = oh1Var;
            this.f156327b = responseCallback;
            this.f156328c = new AtomicInteger(0);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final oh1 m139462a() {
            return this.f156329d;
        }

        /* JADX INFO: renamed from: a */
        public final void m139463a(@NotNull RunnableC22187a other) {
            Intrinsics.m151744j(other, "other");
            this.f156328c = other.f156328c;
        }

        /* JADX INFO: renamed from: a */
        public final void m139464a(@NotNull ExecutorService executorService) {
            Intrinsics.m151744j(executorService, "executorService");
            C22864yy c22864yyM138057i = this.f156329d.m139450c().m138057i();
            if (v12.f159687f && Thread.holdsLock(c22864yyM138057i)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + c22864yyM138057i);
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e3) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e3);
                    this.f156329d.m139448b(interruptedIOException);
                    this.f156327b.mo139081a(interruptedIOException);
                    this.f156329d.m139450c().m138057i().m143451b(this);
                }
            } catch (Throwable th) {
                this.f156329d.m139450c().m138057i().m143451b(this);
                throw th;
            }
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final AtomicInteger m139465b() {
            return this.f156328c;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final String m139466c() {
            return this.f156329d.m139455h().m138601g().m134366g();
        }

        @Override // java.lang.Runnable
        public final void run() {
            C22864yy c22864yyM138057i;
            String str = "OkHttp " + this.f156329d.m139458k();
            oh1 oh1Var = this.f156329d;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(str);
            try {
                oh1Var.f156314g.enter();
                boolean z2 = false;
                try {
                    try {
                        try {
                            this.f156327b.mo139080a(oh1Var.m139456i());
                            c22864yyM138057i = oh1Var.m139450c().m138057i();
                        } catch (IOException e3) {
                            e = e3;
                            z2 = true;
                            if (z2) {
                                int i3 = qb1.f157239c;
                                qb1 qb1VarM140023a = qb1.C22308a.m140023a();
                                String str2 = "Callback failure for " + oh1Var.m139439o();
                                qb1VarM140023a.getClass();
                                qb1.m140020a(4, str2, e);
                            } else {
                                this.f156327b.mo139081a(e);
                            }
                            c22864yyM138057i = oh1Var.m139450c().m138057i();
                        } catch (Throwable th) {
                            th = th;
                            z2 = true;
                            oh1Var.m139442a();
                            if (!z2) {
                                IOException iOException = new IOException("canceled due to " + th);
                                ExceptionsKt.m150662a(iOException, th);
                                this.f156327b.mo139081a(iOException);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        oh1Var.m139450c().m138057i().m143451b(this);
                        throw th2;
                    }
                } catch (IOException e4) {
                    e = e4;
                } catch (Throwable th3) {
                    th = th3;
                }
                c22864yyM138057i.m143451b(this);
                threadCurrentThread.setName(name);
            } catch (Throwable th4) {
                threadCurrentThread.setName(name);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.oh1$b */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C22188b extends WeakReference<oh1> {

        /* JADX INFO: renamed from: a */
        @Nullable
        private final Object f156330a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22188b(@NotNull oh1 referent, @Nullable Object obj) {
            super(referent);
            Intrinsics.m151744j(referent, "referent");
            this.f156330a = obj;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final Object m139467a() {
            return this.f156330a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.oh1$c */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C22189c extends AsyncTimeout {
        C22189c() {
        }

        @Override // okio.AsyncTimeout
        protected final void timedOut() {
            oh1.this.m139442a();
        }
    }

    public oh1(@NotNull k81 client, @NotNull lj1 originalRequest, boolean z2) {
        Intrinsics.m151744j(client, "client");
        Intrinsics.m151744j(originalRequest, "originalRequest");
        this.f156309b = client;
        this.f156310c = originalRequest;
        this.f156311d = z2;
        this.f156312e = client.m138054f().m135525a();
        this.f156313f = client.m138059k().mo134633a(this);
        C22189c c22189c = new C22189c();
        c22189c.timeout(0, TimeUnit.MILLISECONDS);
        this.f156314g = c22189c;
        this.f156315h = new AtomicBoolean();
        this.f156323p = true;
    }

    /* JADX INFO: renamed from: a */
    private final <E extends IOException> E m139437a(E e3) {
        E interruptedIOException;
        Socket socketM139459l;
        boolean z2 = v12.f159687f;
        if (z2 && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        ph1 ph1Var = this.f156318k;
        if (ph1Var != null) {
            if (z2 && Thread.holdsLock(ph1Var)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + ph1Var);
            }
            synchronized (ph1Var) {
                socketM139459l = m139459l();
            }
            if (this.f156318k == null) {
                if (socketM139459l != null) {
                    v12.m141844a(socketM139459l);
                }
                this.f156313f.getClass();
                i20.m137190a(this, ph1Var);
            } else if (socketM139459l != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (!this.f156319l && this.f156314g.exit()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (e3 != null) {
                interruptedIOException.initCause(e3);
            }
        } else {
            interruptedIOException = e3;
        }
        if (e3 != null) {
            i20 i20Var = this.f156313f;
            Intrinsics.m151741g(interruptedIOException);
            i20Var.getClass();
            i20.m137191a(this, interruptedIOException);
        } else {
            this.f156313f.getClass();
            i20.m137189a((InterfaceC21803il) this);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final String m139439o() throws EOFException {
        return (this.f156324q ? "canceled " : "") + (this.f156311d ? "web socket" : NotificationCompat.CATEGORY_CALL) + " to " + this.f156310c.m138601g().m134369j();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final m20 m139440a(@NotNull sh1 chain) throws IOException {
        Intrinsics.m151744j(chain, "chain");
        synchronized (this) {
            if (!this.f156323p) {
                throw new IllegalStateException("released");
            }
            if (this.f156322o) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.f156321n) {
                throw new IllegalStateException("Check failed.");
            }
            Unit unit = Unit.f175455a;
        }
        o20 o20Var = this.f156317j;
        Intrinsics.m151741g(o20Var);
        m20 m20Var = new m20(this, this.f156313f, o20Var, o20Var.m139334a(this.f156309b, chain));
        this.f156320m = m20Var;
        this.f156325r = m20Var;
        synchronized (this) {
            this.f156321n = true;
            this.f156322o = true;
        }
        if (this.f156324q) {
            throw new IOException("Canceled");
        }
        return m20Var;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0021 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:46:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:46:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    /* JADX INFO: renamed from: a */
    public final <E extends IOException> E m139441a(@NotNull m20 exchange, boolean z2, boolean z3, E e3) {
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Intrinsics.m151744j(exchange, "exchange");
        if (!Intrinsics.m151739e(exchange, this.f156325r)) {
            return e3;
        }
        synchronized (this) {
            z4 = false;
            if (z2) {
                try {
                    if (this.f156321n) {
                        if (z2) {
                            this.f156321n = false;
                        }
                        if (z3) {
                            this.f156322o = false;
                        }
                        z6 = this.f156321n;
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        if (!z6) {
                            z4 = true;
                        }
                        z5 = z4;
                        z4 = z7;
                    } else if (z3 || !this.f156322o) {
                        z5 = false;
                    } else {
                        if (z2) {
                            this.f156321n = false;
                        }
                        if (z3) {
                            this.f156322o = false;
                        }
                        z6 = this.f156321n;
                        if (z6 || this.f156322o) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        if (!z6 && !this.f156322o && !this.f156323p) {
                            z4 = true;
                        }
                        z5 = z4;
                        z4 = z7;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                if (z3) {
                }
                z5 = false;
            }
            Unit unit = Unit.f175455a;
        }
        if (z4) {
            this.f156325r = null;
            ph1 ph1Var = this.f156318k;
            if (ph1Var != null) {
                ph1Var.m139823g();
            }
        }
        return z5 ? (E) m139437a(e3) : e3;
    }

    /* JADX INFO: renamed from: a */
    public final void m139442a() {
        if (this.f156324q) {
            return;
        }
        this.f156324q = true;
        m20 m20Var = this.f156325r;
        if (m20Var != null) {
            m20Var.m138768a();
        }
        ph1 ph1Var = this.f156326s;
        if (ph1Var != null) {
            ph1Var.m139812a();
        }
        this.f156313f.getClass();
        Intrinsics.m151744j(this, "call");
    }

    /* JADX INFO: renamed from: a */
    public final void m139443a(@NotNull lj1 request, boolean z2) {
        SSLSocketFactory sSLSocketFactoryM138072x;
        j81 j81VarM138063o;
        C21282am c21282amM138052d;
        Intrinsics.m151744j(request, "request");
        if (this.f156320m != null) {
            throw new IllegalStateException("Check failed.");
        }
        synchronized (this) {
            if (this.f156322o) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
            if (this.f156321n) {
                throw new IllegalStateException("Check failed.");
            }
            Unit unit = Unit.f175455a;
        }
        if (z2) {
            rh1 rh1Var = this.f156312e;
            be0 be0VarM138601g = request.m138601g();
            if (be0VarM138601g.m134367h()) {
                sSLSocketFactoryM138072x = this.f156309b.m138072x();
                j81VarM138063o = this.f156309b.m138063o();
                c21282amM138052d = this.f156309b.m138052d();
            } else {
                sSLSocketFactoryM138072x = null;
                j81VarM138063o = null;
                c21282amM138052d = null;
            }
            String strM134366g = be0VarM138601g.m134366g();
            int iM134368i = be0VarM138601g.m134368i();
            s00 s00VarM138058j = this.f156309b.m138058j();
            SocketFactory socketFactoryM138071w = this.f156309b.m138071w();
            InterfaceC21605fg interfaceC21605fgM138067s = this.f156309b.m138067s();
            this.f156309b.getClass();
            this.f156317j = new o20(rh1Var, new C22620v9(strM134366g, iM134368i, s00VarM138058j, socketFactoryM138071w, sSLSocketFactoryM138072x, j81VarM138063o, c21282amM138052d, interfaceC21605fgM138067s, this.f156309b.m138066r(), this.f156309b.m138055g(), this.f156309b.m138068t()), this, this.f156313f);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m139444a(@NotNull ph1 connection) {
        Intrinsics.m151744j(connection, "connection");
        if (!v12.f159687f || Thread.holdsLock(connection)) {
            if (this.f156318k != null) {
                throw new IllegalStateException("Check failed.");
            }
            this.f156318k = connection;
            connection.m139818b().add(new C22188b(this, this.f156316i));
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
    }

    /* JADX INFO: renamed from: a */
    public final void m139445a(@NotNull InterfaceC22323ql responseCallback) {
        Intrinsics.m151744j(responseCallback, "responseCallback");
        if (!this.f156315h.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f156316i = qb1.f157237a.mo134313b();
        this.f156313f.getClass();
        Intrinsics.m151744j(this, "call");
        this.f156309b.m138057i().m143449a(new RunnableC22187a(this, responseCallback));
    }

    /* JADX INFO: renamed from: a */
    public final void m139446a(boolean z2) {
        m20 m20Var;
        synchronized (this) {
            if (!this.f156323p) {
                throw new IllegalStateException("released");
            }
            Unit unit = Unit.f175455a;
        }
        if (z2 && (m20Var = this.f156325r) != null) {
            m20Var.m138769b();
        }
        this.f156320m = null;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final ik1 m139447b() {
        if (!this.f156315h.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f156314g.enter();
        this.f156316i = qb1.f157237a.mo134313b();
        this.f156313f.getClass();
        Intrinsics.m151744j(this, "call");
        try {
            this.f156309b.m138057i().m143450a(this);
            return m139456i();
        } finally {
            this.f156309b.m138057i().m143452b(this);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final IOException m139448b(@Nullable IOException iOException) {
        boolean z2;
        synchronized (this) {
            try {
                z2 = false;
                if (this.f156323p) {
                    this.f156323p = false;
                    if (!this.f156321n && !this.f156322o) {
                        z2 = true;
                    }
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2 ? m139437a(iOException) : iOException;
    }

    /* JADX INFO: renamed from: b */
    public final void m139449b(@Nullable ph1 ph1Var) {
        this.f156326s = ph1Var;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final k81 m139450c() {
        return this.f156309b;
    }

    public final Object clone() {
        return new oh1(this.f156309b, this.f156310c, this.f156311d);
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final ph1 m139451d() {
        return this.f156318k;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final i20 m139452e() {
        return this.f156313f;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m139453f() {
        return this.f156311d;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public final m20 m139454g() {
        return this.f156320m;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final lj1 m139455h() {
        return this.f156310c;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x009a  */
    @NotNull
    /* JADX INFO: renamed from: i */
    public final ik1 m139456i() throws Throwable {
        ArrayList arrayList = new ArrayList();
        CollectionsKt.m151060E(arrayList, this.f156309b.m138064p());
        arrayList.add(new zk1(this.f156309b));
        arrayList.add(new C22843yj(this.f156309b.m138056h()));
        this.f156309b.getClass();
        arrayList.add(new C22844yk());
        arrayList.add(C21419cp.f151093a);
        if (!this.f156311d) {
            CollectionsKt.m151060E(arrayList, this.f156309b.m138065q());
        }
        arrayList.add(new C21874jl(this.f156311d));
        boolean z2 = false;
        try {
            ik1 ik1VarM140732a = new sh1(this, arrayList, 0, null, this.f156310c, this.f156309b.m138053e(), this.f156309b.m138069u(), this.f156309b.m138073z()).m140732a(this.f156310c);
            if (this.f156324q) {
                v12.m141843a((Closeable) ik1VarM140732a);
                throw new IOException("Canceled");
            }
            m139448b((IOException) null);
            return ik1VarM140732a;
        } catch (IOException e3) {
            try {
                IOException iOExceptionM139448b = m139448b(e3);
                Intrinsics.m151742h(iOExceptionM139448b, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionM139448b;
            } catch (Throwable th) {
                th = th;
                z2 = true;
                if (!z2) {
                    m139448b((IOException) null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (!z2) {
                m139448b((IOException) null);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m139457j() {
        return this.f156324q;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final String m139458k() {
        return this.f156310c.m138601g().m134369j();
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public final Socket m139459l() {
        ph1 ph1Var = this.f156318k;
        Intrinsics.m151741g(ph1Var);
        if (v12.f159687f && !Thread.holdsLock(ph1Var)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + ph1Var);
        }
        ArrayList arrayListM139818b = ph1Var.m139818b();
        Iterator it = arrayListM139818b.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            if (Intrinsics.m151739e(((Reference) it.next()).get(), this)) {
                break;
            }
            i3++;
        }
        if (i3 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        arrayListM139818b.remove(i3);
        this.f156318k = null;
        if (arrayListM139818b.isEmpty()) {
            ph1Var.m139814a(System.nanoTime());
            if (this.f156312e.m140337a(ph1Var)) {
                return ph1Var.m139829m();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m139460m() {
        o20 o20Var = this.f156317j;
        Intrinsics.m151741g(o20Var);
        return o20Var.m139338b();
    }

    /* JADX INFO: renamed from: n */
    public final void m139461n() {
        if (this.f156319l) {
            throw new IllegalStateException("Check failed.");
        }
        this.f156319l = true;
        this.f156314g.exit();
    }
}
