package com.yandex.mobile.ads.impl;

import android.os.Handler;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yf */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC22830yf {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yf$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        @Nullable
        private final Handler f161411a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private final InterfaceC22830yf f161412b;

        public a(@Nullable Handler handler, @Nullable InterfaceC22830yf interfaceC22830yf) {
            this.f161411a = (Handler) C21988le.m138527a(handler);
            this.f161412b = interfaceC22830yf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m143186a(int i3, long j3, long j4) {
            InterfaceC22830yf interfaceC22830yf = this.f161412b;
            int i4 = u12.f159069a;
            interfaceC22830yf.mo143059a(i3, j3, j4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m143187a(long j3) {
            InterfaceC22830yf interfaceC22830yf = this.f161412b;
            int i3 = u12.f159069a;
            interfaceC22830yf.mo143060a(j3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m143189a(boolean z2) {
            InterfaceC22830yf interfaceC22830yf = this.f161412b;
            int i3 = u12.f159069a;
            interfaceC22830yf.onSkipSilenceEnabledChanged(z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m143190b(k80 k80Var, C21571ew c21571ew) {
            InterfaceC22830yf interfaceC22830yf = this.f161412b;
            int i3 = u12.f159069a;
            interfaceC22830yf.getClass();
            this.f161412b.mo143062a(k80Var, c21571ew);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m143192b(String str) {
            InterfaceC22830yf interfaceC22830yf = this.f161412b;
            int i3 = u12.f159069a;
            interfaceC22830yf.mo143067b(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m143193b(String str, long j3, long j4) {
            InterfaceC22830yf interfaceC22830yf = this.f161412b;
            int i3 = u12.f159069a;
            interfaceC22830yf.mo143068b(str, j3, j4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m143194c(C21297aw c21297aw) {
            synchronized (c21297aw) {
            }
            InterfaceC22830yf interfaceC22830yf = this.f161412b;
            int i3 = u12.f159069a;
            interfaceC22830yf.mo143061a(c21297aw);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m143196c(Exception exc) {
            InterfaceC22830yf interfaceC22830yf = this.f161412b;
            int i3 = u12.f159069a;
            interfaceC22830yf.mo143066b(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m143197d(C21297aw c21297aw) {
            InterfaceC22830yf interfaceC22830yf = this.f161412b;
            int i3 = u12.f159069a;
            interfaceC22830yf.mo143065b(c21297aw);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m143199d(Exception exc) {
            InterfaceC22830yf interfaceC22830yf = this.f161412b;
            int i3 = u12.f159069a;
            interfaceC22830yf.mo143063a(exc);
        }

        /* JADX INFO: renamed from: a */
        public final void m143206a(final C21297aw c21297aw) {
            synchronized (c21297aw) {
            }
            Handler handler = this.f161411a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ty2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f159030b.m143194c(c21297aw);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m143207a(final k80 k80Var, @Nullable final C21571ew c21571ew) {
            Handler handler = this.f161411a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ry2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f158139b.m143190b(k80Var, c21571ew);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m143208a(final Exception exc) {
            Handler handler = this.f161411a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.xy2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f161150b.m143196c(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m143209a(final String str) {
            Handler handler = this.f161411a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.py2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f157019b.m143192b(str);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m143210a(final String str, final long j3, final long j4) {
            Handler handler = this.f161411a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.sy2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f158525b.m143193b(str, j3, j4);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m143211b(final int i3, final long j3, final long j4) {
            Handler handler = this.f161411a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.qy2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f157509b.m143186a(i3, j3, j4);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m143212b(final long j3) {
            Handler handler = this.f161411a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.vy2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f160359b.m143187a(j3);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m143213b(final C21297aw c21297aw) {
            Handler handler = this.f161411a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.wy2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f160699b.m143197d(c21297aw);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m143214b(final Exception exc) {
            Handler handler = this.f161411a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.oy2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f156542b.m143199d(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m143215b(final boolean z2) {
            Handler handler = this.f161411a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.uy2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f159644b.m143189a(z2);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo143059a(int i3, long j3, long j4);

    /* JADX INFO: renamed from: a */
    void mo143060a(long j3);

    /* JADX INFO: renamed from: a */
    void mo143061a(C21297aw c21297aw);

    /* JADX INFO: renamed from: a */
    void mo143062a(k80 k80Var, @Nullable C21571ew c21571ew);

    /* JADX INFO: renamed from: a */
    void mo143063a(Exception exc);

    /* JADX INFO: renamed from: b */
    void mo143065b(C21297aw c21297aw);

    /* JADX INFO: renamed from: b */
    void mo143066b(Exception exc);

    /* JADX INFO: renamed from: b */
    void mo143067b(String str);

    /* JADX INFO: renamed from: b */
    void mo143068b(String str, long j3, long j4);

    void onSkipSilenceEnabledChanged(boolean z2);
}
