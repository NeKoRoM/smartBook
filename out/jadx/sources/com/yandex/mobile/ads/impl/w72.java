package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public interface w72 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.w72$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C22676a {

        /* JADX INFO: renamed from: a */
        @Nullable
        private final Handler f160447a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private final w72 f160448b;

        public C22676a(@Nullable Handler handler, @Nullable w72 w72Var) {
            this.f160447a = (Handler) C21988le.m138527a(handler);
            this.f160448b = w72Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m142320a(long j3, int i3) {
            w72 w72Var = this.f160448b;
            int i4 = u12.f159069a;
            w72Var.mo142310a(i3, j3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m142321a(d82 d82Var) {
            w72 w72Var = this.f160448b;
            int i3 = u12.f159069a;
            w72Var.mo142311a(d82Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m142323a(Exception exc) {
            w72 w72Var = this.f160448b;
            int i3 = u12.f159069a;
            w72Var.mo142318c(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m142324a(Object obj, long j3) {
            w72 w72Var = this.f160448b;
            int i3 = u12.f159069a;
            w72Var.mo142312a(obj, j3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m142325b(int i3, long j3) {
            w72 w72Var = this.f160448b;
            int i4 = u12.f159069a;
            w72Var.mo142315b(i3, j3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m142326b(k80 k80Var, C21571ew c21571ew) {
            w72 w72Var = this.f160448b;
            int i3 = u12.f159069a;
            w72Var.getClass();
            this.f160448b.mo142316b(k80Var, c21571ew);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m142328b(String str) {
            w72 w72Var = this.f160448b;
            int i3 = u12.f159069a;
            w72Var.mo142313a(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m142329b(String str, long j3, long j4) {
            w72 w72Var = this.f160448b;
            int i3 = u12.f159069a;
            w72Var.mo142314a(str, j3, j4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m142330c(C21297aw c21297aw) {
            synchronized (c21297aw) {
            }
            w72 w72Var = this.f160448b;
            int i3 = u12.f159069a;
            w72Var.mo142317c(c21297aw);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m142332d(C21297aw c21297aw) {
            w72 w72Var = this.f160448b;
            int i3 = u12.f159069a;
            w72Var.mo142319d(c21297aw);
        }

        /* JADX INFO: renamed from: a */
        public final void m142340a(final int i3, final long j3) {
            Handler handler = this.f160447a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.zv2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f162037b.m142325b(i3, j3);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m142341a(final Surface surface) {
            if (this.f160447a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f160447a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.bw2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f150669b.m142324a(surface, jElapsedRealtime);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m142342a(final C21297aw c21297aw) {
            synchronized (c21297aw) {
            }
            Handler handler = this.f160447a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ew2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f152162b.m142330c(c21297aw);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m142343a(final k80 k80Var, @Nullable final C21571ew c21571ew) {
            Handler handler = this.f160447a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.cw2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f151169b.m142326b(k80Var, c21571ew);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m142344a(final String str) {
            Handler handler = this.f160447a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.dw2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f151696b.m142328b(str);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m142345a(final String str, final long j3, final long j4) {
            Handler handler = this.f160447a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.yv2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f161580b.m142329b(str, j3, j4);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m142346b(final C21297aw c21297aw) {
            Handler handler = this.f160447a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.hw2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f153337b.m142332d(c21297aw);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m142347b(final d82 d82Var) {
            Handler handler = this.f160447a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.aw2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f150105b.m142321a(d82Var);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m142348b(final Exception exc) {
            Handler handler = this.f160447a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.fw2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f152557b.m142323a(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m142349c(final int i3, final long j3) {
            Handler handler = this.f160447a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.gw2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f153016b.m142320a(j3, i3);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo142310a(int i3, long j3);

    /* JADX INFO: renamed from: a */
    void mo142311a(d82 d82Var);

    /* JADX INFO: renamed from: a */
    void mo142312a(Object obj, long j3);

    /* JADX INFO: renamed from: a */
    void mo142313a(String str);

    /* JADX INFO: renamed from: a */
    void mo142314a(String str, long j3, long j4);

    /* JADX INFO: renamed from: b */
    void mo142315b(int i3, long j3);

    /* JADX INFO: renamed from: b */
    void mo142316b(k80 k80Var, @Nullable C21571ew c21571ew);

    /* JADX INFO: renamed from: c */
    void mo142317c(C21297aw c21297aw);

    /* JADX INFO: renamed from: c */
    void mo142318c(Exception exc);

    /* JADX INFO: renamed from: d */
    void mo142319d(C21297aw c21297aw);
}
