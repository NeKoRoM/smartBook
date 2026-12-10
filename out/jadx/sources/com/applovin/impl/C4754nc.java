package com.applovin.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.applovin.impl.nc */
/* JADX INFO: loaded from: classes3.dex */
public final class C4754nc {

    /* JADX INFO: renamed from: d */
    public static final c f56891d;

    /* JADX INFO: renamed from: e */
    public static final c f56892e;

    /* JADX INFO: renamed from: f */
    public static final c f56893f;

    /* JADX INFO: renamed from: g */
    public static final c f56894g;

    /* JADX INFO: renamed from: a */
    private final ExecutorService f56895a;

    /* JADX INFO: renamed from: b */
    private d f56896b;

    /* JADX INFO: renamed from: c */
    private IOException f56897c;

    /* JADX INFO: renamed from: com.applovin.impl.nc$b */
    /* JADX INFO: loaded from: classes8.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        c mo46150a(e eVar, long j3, long j4, IOException iOException, int i3);

        /* JADX INFO: renamed from: a */
        void mo46157a(e eVar, long j3, long j4);

        /* JADX INFO: renamed from: a */
        void mo46158a(e eVar, long j3, long j4, boolean z2);
    }

    /* JADX INFO: renamed from: com.applovin.impl.nc$c */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private final int f56898a;

        /* JADX INFO: renamed from: b */
        private final long f56899b;

        private c(int i3, long j3) {
            this.f56898a = i3;
            this.f56899b = j3;
        }

        /* JADX INFO: renamed from: a */
        public boolean m50243a() {
            int i3 = this.f56898a;
            return i3 == 0 || i3 == 1;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.nc$d */
    /* JADX INFO: loaded from: classes11.dex */
    private final class d extends Handler implements Runnable {

        /* JADX INFO: renamed from: a */
        public final int f56900a;

        /* JADX INFO: renamed from: b */
        private final e f56901b;

        /* JADX INFO: renamed from: c */
        private final long f56902c;

        /* JADX INFO: renamed from: d */
        private b f56903d;

        /* JADX INFO: renamed from: f */
        private IOException f56904f;

        /* JADX INFO: renamed from: g */
        private int f56905g;

        /* JADX INFO: renamed from: h */
        private Thread f56906h;

        /* JADX INFO: renamed from: i */
        private boolean f56907i;

        /* JADX INFO: renamed from: j */
        private volatile boolean f56908j;

        public d(Looper looper, e eVar, b bVar, int i3, long j3) {
            super(looper);
            this.f56901b = eVar;
            this.f56903d = bVar;
            this.f56900a = i3;
            this.f56902c = j3;
        }

        /* JADX INFO: renamed from: a */
        private void m50244a() {
            this.f56904f = null;
            C4754nc.this.f56895a.execute((Runnable) AbstractC4198b1.m46363a(C4754nc.this.f56896b));
        }

        /* JADX INFO: renamed from: b */
        private void m50245b() {
            C4754nc.this.f56896b = null;
        }

        /* JADX INFO: renamed from: c */
        private long m50246c() {
            return Math.min((this.f56905g - 1) * 1000, 5000);
        }

        /* JADX INFO: renamed from: a */
        public void m50247a(int i3) throws IOException {
            IOException iOException = this.f56904f;
            if (iOException != null && this.f56905g > i3) {
                throw iOException;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m50248a(long j3) {
            AbstractC4198b1.m46369b(C4754nc.this.f56896b == null);
            C4754nc.this.f56896b = this;
            if (j3 > 0) {
                sendEmptyMessageDelayed(0, j3);
            } else {
                m50244a();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m50249a(boolean z2) {
            this.f56908j = z2;
            this.f56904f = null;
            if (hasMessages(0)) {
                this.f56907i = true;
                removeMessages(0);
                if (!z2) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f56907i = true;
                        this.f56901b.mo46185b();
                        Thread thread = this.f56906h;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z2) {
                m50245b();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((b) AbstractC4198b1.m46363a(this.f56903d)).mo46158a(this.f56901b, jElapsedRealtime, jElapsedRealtime - this.f56902c, true);
                this.f56903d = null;
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f56908j) {
                return;
            }
            int i3 = message.what;
            if (i3 == 0) {
                m50244a();
                return;
            }
            if (i3 == 3) {
                throw ((Error) message.obj);
            }
            m50245b();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j3 = jElapsedRealtime - this.f56902c;
            b bVar = (b) AbstractC4198b1.m46363a(this.f56903d);
            if (this.f56907i) {
                bVar.mo46158a(this.f56901b, jElapsedRealtime, j3, false);
                return;
            }
            int i4 = message.what;
            if (i4 == 1) {
                try {
                    bVar.mo46157a(this.f56901b, jElapsedRealtime, j3);
                    return;
                } catch (RuntimeException e3) {
                    AbstractC4791oc.m50446a("LoadTask", "Unexpected exception handling load completed", e3);
                    C4754nc.this.f56897c = new h(e3);
                    return;
                }
            }
            if (i4 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f56904f = iOException;
            int i5 = this.f56905g + 1;
            this.f56905g = i5;
            c cVarMo46150a = bVar.mo46150a(this.f56901b, jElapsedRealtime, j3, iOException, i5);
            if (cVarMo46150a.f56898a == 3) {
                C4754nc.this.f56897c = this.f56904f;
            } else if (cVarMo46150a.f56898a != 2) {
                if (cVarMo46150a.f56898a == 1) {
                    this.f56905g = 1;
                }
                m50248a(cVarMo46150a.f56899b != C16907C.TIME_UNSET ? cVarMo46150a.f56899b : m50246c());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z2;
            try {
                synchronized (this) {
                    z2 = this.f56907i;
                    this.f56906h = Thread.currentThread();
                }
                if (!z2) {
                    AbstractC4554ko.m49326a("load:" + this.f56901b.getClass().getSimpleName());
                    try {
                        this.f56901b.mo46183a();
                        AbstractC4554ko.m49325a();
                    } catch (Throwable th) {
                        AbstractC4554ko.m49325a();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f56906h = null;
                    Thread.interrupted();
                }
                if (this.f56908j) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e3) {
                if (this.f56908j) {
                    return;
                }
                obtainMessage(2, e3).sendToTarget();
            } catch (Error e4) {
                if (!this.f56908j) {
                    AbstractC4791oc.m50446a("LoadTask", "Unexpected error loading stream", e4);
                    obtainMessage(3, e4).sendToTarget();
                }
                throw e4;
            } catch (Exception e5) {
                if (this.f56908j) {
                    return;
                }
                AbstractC4791oc.m50446a("LoadTask", "Unexpected exception loading stream", e5);
                obtainMessage(2, new h(e5)).sendToTarget();
            } catch (OutOfMemoryError e6) {
                if (this.f56908j) {
                    return;
                }
                AbstractC4791oc.m50446a("LoadTask", "OutOfMemory error loading stream", e6);
                obtainMessage(2, new h(e6)).sendToTarget();
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.nc$e */
    /* JADX INFO: loaded from: classes7.dex */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo46183a();

        /* JADX INFO: renamed from: b */
        void mo46185b();
    }

    /* JADX INFO: renamed from: com.applovin.impl.nc$f */
    /* JADX INFO: loaded from: classes11.dex */
    public interface f {
        /* JADX INFO: renamed from: d */
        void mo46166d();
    }

    /* JADX INFO: renamed from: com.applovin.impl.nc$g */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class g implements Runnable {

        /* JADX INFO: renamed from: a */
        private final f f56910a;

        public g(f fVar) {
            this.f56910a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f56910a.mo46166d();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.nc$h */
    public static final class h extends IOException {
        public h(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    static {
        long j3 = C16907C.TIME_UNSET;
        f56891d = m50229a(false, C16907C.TIME_UNSET);
        f56892e = m50229a(true, C16907C.TIME_UNSET);
        f56893f = new c(2, j3);
        f56894g = new c(3, j3);
    }

    public C4754nc(String str) {
        this.f56895a = AbstractC5288xp.m53989e("ExoPlayer:Loader:" + str);
    }

    /* JADX INFO: renamed from: a */
    public static c m50229a(boolean z2, long j3) {
        return new c(z2 ? 1 : 0, j3);
    }

    /* JADX INFO: renamed from: a */
    public long m50234a(e eVar, b bVar, int i3) {
        Looper looper = (Looper) AbstractC4198b1.m46368b(Looper.myLooper());
        this.f56897c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, eVar, bVar, i3, jElapsedRealtime).m50248a(0L);
        return jElapsedRealtime;
    }

    /* JADX INFO: renamed from: a */
    public void m50235a() {
        ((d) AbstractC4198b1.m46368b(this.f56896b)).m50249a(false);
    }

    /* JADX INFO: renamed from: a */
    public void m50236a(int i3) throws IOException {
        IOException iOException = this.f56897c;
        if (iOException != null) {
            throw iOException;
        }
        d dVar = this.f56896b;
        if (dVar != null) {
            if (i3 == Integer.MIN_VALUE) {
                i3 = dVar.f56900a;
            }
            dVar.m50247a(i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m50237a(f fVar) {
        d dVar = this.f56896b;
        if (dVar != null) {
            dVar.m50249a(true);
        }
        if (fVar != null) {
            this.f56895a.execute(new g(fVar));
        }
        this.f56895a.shutdown();
    }

    /* JADX INFO: renamed from: b */
    public void m50238b() {
        this.f56897c = null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m50239c() {
        return this.f56897c != null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m50240d() {
        return this.f56896b != null;
    }
}
