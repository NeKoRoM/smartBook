package com.applovin.impl;

import android.os.Handler;
import android.os.SystemClock;

/* JADX INFO: renamed from: com.applovin.impl.wq */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5252wq {

    /* JADX INFO: renamed from: com.applovin.impl.wq$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final Handler f60150a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC5252wq f60151b;

        public a(Handler handler, InterfaceC5252wq interfaceC5252wq) {
            this.f60150a = interfaceC5252wq != null ? (Handler) AbstractC4198b1.m46363a(handler) : null;
            this.f60151b = interfaceC5252wq;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m53606a(long j3, int i3) {
            ((InterfaceC5252wq) AbstractC5288xp.m53932a(this.f60151b)).mo46936a(j3, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m53608a(C5289xq c5289xq) {
            ((InterfaceC5252wq) AbstractC5288xp.m53932a(this.f60151b)).mo46942a(c5289xq);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m53609a(Exception exc) {
            ((InterfaceC5252wq) AbstractC5288xp.m53932a(this.f60151b)).mo46954b(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m53610a(Object obj, long j3) {
            ((InterfaceC5252wq) AbstractC5288xp.m53932a(this.f60151b)).mo46944a(obj, j3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m53611b(int i3, long j3) {
            ((InterfaceC5252wq) AbstractC5288xp.m53932a(this.f60151b)).mo46933a(i3, j3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m53612b(C4318e9 c4318e9, C4821p5 c4821p5) {
            ((InterfaceC5252wq) AbstractC5288xp.m53932a(this.f60151b)).mo46939a(c4318e9);
            ((InterfaceC5252wq) AbstractC5288xp.m53932a(this.f60151b)).mo46940a(c4318e9, c4821p5);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m53614b(String str) {
            ((InterfaceC5252wq) AbstractC5288xp.m53932a(this.f60151b)).mo46945a(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m53615b(String str, long j3, long j4) {
            ((InterfaceC5252wq) AbstractC5288xp.m53932a(this.f60151b)).mo46956b(str, j3, j4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void m53616c(C4609m5 c4609m5) {
            c4609m5.m49661a();
            ((InterfaceC5252wq) AbstractC5288xp.m53932a(this.f60151b)).mo46953b(c4609m5);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void m53618d(C4609m5 c4609m5) {
            ((InterfaceC5252wq) AbstractC5288xp.m53932a(this.f60151b)).mo46961d(c4609m5);
        }

        /* JADX INFO: renamed from: a */
        public void m53626a(final int i3, final long j3) {
            Handler handler = this.f60150a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.r80
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f57768b.m53611b(i3, j3);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public void m53627a(final C4318e9 c4318e9, final C4821p5 c4821p5) {
            Handler handler = this.f60150a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.q80
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f57528b.m53612b(c4318e9, c4821p5);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public void m53628a(final C4609m5 c4609m5) {
            c4609m5.m49661a();
            Handler handler = this.f60150a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.m80
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56276b.m53616c(c4609m5);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public void m53629a(final Object obj) {
            if (this.f60150a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f60150a.post(new Runnable() { // from class: com.applovin.impl.p80
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f57351b.m53610a(obj, jElapsedRealtime);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public void m53630a(final String str) {
            Handler handler = this.f60150a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.s80
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f57967b.m53614b(str);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public void m53631a(final String str, final long j3, final long j4) {
            Handler handler = this.f60150a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.n80
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56872b.m53615b(str, j3, j4);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public void m53632b(final long j3, final int i3) {
            Handler handler = this.f60150a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.t80
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f59187b.m53606a(j3, i3);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public void m53633b(final C4609m5 c4609m5) {
            Handler handler = this.f60150a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.u80
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f59442b.m53618d(c4609m5);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public void m53634b(final C5289xq c5289xq) {
            Handler handler = this.f60150a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.l80
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56046b.m53608a(c5289xq);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public void m53635b(final Exception exc) {
            Handler handler = this.f60150a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.o80
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f57101b.m53609a(exc);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo46933a(int i3, long j3);

    /* JADX INFO: renamed from: a */
    void mo46936a(long j3, int i3);

    /* JADX INFO: renamed from: a */
    void mo46939a(C4318e9 c4318e9);

    /* JADX INFO: renamed from: a */
    void mo46940a(C4318e9 c4318e9, C4821p5 c4821p5);

    /* JADX INFO: renamed from: a */
    void mo46942a(C5289xq c5289xq);

    /* JADX INFO: renamed from: a */
    void mo46944a(Object obj, long j3);

    /* JADX INFO: renamed from: a */
    void mo46945a(String str);

    /* JADX INFO: renamed from: b */
    void mo46953b(C4609m5 c4609m5);

    /* JADX INFO: renamed from: b */
    void mo46954b(Exception exc);

    /* JADX INFO: renamed from: b */
    void mo46956b(String str, long j3, long j4);

    /* JADX INFO: renamed from: d */
    void mo46961d(C4609m5 c4609m5);
}
