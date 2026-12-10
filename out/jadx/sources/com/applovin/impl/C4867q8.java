package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.q8 */
/* JADX INFO: loaded from: classes.dex */
final class C4867q8 {

    /* JADX INFO: renamed from: c */
    private boolean f57516c;

    /* JADX INFO: renamed from: d */
    private boolean f57517d;

    /* JADX INFO: renamed from: f */
    private int f57519f;

    /* JADX INFO: renamed from: a */
    private a f57514a = new a();

    /* JADX INFO: renamed from: b */
    private a f57515b = new a();

    /* JADX INFO: renamed from: e */
    private long f57518e = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: com.applovin.impl.q8$a */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private long f57520a;

        /* JADX INFO: renamed from: b */
        private long f57521b;

        /* JADX INFO: renamed from: c */
        private long f57522c;

        /* JADX INFO: renamed from: d */
        private long f57523d;

        /* JADX INFO: renamed from: e */
        private long f57524e;

        /* JADX INFO: renamed from: f */
        private long f57525f;

        /* JADX INFO: renamed from: g */
        private final boolean[] f57526g = new boolean[15];

        /* JADX INFO: renamed from: h */
        private int f57527h;

        /* JADX INFO: renamed from: a */
        private static int m50822a(long j3) {
            return (int) (j3 % 15);
        }

        /* JADX INFO: renamed from: a */
        public long m50823a() {
            long j3 = this.f57524e;
            if (j3 == 0) {
                return 0L;
            }
            return this.f57525f / j3;
        }

        /* JADX INFO: renamed from: b */
        public long m50824b() {
            return this.f57525f;
        }

        /* JADX INFO: renamed from: b */
        public void m50825b(long j3) {
            long j4 = this.f57523d;
            if (j4 == 0) {
                this.f57520a = j3;
            } else if (j4 == 1) {
                long j5 = j3 - this.f57520a;
                this.f57521b = j5;
                this.f57525f = j5;
                this.f57524e = 1L;
            } else {
                long j6 = j3 - this.f57522c;
                int iM50822a = m50822a(j4);
                if (Math.abs(j6 - this.f57521b) <= 1000000) {
                    this.f57524e++;
                    this.f57525f += j6;
                    boolean[] zArr = this.f57526g;
                    if (zArr[iM50822a]) {
                        zArr[iM50822a] = false;
                        this.f57527h--;
                    }
                } else {
                    boolean[] zArr2 = this.f57526g;
                    if (!zArr2[iM50822a]) {
                        zArr2[iM50822a] = true;
                        this.f57527h++;
                    }
                }
            }
            this.f57523d++;
            this.f57522c = j3;
        }

        /* JADX INFO: renamed from: c */
        public boolean m50826c() {
            long j3 = this.f57523d;
            if (j3 == 0) {
                return false;
            }
            return this.f57526g[m50822a(j3 - 1)];
        }

        /* JADX INFO: renamed from: d */
        public boolean m50827d() {
            return this.f57523d > 15 && this.f57527h == 0;
        }

        /* JADX INFO: renamed from: e */
        public void m50828e() {
            this.f57523d = 0L;
            this.f57524e = 0L;
            this.f57525f = 0L;
            this.f57527h = 0;
            Arrays.fill(this.f57526g, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public long m50815a() {
        return m50820e() ? this.f57514a.m50823a() : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    public void m50816a(long j3) {
        this.f57514a.m50825b(j3);
        if (this.f57514a.m50827d() && !this.f57517d) {
            this.f57516c = false;
        } else if (this.f57518e != C16907C.TIME_UNSET) {
            if (!this.f57516c || this.f57515b.m50826c()) {
                this.f57515b.m50828e();
                this.f57515b.m50825b(this.f57518e);
            }
            this.f57516c = true;
            this.f57515b.m50825b(j3);
        }
        if (this.f57516c && this.f57515b.m50827d()) {
            a aVar = this.f57514a;
            this.f57514a = this.f57515b;
            this.f57515b = aVar;
            this.f57516c = false;
            this.f57517d = false;
        }
        this.f57518e = j3;
        this.f57519f = this.f57514a.m50827d() ? 0 : this.f57519f + 1;
    }

    /* JADX INFO: renamed from: b */
    public float m50817b() {
        if (m50820e()) {
            return (float) (1.0E9d / this.f57514a.m50823a());
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: c */
    public int m50818c() {
        return this.f57519f;
    }

    /* JADX INFO: renamed from: d */
    public long m50819d() {
        return m50820e() ? this.f57514a.m50824b() : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: e */
    public boolean m50820e() {
        return this.f57514a.m50827d();
    }

    /* JADX INFO: renamed from: f */
    public void m50821f() {
        this.f57514a.m50828e();
        this.f57515b.m50828e();
        this.f57516c = false;
        this.f57518e = C16907C.TIME_UNSET;
        this.f57519f = 0;
    }
}
