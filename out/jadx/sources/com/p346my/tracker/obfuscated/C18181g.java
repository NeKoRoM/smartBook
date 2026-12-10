package com.p346my.tracker.obfuscated;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.audio.ExecutorC2760x0;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.g */
/* JADX INFO: loaded from: classes11.dex */
public class C18181g {

    /* JADX INFO: renamed from: a */
    public static final Handler f129834a;

    /* JADX INFO: renamed from: b */
    public static final Executor f129835b;

    /* JADX INFO: renamed from: c */
    public static final Executor f129836c;

    /* JADX INFO: renamed from: d */
    private static final Executor f129837d;

    /* JADX INFO: renamed from: e */
    private static final a f129838e;

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.g$a */
    static final class a {

        /* JADX INFO: renamed from: a */
        private final ArrayDeque<RunnableC28376a> f129839a = new ArrayDeque<>();

        /* JADX INFO: renamed from: com.my.tracker.obfuscated.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes5.dex */
        static final class RunnableC28376a implements Runnable {

            /* JADX INFO: renamed from: a */
            final a f129840a;

            /* JADX INFO: renamed from: b */
            volatile Runnable f129841b;

            RunnableC28376a(a aVar) {
                this.f129840a = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar;
                try {
                    Runnable runnable = this.f129841b;
                    if (runnable != null) {
                        runnable.run();
                    }
                    aVar = this.f129840a;
                    if (aVar == null) {
                        return;
                    }
                } catch (Throwable th) {
                    try {
                        C18276z0.m119119b("RunnableThrowableDecorator: exception has been caught", th);
                        aVar = this.f129840a;
                        if (aVar == null) {
                            return;
                        }
                    } catch (Throwable th2) {
                        a aVar2 = this.f129840a;
                        if (aVar2 != null) {
                            aVar2.m118573a(this);
                        }
                        throw th2;
                    }
                }
                aVar.m118573a(this);
            }
        }

        a() {
            for (int i3 = 0; i3 < 64; i3++) {
                this.f129839a.add(new RunnableC28376a(this));
            }
        }

        /* JADX INFO: renamed from: a */
        public Runnable m118572a(Runnable runnable) {
            RunnableC28376a runnableC28376aPollFirst;
            synchronized (this) {
                runnableC28376aPollFirst = this.f129839a.pollFirst();
            }
            if (runnableC28376aPollFirst == null) {
                runnableC28376aPollFirst = new RunnableC28376a(null);
            }
            runnableC28376aPollFirst.f129841b = runnable;
            return runnableC28376aPollFirst;
        }

        /* JADX INFO: renamed from: a */
        void m118573a(RunnableC28376a runnableC28376a) {
            synchronized (this) {
                runnableC28376a.f129841b = null;
                this.f129839a.add(runnableC28376a);
            }
        }
    }

    static {
        Handler handler = new Handler(Looper.getMainLooper());
        f129834a = handler;
        f129835b = Executors.newSingleThreadExecutor();
        f129836c = Executors.newSingleThreadExecutor();
        f129837d = new ExecutorC2760x0(handler);
        f129838e = new a();
    }

    /* JADX INFO: renamed from: a */
    public static void m118569a(Runnable runnable) {
        f129835b.execute(f129838e.m118572a(runnable));
    }

    /* JADX INFO: renamed from: b */
    public static void m118570b(Runnable runnable) {
        f129836c.execute(f129838e.m118572a(runnable));
    }

    /* JADX INFO: renamed from: c */
    public static void m118571c(Runnable runnable) {
        Runnable runnableM118572a = f129838e.m118572a(runnable);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnableM118572a.run();
        } else {
            f129837d.execute(runnableM118572a);
        }
    }
}
