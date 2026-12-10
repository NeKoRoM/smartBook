package androidx.media3.exoplayer.video;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class FixedFrameRateEstimator {

    /* JADX INFO: renamed from: c */
    private boolean f43680c;

    /* JADX INFO: renamed from: d */
    private boolean f43681d;

    /* JADX INFO: renamed from: f */
    private int f43683f;

    /* JADX INFO: renamed from: a */
    private Matcher f43678a = new Matcher();

    /* JADX INFO: renamed from: b */
    private Matcher f43679b = new Matcher();

    /* JADX INFO: renamed from: e */
    private long f43682e = C16907C.TIME_UNSET;

    /* JADX INFO: loaded from: classes11.dex */
    private static final class Matcher {

        /* JADX INFO: renamed from: a */
        private long f43684a;

        /* JADX INFO: renamed from: b */
        private long f43685b;

        /* JADX INFO: renamed from: c */
        private long f43686c;

        /* JADX INFO: renamed from: d */
        private long f43687d;

        /* JADX INFO: renamed from: e */
        private long f43688e;

        /* JADX INFO: renamed from: f */
        private long f43689f;

        /* JADX INFO: renamed from: g */
        private final boolean[] f43690g = new boolean[15];

        /* JADX INFO: renamed from: h */
        private int f43691h;

        /* JADX INFO: renamed from: c */
        private static int m36954c(long j3) {
            return (int) (j3 % 15);
        }

        /* JADX INFO: renamed from: a */
        public long m36955a() {
            long j3 = this.f43688e;
            if (j3 == 0) {
                return 0L;
            }
            return this.f43689f / j3;
        }

        /* JADX INFO: renamed from: b */
        public long m36956b() {
            return this.f43689f;
        }

        /* JADX INFO: renamed from: d */
        public boolean m36957d() {
            long j3 = this.f43687d;
            if (j3 == 0) {
                return false;
            }
            return this.f43690g[m36954c(j3 - 1)];
        }

        /* JADX INFO: renamed from: e */
        public boolean m36958e() {
            return this.f43687d > 15 && this.f43691h == 0;
        }

        /* JADX INFO: renamed from: f */
        public void m36959f(long j3) {
            long j4 = this.f43687d;
            if (j4 == 0) {
                this.f43684a = j3;
            } else if (j4 == 1) {
                long j5 = j3 - this.f43684a;
                this.f43685b = j5;
                this.f43689f = j5;
                this.f43688e = 1L;
            } else {
                long j6 = j3 - this.f43686c;
                int iM36954c = m36954c(j4);
                if (Math.abs(j6 - this.f43685b) <= 1000000) {
                    this.f43688e++;
                    this.f43689f += j6;
                    boolean[] zArr = this.f43690g;
                    if (zArr[iM36954c]) {
                        zArr[iM36954c] = false;
                        this.f43691h--;
                    }
                } else {
                    boolean[] zArr2 = this.f43690g;
                    if (!zArr2[iM36954c]) {
                        zArr2[iM36954c] = true;
                        this.f43691h++;
                    }
                }
            }
            this.f43687d++;
            this.f43686c = j3;
        }

        /* JADX INFO: renamed from: g */
        public void m36960g() {
            this.f43687d = 0L;
            this.f43688e = 0L;
            this.f43689f = 0L;
            this.f43691h = 0;
            Arrays.fill(this.f43690g, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public long m36947a() {
        return m36951e() ? this.f43678a.m36955a() : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: b */
    public float m36948b() {
        if (m36951e()) {
            return (float) (1.0E9d / this.f43678a.m36955a());
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: c */
    public int m36949c() {
        return this.f43683f;
    }

    /* JADX INFO: renamed from: d */
    public long m36950d() {
        return m36951e() ? this.f43678a.m36956b() : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: e */
    public boolean m36951e() {
        return this.f43678a.m36958e();
    }

    /* JADX INFO: renamed from: f */
    public void m36952f(long j3) {
        this.f43678a.m36959f(j3);
        if (this.f43678a.m36958e() && !this.f43681d) {
            this.f43680c = false;
        } else if (this.f43682e != C16907C.TIME_UNSET) {
            if (!this.f43680c || this.f43679b.m36957d()) {
                this.f43679b.m36960g();
                this.f43679b.m36959f(this.f43682e);
            }
            this.f43680c = true;
            this.f43679b.m36959f(j3);
        }
        if (this.f43680c && this.f43679b.m36958e()) {
            Matcher matcher = this.f43678a;
            this.f43678a = this.f43679b;
            this.f43679b = matcher;
            this.f43680c = false;
            this.f43681d = false;
        }
        this.f43682e = j3;
        this.f43683f = this.f43678a.m36958e() ? 0 : this.f43683f + 1;
    }

    /* JADX INFO: renamed from: g */
    public void m36953g() {
        this.f43678a.m36960g();
        this.f43679b.m36960g();
        this.f43680c = false;
        this.f43682e = C16907C.TIME_UNSET;
        this.f43683f = 0;
    }
}
