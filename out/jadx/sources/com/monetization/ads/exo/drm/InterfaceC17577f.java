package com.monetization.ads.exo.drm;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.yandex.mobile.ads.impl.ds0;
import com.yandex.mobile.ads.impl.u12;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.monetization.ads.exo.drm.f */
/* JADX INFO: loaded from: classes11.dex */
public interface InterfaceC17577f {

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.f$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f127448a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public final ds0.C21498b f127449b;

        /* JADX INFO: renamed from: c */
        private final CopyOnWriteArrayList<C28375a> f127450c;

        /* JADX INFO: renamed from: com.monetization.ads.exo.drm.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes5.dex */
        private static final class C28375a {

            /* JADX INFO: renamed from: a */
            public Handler f127451a;

            /* JADX INFO: renamed from: b */
            public InterfaceC17577f f127452b;

            public C28375a(Handler handler, InterfaceC17577f interfaceC17577f) {
                this.f127451a = handler;
                this.f127452b = interfaceC17577f;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        private a(CopyOnWriteArrayList<C28375a> copyOnWriteArrayList, int i3, @Nullable ds0.C21498b c21498b) {
            this.f127450c = copyOnWriteArrayList;
            this.f127448a = i3;
            this.f127449b = c21498b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m116178a(InterfaceC17577f interfaceC17577f) {
            interfaceC17577f.mo116175c(this.f127448a, this.f127449b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m116179a(InterfaceC17577f interfaceC17577f, int i3) {
            interfaceC17577f.getClass();
            interfaceC17577f.mo116172a(this.f127448a, this.f127449b, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m116180a(InterfaceC17577f interfaceC17577f, Exception exc) {
            interfaceC17577f.mo116173a(this.f127448a, this.f127449b, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m116182b(InterfaceC17577f interfaceC17577f) {
            interfaceC17577f.mo116176d(this.f127448a, this.f127449b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void m116184c(InterfaceC17577f interfaceC17577f) {
            interfaceC17577f.mo116171a(this.f127448a, this.f127449b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void m116186d(InterfaceC17577f interfaceC17577f) {
            interfaceC17577f.mo116174b(this.f127448a, this.f127449b);
        }

        @CheckResult
        /* JADX INFO: renamed from: a */
        public final a m116189a(int i3, @Nullable ds0.C21498b c21498b) {
            return new a(this.f127450c, i3, c21498b);
        }

        /* JADX INFO: renamed from: a */
        public final void m116190a() {
            for (C28375a c28375a : this.f127450c) {
                final InterfaceC17577f interfaceC17577f = c28375a.f127452b;
                u12.m141296a(c28375a.f127451a, new Runnable() { // from class: com.monetization.ads.exo.drm.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f127437b.m116178a(interfaceC17577f);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m116191a(final int i3) {
            for (C28375a c28375a : this.f127450c) {
                final InterfaceC17577f interfaceC17577f = c28375a.f127452b;
                u12.m141296a(c28375a.f127451a, new Runnable() { // from class: com.monetization.ads.exo.drm.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f127442b.m116179a(interfaceC17577f, i3);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m116192a(Handler handler, InterfaceC17577f interfaceC17577f) {
            interfaceC17577f.getClass();
            this.f127450c.add(new C28375a(handler, interfaceC17577f));
        }

        /* JADX INFO: renamed from: a */
        public final void m116193a(final Exception exc) {
            for (C28375a c28375a : this.f127450c) {
                final InterfaceC17577f interfaceC17577f = c28375a.f127452b;
                u12.m141296a(c28375a.f127451a, new Runnable() { // from class: com.monetization.ads.exo.drm.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f127453b.m116180a(interfaceC17577f, exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m116194b() {
            for (C28375a c28375a : this.f127450c) {
                final InterfaceC17577f interfaceC17577f = c28375a.f127452b;
                u12.m141296a(c28375a.f127451a, new Runnable() { // from class: com.monetization.ads.exo.drm.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f127446b.m116182b(interfaceC17577f);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m116195c() {
            for (C28375a c28375a : this.f127450c) {
                final InterfaceC17577f interfaceC17577f = c28375a.f127452b;
                u12.m141296a(c28375a.f127451a, new Runnable() { // from class: com.monetization.ads.exo.drm.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f127394b.m116184c(interfaceC17577f);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m116196d() {
            for (C28375a c28375a : this.f127450c) {
                final InterfaceC17577f interfaceC17577f = c28375a.f127452b;
                u12.m141296a(c28375a.f127451a, new Runnable() { // from class: com.monetization.ads.exo.drm.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f127458b.m116186d(interfaceC17577f);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m116197e(InterfaceC17577f interfaceC17577f) {
            for (C28375a c28375a : this.f127450c) {
                if (c28375a.f127452b == interfaceC17577f) {
                    this.f127450c.remove(c28375a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo116171a(int i3, @Nullable ds0.C21498b c21498b);

    /* JADX INFO: renamed from: a */
    void mo116172a(int i3, @Nullable ds0.C21498b c21498b, int i4);

    /* JADX INFO: renamed from: a */
    void mo116173a(int i3, @Nullable ds0.C21498b c21498b, Exception exc);

    /* JADX INFO: renamed from: b */
    void mo116174b(int i3, @Nullable ds0.C21498b c21498b);

    /* JADX INFO: renamed from: c */
    void mo116175c(int i3, @Nullable ds0.C21498b c21498b);

    /* JADX INFO: renamed from: d */
    void mo116176d(int i3, @Nullable ds0.C21498b c21498b);
}
