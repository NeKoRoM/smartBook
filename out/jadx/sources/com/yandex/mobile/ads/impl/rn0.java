package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes6.dex */
public final class rn0 {

    /* JADX INFO: renamed from: d */
    public static final C22384b f157828d;

    /* JADX INFO: renamed from: e */
    public static final C22384b f157829e;

    /* JADX INFO: renamed from: a */
    private final ExecutorService f157830a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private HandlerC22385c<? extends InterfaceC22386d> f157831b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private IOException f157832c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rn0$a */
    /* JADX INFO: loaded from: classes3.dex */
    public interface InterfaceC22383a<T extends InterfaceC22386d> {
        /* JADX INFO: renamed from: a */
        C22384b mo140405a(T t2, long j3, long j4, IOException iOException, int i3);

        /* JADX INFO: renamed from: a */
        void mo140406a(T t2, long j3, long j4);

        /* JADX INFO: renamed from: a */
        void mo140407a(T t2, long j3, long j4, boolean z2);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rn0$b */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C22384b {

        /* JADX INFO: renamed from: a */
        private final int f157833a;

        /* JADX INFO: renamed from: b */
        private final long f157834b;

        private C22384b(int i3, long j3) {
            this.f157833a = i3;
            this.f157834b = j3;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m140410a() {
            int i3 = this.f157833a;
            return i3 == 0 || i3 == 1;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rn0$c */
    /* JADX INFO: loaded from: classes3.dex */
    @SuppressLint({"HandlerLeak"})
    private final class HandlerC22385c<T extends InterfaceC22386d> extends Handler implements Runnable {

        /* JADX INFO: renamed from: b */
        public final int f157835b;

        /* JADX INFO: renamed from: c */
        private final T f157836c;

        /* JADX INFO: renamed from: d */
        private final long f157837d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private InterfaceC22383a<T> f157838e;

        /* JADX INFO: renamed from: f */
        @Nullable
        private IOException f157839f;

        /* JADX INFO: renamed from: g */
        private int f157840g;

        /* JADX INFO: renamed from: h */
        @Nullable
        private Thread f157841h;

        /* JADX INFO: renamed from: i */
        private boolean f157842i;

        /* JADX INFO: renamed from: j */
        private volatile boolean f157843j;

        public HandlerC22385c(Looper looper, T t2, InterfaceC22383a<T> interfaceC22383a, int i3, long j3) {
            super(looper);
            this.f157836c = t2;
            this.f157838e = interfaceC22383a;
            this.f157835b = i3;
            this.f157837d = j3;
        }

        /* JADX INFO: renamed from: a */
        public final void m140414a(boolean z2) {
            this.f157843j = z2;
            this.f157839f = null;
            if (hasMessages(0)) {
                this.f157842i = true;
                removeMessages(0);
                if (!z2) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f157842i = true;
                        this.f157836c.mo140416b();
                        Thread thread = this.f157841h;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z2) {
                rn0.this.f157831b = null;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                InterfaceC22383a<T> interfaceC22383a = this.f157838e;
                interfaceC22383a.getClass();
                interfaceC22383a.mo140407a(this.f157836c, jElapsedRealtime, jElapsedRealtime - this.f157837d, true);
                this.f157838e = null;
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (this.f157843j) {
                return;
            }
            int i3 = message.what;
            if (i3 == 0) {
                this.f157839f = null;
                rn0 rn0Var = rn0.this;
                ExecutorService executorService = rn0Var.f157830a;
                HandlerC22385c handlerC22385c = rn0Var.f157831b;
                handlerC22385c.getClass();
                executorService.execute(handlerC22385c);
                return;
            }
            if (i3 == 3) {
                throw ((Error) message.obj);
            }
            rn0.this.f157831b = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j3 = jElapsedRealtime - this.f157837d;
            InterfaceC22383a<T> interfaceC22383a = this.f157838e;
            interfaceC22383a.getClass();
            if (this.f157842i) {
                interfaceC22383a.mo140407a(this.f157836c, jElapsedRealtime, j3, false);
                return;
            }
            int i4 = message.what;
            if (i4 == 1) {
                try {
                    interfaceC22383a.mo140406a(this.f157836c, jElapsedRealtime, j3);
                    return;
                } catch (RuntimeException e3) {
                    oo0.m139502a("LoadTask", "Unexpected exception handling load completed", e3);
                    rn0.this.f157832c = new C22389g(e3);
                    return;
                }
            }
            if (i4 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f157839f = iOException;
            int i5 = this.f157840g + 1;
            this.f157840g = i5;
            C22384b c22384bMo140405a = interfaceC22383a.mo140405a(this.f157836c, jElapsedRealtime, j3, iOException, i5);
            int i6 = c22384bMo140405a.f157833a;
            if (i6 == 3) {
                rn0.this.f157832c = this.f157839f;
                return;
            }
            if (i6 != 2) {
                if (i6 == 1) {
                    this.f157840g = 1;
                }
                long jMin = c22384bMo140405a.f157834b;
                if (jMin == C16907C.TIME_UNSET) {
                    jMin = Math.min((this.f157840g - 1) * 1000, 5000);
                }
                rn0 rn0Var2 = rn0.this;
                if (rn0Var2.f157831b != null) {
                    throw new IllegalStateException();
                }
                rn0Var2.f157831b = this;
                if (jMin > 0) {
                    sendEmptyMessageDelayed(0, jMin);
                } else {
                    this.f157839f = null;
                    rn0Var2.f157830a.execute(this);
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z2;
            try {
                synchronized (this) {
                    z2 = this.f157842i;
                    this.f157841h = Thread.currentThread();
                }
                if (!z2) {
                    ny1.m139267a("load:".concat(this.f157836c.getClass().getSimpleName()));
                    try {
                        this.f157836c.mo140415a();
                        ny1.m139266a();
                    } catch (Throwable th) {
                        ny1.m139266a();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f157841h = null;
                    Thread.interrupted();
                }
                if (this.f157843j) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e3) {
                if (this.f157843j) {
                    return;
                }
                obtainMessage(2, e3).sendToTarget();
            } catch (Exception e4) {
                if (this.f157843j) {
                    return;
                }
                oo0.m139502a("LoadTask", "Unexpected exception loading stream", e4);
                obtainMessage(2, new C22389g(e4)).sendToTarget();
            } catch (OutOfMemoryError e5) {
                if (this.f157843j) {
                    return;
                }
                oo0.m139502a("LoadTask", "OutOfMemory error loading stream", e5);
                obtainMessage(2, new C22389g(e5)).sendToTarget();
            } catch (Error e6) {
                if (!this.f157843j) {
                    oo0.m139502a("LoadTask", "Unexpected error loading stream", e6);
                    obtainMessage(3, e6).sendToTarget();
                }
                throw e6;
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rn0$d */
    /* JADX INFO: loaded from: classes8.dex */
    public interface InterfaceC22386d {
        /* JADX INFO: renamed from: a */
        void mo140415a() throws IOException;

        /* JADX INFO: renamed from: b */
        void mo140416b();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rn0$e */
    /* JADX INFO: loaded from: classes12.dex */
    public interface InterfaceC22387e {
        /* JADX INFO: renamed from: b */
        void mo140417b();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rn0$f */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class RunnableC22388f implements Runnable {

        /* JADX INFO: renamed from: b */
        private final InterfaceC22387e f157845b;

        public RunnableC22388f(InterfaceC22387e interfaceC22387e) {
            this.f157845b = interfaceC22387e;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f157845b.mo140417b();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rn0$g */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C22389g extends IOException {
        public C22389g(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    static {
        long j3 = C16907C.TIME_UNSET;
        f157828d = new C22384b(2, j3);
        f157829e = new C22384b(3, j3);
    }

    public rn0(String str) {
        this.f157830a = u12.m141320d("ExoPlayer:Loader:".concat(str));
    }

    /* JADX INFO: renamed from: a */
    public static C22384b m140393a(long j3, boolean z2) {
        return new C22384b(z2 ? 1 : 0, j3);
    }

    /* JADX INFO: renamed from: a */
    public final <T extends InterfaceC22386d> long m140398a(T t2, InterfaceC22383a<T> interfaceC22383a, int i3) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw new IllegalStateException();
        }
        this.f157832c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HandlerC22385c<? extends InterfaceC22386d> handlerC22385c = new HandlerC22385c<>(looperMyLooper, t2, interfaceC22383a, i3, jElapsedRealtime);
        if (this.f157831b != null) {
            throw new IllegalStateException();
        }
        this.f157831b = handlerC22385c;
        ((HandlerC22385c) handlerC22385c).f157839f = null;
        this.f157830a.execute(handlerC22385c);
        return jElapsedRealtime;
    }

    /* JADX INFO: renamed from: a */
    public final void m140399a() {
        HandlerC22385c<? extends InterfaceC22386d> handlerC22385c = this.f157831b;
        if (handlerC22385c == null) {
            throw new IllegalStateException();
        }
        handlerC22385c.m140414a(false);
    }

    /* JADX INFO: renamed from: a */
    public final void m140400a(int i3) throws IOException {
        IOException iOException = this.f157832c;
        if (iOException != null) {
            throw iOException;
        }
        HandlerC22385c<? extends InterfaceC22386d> handlerC22385c = this.f157831b;
        if (handlerC22385c != null) {
            if (i3 == Integer.MIN_VALUE) {
                i3 = handlerC22385c.f157835b;
            }
            IOException iOException2 = ((HandlerC22385c) handlerC22385c).f157839f;
            if (iOException2 != null && ((HandlerC22385c) handlerC22385c).f157840g > i3) {
                throw iOException2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m140401a(@Nullable InterfaceC22387e interfaceC22387e) {
        HandlerC22385c<? extends InterfaceC22386d> handlerC22385c = this.f157831b;
        if (handlerC22385c != null) {
            handlerC22385c.m140414a(true);
        }
        if (interfaceC22387e != null) {
            this.f157830a.execute(new RunnableC22388f(interfaceC22387e));
        }
        this.f157830a.shutdown();
    }

    /* JADX INFO: renamed from: b */
    public final void m140402b() {
        this.f157832c = null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m140403c() {
        return this.f157832c != null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m140404d() {
        return this.f157831b != null;
    }
}
