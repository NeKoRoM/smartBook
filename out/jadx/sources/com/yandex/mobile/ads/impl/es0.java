package com.yandex.mobile.ads.impl;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes14.dex */
public interface es0 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.es0$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static class C21567a {

        /* JADX INFO: renamed from: a */
        public final int f152118a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public final ds0.C21498b f152119b;

        /* JADX INFO: renamed from: c */
        private final CopyOnWriteArrayList<a> f152120c;

        /* JADX INFO: renamed from: d */
        private final long f152121d;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.es0$a$a */
        private static final class a {

            /* JADX INFO: renamed from: a */
            public Handler f152122a;

            /* JADX INFO: renamed from: b */
            public es0 f152123b;

            public a(Handler handler, es0 es0Var) {
                this.f152122a = handler;
                this.f152123b = es0Var;
            }
        }

        public C21567a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        private C21567a(CopyOnWriteArrayList copyOnWriteArrayList, int i3, @Nullable ds0.C21498b c21498b) {
            this.f152120c = copyOnWriteArrayList;
            this.f152118a = i3;
            this.f152119b = c21498b;
            this.f152121d = 0L;
        }

        /* JADX INFO: renamed from: a */
        private long m135959a(long j3) {
            long jM141309b = u12.m141309b(j3);
            return jM141309b == C16907C.TIME_UNSET ? C16907C.TIME_UNSET : this.f152121d + jM141309b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m135961a(es0 es0Var, on0 on0Var, tr0 tr0Var) {
            es0Var.mo135954a(this.f152118a, this.f152119b, on0Var, tr0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m135962a(es0 es0Var, on0 on0Var, tr0 tr0Var, IOException iOException, boolean z2) {
            es0Var.mo135955a(this.f152118a, this.f152119b, on0Var, tr0Var, iOException, z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m135963a(es0 es0Var, tr0 tr0Var) {
            es0Var.mo135956a(this.f152118a, this.f152119b, tr0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m135965b(es0 es0Var, on0 on0Var, tr0 tr0Var) {
            es0Var.mo135957b(this.f152118a, this.f152119b, on0Var, tr0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void m135967c(es0 es0Var, on0 on0Var, tr0 tr0Var) {
            es0Var.mo135958c(this.f152118a, this.f152119b, on0Var, tr0Var);
        }

        @CheckResult
        /* JADX INFO: renamed from: a */
        public final C21567a m135970a(int i3, @Nullable ds0.C21498b c21498b) {
            return new C21567a(this.f152120c, i3, c21498b);
        }

        /* JADX INFO: renamed from: a */
        public final void m135971a(int i3, @Nullable k80 k80Var, long j3) {
            m135979a(new tr0(1, i3, k80Var, 0, null, m135959a(j3), C16907C.TIME_UNSET));
        }

        /* JADX INFO: renamed from: a */
        public final void m135972a(Handler handler, es0 es0Var) {
            es0Var.getClass();
            this.f152120c.add(new a(handler, es0Var));
        }

        /* JADX INFO: renamed from: a */
        public final void m135973a(es0 es0Var) {
            for (a aVar : this.f152120c) {
                if (aVar.f152123b == es0Var) {
                    this.f152120c.remove(aVar);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m135974a(on0 on0Var, int i3, @Nullable k80 k80Var, long j3, long j4, IOException iOException, boolean z2) {
            m135978a(on0Var, new tr0(i3, -1, k80Var, 0, null, m135959a(j3), m135959a(j4)), iOException, z2);
        }

        /* JADX INFO: renamed from: a */
        public final void m135975a(on0 on0Var, long j3, long j4) {
            m135977a(on0Var, new tr0(1, -1, null, 0, null, m135959a(j3), m135959a(j4)));
        }

        /* JADX INFO: renamed from: a */
        public final void m135976a(on0 on0Var, @Nullable k80 k80Var, long j3, long j4) {
            m135981b(on0Var, new tr0(1, -1, k80Var, 0, null, m135959a(j3), m135959a(j4)));
        }

        /* JADX INFO: renamed from: a */
        public final void m135977a(final on0 on0Var, final tr0 tr0Var) {
            for (a aVar : this.f152120c) {
                final es0 es0Var = aVar.f152123b;
                u12.m141296a(aVar.f152122a, new Runnable() { // from class: com.yandex.mobile.ads.impl.ak2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f149979b.m135961a(es0Var, on0Var, tr0Var);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m135978a(final on0 on0Var, final tr0 tr0Var, final IOException iOException, final boolean z2) {
            for (a aVar : this.f152120c) {
                final es0 es0Var = aVar.f152123b;
                u12.m141296a(aVar.f152122a, new Runnable() { // from class: com.yandex.mobile.ads.impl.zj2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f161935b.m135962a(es0Var, on0Var, tr0Var, iOException, z2);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m135979a(final tr0 tr0Var) {
            for (a aVar : this.f152120c) {
                final es0 es0Var = aVar.f152123b;
                u12.m141296a(aVar.f152122a, new Runnable() { // from class: com.yandex.mobile.ads.impl.yj2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f161451b.m135963a(es0Var, tr0Var);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m135980b(on0 on0Var, @Nullable k80 k80Var, long j3, long j4) {
            m135982c(on0Var, new tr0(1, -1, k80Var, 0, null, m135959a(j3), m135959a(j4)));
        }

        /* JADX INFO: renamed from: b */
        public final void m135981b(final on0 on0Var, final tr0 tr0Var) {
            for (a aVar : this.f152120c) {
                final es0 es0Var = aVar.f152123b;
                u12.m141296a(aVar.f152122a, new Runnable() { // from class: com.yandex.mobile.ads.impl.bk2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f150465b.m135965b(es0Var, on0Var, tr0Var);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m135982c(final on0 on0Var, final tr0 tr0Var) {
            for (a aVar : this.f152120c) {
                final es0 es0Var = aVar.f152123b;
                u12.m141296a(aVar.f152122a, new Runnable() { // from class: com.yandex.mobile.ads.impl.xj2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f160970b.m135967c(es0Var, on0Var, tr0Var);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo135954a(int i3, @Nullable ds0.C21498b c21498b, on0 on0Var, tr0 tr0Var);

    /* JADX INFO: renamed from: a */
    void mo135955a(int i3, @Nullable ds0.C21498b c21498b, on0 on0Var, tr0 tr0Var, IOException iOException, boolean z2);

    /* JADX INFO: renamed from: a */
    void mo135956a(int i3, @Nullable ds0.C21498b c21498b, tr0 tr0Var);

    /* JADX INFO: renamed from: b */
    void mo135957b(int i3, @Nullable ds0.C21498b c21498b, on0 on0Var, tr0 tr0Var);

    /* JADX INFO: renamed from: c */
    void mo135958c(int i3, @Nullable ds0.C21498b c21498b, on0 on0Var, tr0 tr0Var);
}
