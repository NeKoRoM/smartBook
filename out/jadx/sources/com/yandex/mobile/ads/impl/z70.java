package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes14.dex */
final class z70 extends vv1 {

    /* JADX INFO: renamed from: n */
    @Nullable
    private b80 f161836n;

    /* JADX INFO: renamed from: o */
    @Nullable
    private C22878a f161837o;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.z70$a */
    static final class C22878a implements i81 {

        /* JADX INFO: renamed from: a */
        private b80 f161838a;

        /* JADX INFO: renamed from: b */
        private b80.C21316a f161839b;

        /* JADX INFO: renamed from: c */
        private long f161840c = -1;

        /* JADX INFO: renamed from: d */
        private long f161841d = -1;

        public C22878a(b80 b80Var, b80.C21316a c21316a) {
            this.f161838a = b80Var;
            this.f161839b = c21316a;
        }

        @Override // com.yandex.mobile.ads.impl.i81
        /* JADX INFO: renamed from: a */
        public final long mo137378a(C21435cx c21435cx) {
            long j3 = this.f161841d;
            if (j3 < 0) {
                return -1L;
            }
            long j4 = -(j3 + 2);
            this.f161841d = -1L;
            return j4;
        }

        @Override // com.yandex.mobile.ads.impl.i81
        /* JADX INFO: renamed from: a */
        public final lq1 mo137379a() {
            long j3 = this.f161840c;
            if (j3 != -1) {
                return new a80(this.f161838a, j3);
            }
            throw new IllegalStateException();
        }

        @Override // com.yandex.mobile.ads.impl.i81
        /* JADX INFO: renamed from: a */
        public final void mo137380a(long j3) {
            long[] jArr = this.f161839b.f150246a;
            this.f161841d = jArr[u12.m141308b(jArr, j3, true)];
        }
    }

    z70() {
    }

    @Override // com.yandex.mobile.ads.impl.vv1
    /* JADX INFO: renamed from: a */
    protected final long mo135341a(ca1 ca1Var) {
        int i3;
        int i4;
        int iM134782t;
        int i5 = -1;
        if (ca1Var.m134762c()[0] != -1) {
            return -1L;
        }
        int i6 = (ca1Var.m134762c()[2] & 255) >> 4;
        if (i6 == 6 || i6 == 7) {
            ca1Var.m134768f(4);
            ca1Var.m134752A();
        }
        switch (i6) {
            case 1:
                i5 = PsExtractor.AUDIO_STREAM;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                i3 = i6 - 2;
                i4 = 576;
                i5 = i4 << i3;
                break;
            case 6:
                iM134782t = ca1Var.m134782t();
                i5 = iM134782t + 1;
                break;
            case 7:
                iM134782t = ca1Var.m134788z();
                i5 = iM134782t + 1;
                break;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i3 = i6 - 8;
                i4 = 256;
                i5 = i4 << i3;
                break;
        }
        ca1Var.m134766e(0);
        return i5;
    }

    @Override // com.yandex.mobile.ads.impl.vv1
    /* JADX INFO: renamed from: a */
    protected final void mo135342a(boolean z2) {
        super.mo135342a(z2);
        if (z2) {
            this.f161836n = null;
            this.f161837o = null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.vv1
    @EnsuresNonNullIf
    /* JADX INFO: renamed from: a */
    protected final boolean mo135343a(ca1 ca1Var, long j3, vv1.C22657a c22657a) {
        byte[] bArrM134762c = ca1Var.m134762c();
        b80 b80Var = this.f161836n;
        if (b80Var == null) {
            b80 b80Var2 = new b80(17, bArrM134762c);
            this.f161836n = b80Var2;
            c22657a.f160323a = b80Var2.m134244a(Arrays.copyOfRange(bArrM134762c, 9, ca1Var.m134765e()), null);
            return true;
        }
        byte b3 = bArrM134762c[0];
        if ((b3 & Ascii.DEL) == 3) {
            b80.C21316a c21316aM143100a = y70.m143100a(ca1Var);
            b80 b80VarM134242a = b80Var.m134242a(c21316aM143100a);
            this.f161836n = b80VarM134242a;
            this.f161837o = new C22878a(b80VarM134242a, c21316aM143100a);
            return true;
        }
        if (b3 != -1) {
            return true;
        }
        C22878a c22878a = this.f161837o;
        if (c22878a != null) {
            c22878a.f161840c = j3;
            c22657a.f160324b = c22878a;
        }
        c22657a.f160323a.getClass();
        return false;
    }
}
