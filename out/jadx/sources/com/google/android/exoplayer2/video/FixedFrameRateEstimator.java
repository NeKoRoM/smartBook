package com.google.android.exoplayer2.video;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
final class FixedFrameRateEstimator {

    /* JADX INFO: renamed from: a */
    private Matcher f80709a;

    /* JADX INFO: renamed from: b */
    private Matcher f80710b;

    /* JADX INFO: renamed from: c */
    private boolean f80711c;

    /* JADX INFO: renamed from: d */
    private boolean f80712d;

    /* JADX INFO: renamed from: e */
    private long f80713e;

    /* JADX INFO: renamed from: f */
    private int f80714f;

    /* JADX INFO: loaded from: classes2.dex */
    private static final class Matcher {

        /* JADX INFO: renamed from: a */
        private long f80715a;

        /* JADX INFO: renamed from: b */
        private long f80716b;

        /* JADX INFO: renamed from: c */
        private long f80717c;

        /* JADX INFO: renamed from: d */
        private long f80718d;

        /* JADX INFO: renamed from: e */
        private long f80719e;

        /* JADX INFO: renamed from: f */
        private long f80720f;

        /* JADX INFO: renamed from: g */
        private final boolean[] f80721g;

        /* JADX INFO: renamed from: h */
        private int f80722h;

        /* JADX INFO: renamed from: c */
        private static int m74153c(long j3) {
            return (int) (j3 % 15);
        }

        /* JADX INFO: renamed from: a */
        public long m74154a() {
            long j3 = this.f80719e;
            if (j3 == 0) {
                return 0L;
            }
            return this.f80720f / j3;
        }

        /* JADX INFO: renamed from: b */
        public long m74155b() {
            return this.f80720f;
        }

        /* JADX INFO: renamed from: d */
        public boolean m74156d() {
            long j3 = this.f80718d;
            if (j3 == 0) {
                return false;
            }
            return this.f80721g[m74153c(j3 - 1)];
        }

        /* JADX INFO: renamed from: e */
        public boolean m74157e() {
            return this.f80718d > 15 && this.f80722h == 0;
        }

        /* JADX INFO: renamed from: f */
        public void m74158f(long j3) {
            long j4 = this.f80718d;
            if (j4 == 0) {
                this.f80715a = j3;
            } else if (j4 == 1) {
                long j5 = j3 - this.f80715a;
                this.f80716b = j5;
                this.f80720f = j5;
                this.f80719e = 1L;
            } else {
                long j6 = j3 - this.f80717c;
                int iM74153c = m74153c(j4);
                if (Math.abs(j6 - this.f80716b) <= 1000000) {
                    this.f80719e++;
                    this.f80720f += j6;
                    boolean[] zArr = this.f80721g;
                    if (zArr[iM74153c]) {
                        zArr[iM74153c] = false;
                        this.f80722h--;
                    }
                } else {
                    boolean[] zArr2 = this.f80721g;
                    if (!zArr2[iM74153c]) {
                        zArr2[iM74153c] = true;
                        this.f80722h++;
                    }
                }
            }
            this.f80718d++;
            this.f80717c = j3;
        }

        /* JADX INFO: renamed from: g */
        public void m74159g() {
            this.f80718d = 0L;
            this.f80719e = 0L;
            this.f80720f = 0L;
            this.f80722h = 0;
            Arrays.fill(this.f80721g, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public long m74146a() {
        return m74150e() ? this.f80709a.m74154a() : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: b */
    public float m74147b() {
        if (m74150e()) {
            return (float) (1.0E9d / this.f80709a.m74154a());
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: c */
    public int m74148c() {
        return this.f80714f;
    }

    /* JADX INFO: renamed from: d */
    public long m74149d() {
        return m74150e() ? this.f80709a.m74155b() : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: e */
    public boolean m74150e() {
        return this.f80709a.m74157e();
    }

    /* JADX INFO: renamed from: f */
    public void m74151f(long j3) {
        this.f80709a.m74158f(j3);
        if (this.f80709a.m74157e() && !this.f80712d) {
            this.f80711c = false;
        } else if (this.f80713e != C16907C.TIME_UNSET) {
            if (!this.f80711c || this.f80710b.m74156d()) {
                this.f80710b.m74159g();
                this.f80710b.m74158f(this.f80713e);
            }
            this.f80711c = true;
            this.f80710b.m74158f(j3);
        }
        if (this.f80711c && this.f80710b.m74157e()) {
            Matcher matcher = this.f80709a;
            this.f80709a = this.f80710b;
            this.f80710b = matcher;
            this.f80711c = false;
            this.f80712d = false;
        }
        this.f80713e = j3;
        this.f80714f = this.f80709a.m74157e() ? 0 : this.f80714f + 1;
    }

    /* JADX INFO: renamed from: g */
    public void m74152g() {
        this.f80709a.m74159g();
        this.f80710b.m74159g();
        this.f80711c = false;
        this.f80713e = C16907C.TIME_UNSET;
        this.f80714f = 0;
    }
}
