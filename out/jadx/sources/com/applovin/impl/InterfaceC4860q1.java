package com.applovin.impl;

import android.os.Handler;

/* JADX INFO: renamed from: com.applovin.impl.q1 */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC4860q1 {

    /* JADX INFO: renamed from: com.applovin.impl.q1$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final Handler f57484a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC4860q1 f57485b;

        public a(Handler handler, InterfaceC4860q1 interfaceC4860q1) {
            this.f57484a = interfaceC4860q1 != null ? (Handler) AbstractC4198b1.m46363a(handler) : null;
            this.f57485b = interfaceC4860q1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m50771a(int i3, long j3, long j4) {
            ((InterfaceC4860q1) AbstractC5288xp.m53932a(this.f57485b)).mo46949b(i3, j3, j4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m50772a(long j3) {
            ((InterfaceC4860q1) AbstractC5288xp.m53932a(this.f57485b)).mo46935a(j3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m50774a(boolean z2) {
            ((InterfaceC4860q1) AbstractC5288xp.m53932a(this.f57485b)).mo46947a(z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m50775b(C4318e9 c4318e9, C4821p5 c4821p5) {
            ((InterfaceC4860q1) AbstractC5288xp.m53932a(this.f57485b)).mo46951b(c4318e9);
            ((InterfaceC4860q1) AbstractC5288xp.m53932a(this.f57485b)).mo46952b(c4318e9, c4821p5);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m50777b(String str) {
            ((InterfaceC4860q1) AbstractC5288xp.m53932a(this.f57485b)).mo46955b(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m50778b(String str, long j3, long j4) {
            ((InterfaceC4860q1) AbstractC5288xp.m53932a(this.f57485b)).mo46946a(str, j3, j4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void m50779c(C4609m5 c4609m5) {
            c4609m5.m49661a();
            ((InterfaceC4860q1) AbstractC5288xp.m53932a(this.f57485b)).mo46958c(c4609m5);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void m50781c(Exception exc) {
            ((InterfaceC4860q1) AbstractC5288xp.m53932a(this.f57485b)).mo46959c(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void m50782d(C4609m5 c4609m5) {
            ((InterfaceC4860q1) AbstractC5288xp.m53932a(this.f57485b)).mo46941a(c4609m5);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void m50784d(Exception exc) {
            ((InterfaceC4860q1) AbstractC5288xp.m53932a(this.f57485b)).mo46943a(exc);
        }

        /* JADX INFO: renamed from: a */
        public void m50791a(final C4318e9 c4318e9, final C4821p5 c4821p5) {
            Handler handler = this.f57484a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.j10
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f55346b.m50775b(c4318e9, c4821p5);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public void m50792a(final C4609m5 c4609m5) {
            c4609m5.m49661a();
            Handler handler = this.f57484a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.k10
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f55670b.m50779c(c4609m5);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public void m50793a(final Exception exc) {
            Handler handler = this.f57484a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.l10
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f55953b.m50781c(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public void m50794a(final String str) {
            Handler handler = this.f57484a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.p10
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f57336b.m50777b(str);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public void m50795a(final String str, final long j3, final long j4) {
            Handler handler = this.f57484a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.m10
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56210b.m50778b(str, j3, j4);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public void m50796b(final int i3, final long j3, final long j4) {
            Handler handler = this.f57484a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.n10
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56842b.m50771a(i3, j3, j4);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public void m50797b(final long j3) {
            Handler handler = this.f57484a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.q10
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f57486b.m50772a(j3);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public void m50798b(final C4609m5 c4609m5) {
            Handler handler = this.f57484a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.i10
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f55060b.m50782d(c4609m5);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public void m50799b(final Exception exc) {
            Handler handler = this.f57484a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.o10
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f57060b.m50784d(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public void m50800b(final boolean z2) {
            Handler handler = this.f57484a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.applovin.impl.h10
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54835b.m50774a(z2);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo46935a(long j3);

    /* JADX INFO: renamed from: a */
    void mo46941a(C4609m5 c4609m5);

    /* JADX INFO: renamed from: a */
    void mo46943a(Exception exc);

    /* JADX INFO: renamed from: a */
    void mo46946a(String str, long j3, long j4);

    /* JADX INFO: renamed from: a */
    void mo46947a(boolean z2);

    /* JADX INFO: renamed from: b */
    void mo46949b(int i3, long j3, long j4);

    /* JADX INFO: renamed from: b */
    void mo46951b(C4318e9 c4318e9);

    /* JADX INFO: renamed from: b */
    void mo46952b(C4318e9 c4318e9, C4821p5 c4821p5);

    /* JADX INFO: renamed from: b */
    void mo46955b(String str);

    /* JADX INFO: renamed from: c */
    void mo46958c(C4609m5 c4609m5);

    /* JADX INFO: renamed from: c */
    void mo46959c(Exception exc);
}
