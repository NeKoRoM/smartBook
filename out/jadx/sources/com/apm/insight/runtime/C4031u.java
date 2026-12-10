package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.apm.insight.C3915c;
import com.apm.insight.C3944i;
import com.apm.insight.p022b.C3909g;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: com.apm.insight.runtime.u */
/* JADX INFO: loaded from: classes8.dex */
public class C4031u {

    /* JADX INFO: renamed from: a */
    static final b<d, Runnable> f52440a = new b<d, Runnable>() { // from class: com.apm.insight.runtime.u.1
    };

    /* JADX INFO: renamed from: b */
    static final b<Message, Runnable> f52441b = new b<Message, Runnable>() { // from class: com.apm.insight.runtime.u.2
    };

    /* JADX INFO: renamed from: c */
    private final HandlerThread f52442c;

    /* JADX INFO: renamed from: f */
    private volatile Handler f52445f;

    /* JADX INFO: renamed from: d */
    private final Queue<d> f52443d = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: e */
    private final Queue<Message> f52444e = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: g */
    private final Object f52446g = new Object();

    /* JADX INFO: renamed from: com.apm.insight.runtime.u$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a implements Runnable {
        a() {
        }

        /* JADX INFO: renamed from: a */
        void m45471a() {
            while (!C4031u.this.f52443d.isEmpty()) {
                d dVar = (d) C4031u.this.f52443d.poll();
                if (C4031u.this.f52445f != null) {
                    try {
                        C4031u.this.f52445f.sendMessageAtTime(dVar.f52451a, dVar.f52452b);
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m45472b() {
            while (!C4031u.this.f52444e.isEmpty()) {
                if (C4031u.this.f52445f != null) {
                    try {
                        C4031u.this.f52445f.sendMessageAtFrontOfQueue((Message) C4031u.this.f52444e.poll());
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            m45472b();
            m45471a();
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.runtime.u$b */
    /* JADX INFO: loaded from: classes11.dex */
    public interface b<A, B> {
    }

    /* JADX INFO: renamed from: com.apm.insight.runtime.u$c */
    /* JADX INFO: loaded from: classes.dex */
    class c extends HandlerThread {

        /* JADX INFO: renamed from: a */
        volatile int f52448a;

        /* JADX INFO: renamed from: b */
        volatile boolean f52449b;

        c(String str) {
            super(str);
            this.f52448a = 0;
            this.f52449b = false;
        }

        /* JADX INFO: Infinite loop detected, blocks: 19, insns: 0 */
        @Override // android.os.HandlerThread
        protected void onLooperPrepared() {
            super.onLooperPrepared();
            synchronized (C4031u.this.f52446g) {
                try {
                    C4031u.this.f52445f = new Handler();
                } catch (Throwable th) {
                    throw th;
                }
            }
            C4031u.this.f52445f.post(C4031u.this.new a());
            while (true) {
                try {
                    Looper.loop();
                } catch (Throwable th2) {
                    try {
                        C3909g.m44477a(C3944i.m44756g()).m44479a().m44452c();
                        if (this.f52448a < 5) {
                            C3915c.m44529a().m44537a("NPTH_CATCH", th2);
                        } else if (!this.f52449b) {
                            this.f52449b = true;
                            C3915c.m44529a().m44537a("NPTH_ERR_MAX", new RuntimeException());
                        }
                        this.f52448a++;
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.runtime.u$d */
    static class d {

        /* JADX INFO: renamed from: a */
        Message f52451a;

        /* JADX INFO: renamed from: b */
        long f52452b;

        d(Message message, long j3) {
            this.f52451a = message;
            this.f52452b = j3;
        }
    }

    public C4031u(String str) {
        this.f52442c = new c(str);
    }

    /* JADX INFO: renamed from: b */
    private Message m45461b(Runnable runnable) {
        return Message.obtain(this.f52445f, runnable);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Handler m45464a() {
        return this.f52445f;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m45465a(Message message, long j3) {
        if (j3 < 0) {
            j3 = 0;
        }
        return m45469b(message, SystemClock.uptimeMillis() + j3);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m45466a(Runnable runnable) {
        return m45465a(m45461b(runnable), 0L);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m45467a(Runnable runnable, long j3) {
        return m45465a(m45461b(runnable), j3);
    }

    /* JADX INFO: renamed from: b */
    public void m45468b() {
        this.f52442c.start();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m45469b(Message message, long j3) {
        if (this.f52445f == null) {
            synchronized (this.f52446g) {
                try {
                    if (this.f52445f == null) {
                        this.f52443d.add(new d(message, j3));
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        try {
            return this.f52445f.sendMessageAtTime(message, j3);
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: c */
    public HandlerThread m45470c() {
        return this.f52442c;
    }
}
