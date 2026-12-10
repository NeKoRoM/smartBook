package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class n70 {

    /* JADX INFO: renamed from: c */
    private boolean f155815c;

    /* JADX INFO: renamed from: e */
    private int f155817e;

    /* JADX INFO: renamed from: a */
    private C22112a f155813a = new C22112a();

    /* JADX INFO: renamed from: b */
    private C22112a f155814b = new C22112a();

    /* JADX INFO: renamed from: d */
    private long f155816d = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.n70$a */
    private static final class C22112a {

        /* JADX INFO: renamed from: a */
        private long f155818a;

        /* JADX INFO: renamed from: b */
        private long f155819b;

        /* JADX INFO: renamed from: c */
        private long f155820c;

        /* JADX INFO: renamed from: d */
        private long f155821d;

        /* JADX INFO: renamed from: e */
        private long f155822e;

        /* JADX INFO: renamed from: f */
        private long f155823f;

        /* JADX INFO: renamed from: g */
        private final boolean[] f155824g = new boolean[15];

        /* JADX INFO: renamed from: h */
        private int f155825h;

        /* JADX INFO: renamed from: a */
        public final void m139056a(long j3) {
            long j4 = this.f155821d;
            if (j4 == 0) {
                this.f155818a = j3;
            } else if (j4 == 1) {
                long j5 = j3 - this.f155818a;
                this.f155819b = j5;
                this.f155823f = j5;
                this.f155822e = 1L;
            } else {
                long j6 = j3 - this.f155820c;
                int i3 = (int) (j4 % 15);
                if (Math.abs(j6 - this.f155819b) <= 1000000) {
                    this.f155822e++;
                    this.f155823f += j6;
                    boolean[] zArr = this.f155824g;
                    if (zArr[i3]) {
                        zArr[i3] = false;
                        this.f155825h--;
                    }
                } else {
                    boolean[] zArr2 = this.f155824g;
                    if (!zArr2[i3]) {
                        zArr2[i3] = true;
                        this.f155825h++;
                    }
                }
            }
            this.f155821d++;
            this.f155820c = j3;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m139057a() {
            return this.f155821d > 15 && this.f155825h == 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m139041a() {
        if (!this.f155813a.m139057a()) {
            return C16907C.TIME_UNSET;
        }
        C22112a c22112a = this.f155813a;
        long j3 = c22112a.f155822e;
        if (j3 == 0) {
            return 0L;
        }
        return c22112a.f155823f / j3;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX INFO: renamed from: a */
    public final void m139042a(long j3) {
        this.f155813a.m139056a(j3);
        if (this.f155813a.m139057a()) {
            this.f155815c = false;
        } else if (this.f155816d != C16907C.TIME_UNSET) {
            if (this.f155815c) {
                C22112a c22112a = this.f155814b;
                long j4 = c22112a.f155821d;
                if (j4 != 0 && c22112a.f155824g[(int) ((j4 - 1) % 15)]) {
                    C22112a c22112a2 = this.f155814b;
                    c22112a2.f155821d = 0L;
                    c22112a2.f155822e = 0L;
                    c22112a2.f155823f = 0L;
                    c22112a2.f155825h = 0;
                    Arrays.fill(c22112a2.f155824g, false);
                    this.f155814b.m139056a(this.f155816d);
                }
            } else {
                C22112a c22112a3 = this.f155814b;
                c22112a3.f155821d = 0L;
                c22112a3.f155822e = 0L;
                c22112a3.f155823f = 0L;
                c22112a3.f155825h = 0;
                Arrays.fill(c22112a3.f155824g, false);
                this.f155814b.m139056a(this.f155816d);
            }
            this.f155815c = true;
            this.f155814b.m139056a(j3);
        }
        if (this.f155815c && this.f155814b.m139057a()) {
            C22112a c22112a4 = this.f155813a;
            this.f155813a = this.f155814b;
            this.f155814b = c22112a4;
            this.f155815c = false;
        }
        this.f155816d = j3;
        this.f155817e = this.f155813a.m139057a() ? 0 : this.f155817e + 1;
    }

    /* JADX INFO: renamed from: b */
    public final float m139043b() {
        if (!this.f155813a.m139057a()) {
            return -1.0f;
        }
        C22112a c22112a = this.f155813a;
        long j3 = c22112a.f155822e;
        return (float) (1.0E9d / (j3 != 0 ? c22112a.f155823f / j3 : 0L));
    }

    /* JADX INFO: renamed from: c */
    public final int m139044c() {
        return this.f155817e;
    }

    /* JADX INFO: renamed from: d */
    public final long m139045d() {
        return this.f155813a.m139057a() ? this.f155813a.f155823f : C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m139046e() {
        return this.f155813a.m139057a();
    }

    /* JADX INFO: renamed from: f */
    public final void m139047f() {
        C22112a c22112a = this.f155813a;
        c22112a.f155821d = 0L;
        c22112a.f155822e = 0L;
        c22112a.f155823f = 0L;
        c22112a.f155825h = 0;
        Arrays.fill(c22112a.f155824g, false);
        C22112a c22112a2 = this.f155814b;
        c22112a2.f155821d = 0L;
        c22112a2.f155822e = 0L;
        c22112a2.f155823f = 0L;
        c22112a2.f155825h = 0;
        Arrays.fill(c22112a2.f155824g, false);
        this.f155815c = false;
        this.f155816d = C16907C.TIME_UNSET;
        this.f155817e = 0;
    }
}
