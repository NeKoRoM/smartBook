package com.yandex.metrica.impl.p356ob;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.h */
/* JADX INFO: loaded from: classes13.dex */
public class C20684h {

    /* JADX INFO: renamed from: f */
    private static final long f147498f = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: a */
    private final b f147499a;

    /* JADX INFO: renamed from: b */
    private final Handler f147500b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    private final Thread f147501c = new c();

    /* JADX INFO: renamed from: d */
    private final AtomicBoolean f147502d = new AtomicBoolean();

    /* JADX INFO: renamed from: e */
    private final Runnable f147503e = new a();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.h$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C20684h.this.f147502d.set(true);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.h$b */
    /* JADX INFO: loaded from: classes6.dex */
    public interface b {
        @WorkerThread
        /* JADX INFO: renamed from: a */
        void mo132208a();
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.h$c */
    private class c extends Thread {
        public c() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            boolean z2 = false;
            int i3 = 0;
            while (!isInterrupted()) {
                if (!z2) {
                    C20684h.this.f147502d.set(false);
                    C20684h.this.f147500b.post(C20684h.this.f147503e);
                    i3 = 0;
                }
                try {
                    Thread.sleep(C20684h.f147498f);
                    if (C20684h.this.f147502d.get()) {
                        z2 = false;
                    } else {
                        i3++;
                        if (i3 == 4 && !Debug.isDebuggerConnected()) {
                            C20684h.this.m132206b();
                        }
                        z2 = true;
                    }
                } catch (InterruptedException unused) {
                    return;
                }
            }
        }
    }

    public C20684h(b bVar) {
        this.f147499a = bVar;
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    public void m132206b() {
        this.f147499a.mo132208a();
    }

    /* JADX INFO: renamed from: c */
    public void m132207c() {
        try {
            this.f147501c.setName("CR-WatchDog");
        } catch (SecurityException unused) {
        }
        this.f147501c.start();
    }
}
