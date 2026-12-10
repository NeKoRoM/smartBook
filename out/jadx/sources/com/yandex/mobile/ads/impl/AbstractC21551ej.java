package com.yandex.mobile.ads.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ej */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC21551ej {

    /* JADX INFO: renamed from: a */
    protected final a f151959a;

    /* JADX INFO: renamed from: b */
    protected final f f151960b;

    /* JADX INFO: renamed from: c */
    @Nullable
    protected c f151961c;

    /* JADX INFO: renamed from: d */
    private final int f151962d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ej$a */
    public static class a implements lq1 {

        /* JADX INFO: renamed from: a */
        private final d f151963a;

        /* JADX INFO: renamed from: b */
        private final long f151964b;

        /* JADX INFO: renamed from: c */
        private final long f151965c = 0;

        /* JADX INFO: renamed from: d */
        private final long f151966d;

        /* JADX INFO: renamed from: e */
        private final long f151967e;

        /* JADX INFO: renamed from: f */
        private final long f151968f;

        /* JADX INFO: renamed from: g */
        private final long f151969g;

        public a(d dVar, long j3, long j4, long j5, long j6, long j7) {
            this.f151963a = dVar;
            this.f151964b = j3;
            this.f151966d = j4;
            this.f151967e = j5;
            this.f151968f = j6;
            this.f151969g = j7;
        }

        @Override // com.yandex.mobile.ads.impl.lq1
        /* JADX INFO: renamed from: b */
        public final lq1.C22016a mo133863b(long j3) {
            nq1 nq1Var = new nq1(j3, c.m135807a(this.f151963a.mo135806a(j3), this.f151965c, this.f151966d, this.f151967e, this.f151968f, this.f151969g));
            return new lq1.C22016a(nq1Var, nq1Var);
        }

        @Override // com.yandex.mobile.ads.impl.lq1
        /* JADX INFO: renamed from: b */
        public final boolean mo133864b() {
            return true;
        }

        @Override // com.yandex.mobile.ads.impl.lq1
        /* JADX INFO: renamed from: c */
        public final long mo133865c() {
            return this.f151964b;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ej$b */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class b implements d {
        @Override // com.yandex.mobile.ads.impl.AbstractC21551ej.d
        /* JADX INFO: renamed from: a */
        public final long mo135806a(long j3) {
            return j3;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ej$c */
    protected static class c {

        /* JADX INFO: renamed from: a */
        private final long f151970a;

        /* JADX INFO: renamed from: b */
        private final long f151971b;

        /* JADX INFO: renamed from: c */
        private final long f151972c;

        /* JADX INFO: renamed from: d */
        private long f151973d;

        /* JADX INFO: renamed from: e */
        private long f151974e;

        /* JADX INFO: renamed from: f */
        private long f151975f;

        /* JADX INFO: renamed from: g */
        private long f151976g;

        /* JADX INFO: renamed from: h */
        private long f151977h;

        protected c(long j3, long j4, long j5, long j6, long j7, long j8, long j9) {
            this.f151970a = j3;
            this.f151971b = j4;
            this.f151973d = j5;
            this.f151974e = j6;
            this.f151975f = j7;
            this.f151976g = j8;
            this.f151972c = j9;
            this.f151977h = m135807a(j4, j5, j6, j7, j8, j9);
        }

        /* JADX INFO: renamed from: a */
        protected static long m135807a(long j3, long j4, long j5, long j6, long j7, long j8) {
            if (j6 + 1 >= j7 || j4 + 1 >= j5) {
                return j6;
            }
            long j9 = (long) ((j3 - j4) * ((j7 - j6) / (j5 - j4)));
            long j10 = j9 / 20;
            int i3 = u12.f159069a;
            return Math.max(j6, Math.min(((j9 + j6) - j8) - j10, j7 - 1));
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ej$d */
    /* JADX INFO: loaded from: classes13.dex */
    protected interface d {
        /* JADX INFO: renamed from: a */
        long mo135806a(long j3);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ej$e */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class e {

        /* JADX INFO: renamed from: d */
        public static final e f151978d = new e(-3, C16907C.TIME_UNSET, -1);

        /* JADX INFO: renamed from: a */
        private final int f151979a;

        /* JADX INFO: renamed from: b */
        private final long f151980b;

        /* JADX INFO: renamed from: c */
        private final long f151981c;

        private e(int i3, long j3, long j4) {
            this.f151979a = i3;
            this.f151980b = j3;
            this.f151981c = j4;
        }

        /* JADX INFO: renamed from: a */
        public static e m135822a(long j3) {
            return new e(0, C16907C.TIME_UNSET, j3);
        }

        /* JADX INFO: renamed from: a */
        public static e m135823a(long j3, long j4) {
            return new e(-1, j3, j4);
        }

        /* JADX INFO: renamed from: b */
        public static e m135825b(long j3, long j4) {
            return new e(-2, j3, j4);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ej$f */
    protected interface f {
        /* JADX INFO: renamed from: a */
        e mo135190a(C21435cx c21435cx, long j3) throws IOException;

        /* JADX INFO: renamed from: a */
        void mo135191a();
    }

    protected AbstractC21551ej(d dVar, f fVar, long j3, long j4, long j5, long j6, long j7, int i3) {
        this.f151960b = fVar;
        this.f151962d = i3;
        this.f151959a = new a(dVar, j3, j4, j5, j6, j7);
    }

    /* JADX INFO: renamed from: a */
    public final int m135796a(C21435cx c21435cx, od1 od1Var) throws IOException {
        while (true) {
            c cVar = this.f151961c;
            if (cVar == null) {
                throw new IllegalStateException();
            }
            long j3 = cVar.f151975f;
            long j4 = cVar.f151976g;
            long j5 = cVar.f151977h;
            if (j4 - j3 <= this.f151962d) {
                this.f151961c = null;
                this.f151960b.mo135191a();
                if (j3 == c21435cx.mo135097a()) {
                    return 0;
                }
                od1Var.f156251a = j3;
                return 1;
            }
            long jMo135097a = j5 - c21435cx.mo135097a();
            if (jMo135097a < 0 || jMo135097a > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                if (j5 == c21435cx.mo135097a()) {
                    return 0;
                }
                od1Var.f156251a = j5;
                return 1;
            }
            c21435cx.mo135098a((int) jMo135097a);
            c21435cx.mo135108c();
            e eVarMo135190a = this.f151960b.mo135190a(c21435cx, cVar.f151971b);
            int i3 = eVarMo135190a.f151979a;
            if (i3 == -3) {
                this.f151961c = null;
                this.f151960b.mo135191a();
                if (j5 == c21435cx.mo135097a()) {
                    return 0;
                }
                od1Var.f156251a = j5;
                return 1;
            }
            if (i3 == -2) {
                long j6 = eVarMo135190a.f151980b;
                long j7 = eVarMo135190a.f151981c;
                cVar.f151973d = j6;
                cVar.f151975f = j7;
                cVar.f151977h = c.m135807a(cVar.f151971b, j6, cVar.f151974e, j7, cVar.f151976g, cVar.f151972c);
            } else {
                if (i3 != -1) {
                    if (i3 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    long jMo135097a2 = eVarMo135190a.f151981c - c21435cx.mo135097a();
                    if (jMo135097a2 >= 0 && jMo135097a2 <= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        c21435cx.mo135098a((int) jMo135097a2);
                    }
                    this.f151961c = null;
                    this.f151960b.mo135191a();
                    long j8 = eVarMo135190a.f151981c;
                    if (j8 == c21435cx.mo135097a()) {
                        return 0;
                    }
                    od1Var.f156251a = j8;
                    return 1;
                }
                long j9 = eVarMo135190a.f151980b;
                long j10 = eVarMo135190a.f151981c;
                cVar.f151974e = j9;
                cVar.f151976g = j10;
                cVar.f151977h = c.m135807a(cVar.f151971b, cVar.f151973d, j9, cVar.f151975f, j10, cVar.f151972c);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m135797a() {
        return this.f151959a;
    }

    /* JADX INFO: renamed from: a */
    public final void m135798a(long j3) {
        c cVar = this.f151961c;
        if (cVar == null || cVar.f151970a != j3) {
            long jMo135806a = this.f151959a.f151963a.mo135806a(j3);
            a aVar = this.f151959a;
            this.f151961c = new c(j3, jMo135806a, aVar.f151965c, aVar.f151966d, aVar.f151967e, aVar.f151968f, aVar.f151969g);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m135799b() {
        return this.f151961c != null;
    }
}
