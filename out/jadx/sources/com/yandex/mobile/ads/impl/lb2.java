package com.yandex.mobile.ads.impl;

import android.util.Pair;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class lb2 {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lb2$a */
    static final class C21984a {

        /* JADX INFO: renamed from: a */
        public final int f155034a;

        /* JADX INFO: renamed from: b */
        public final long f155035b;

        private C21984a(int i3, long j3) {
            this.f155034a = i3;
            this.f155035b = j3;
        }

        /* JADX INFO: renamed from: a */
        public static C21984a m138512a(C21435cx c21435cx, ca1 ca1Var) throws IOException {
            c21435cx.mo135105b(ca1Var.m134762c(), 0, 8, false);
            ca1Var.m134766e(0);
            return new C21984a(ca1Var.m134770h(), ca1Var.m134776n());
        }
    }

    /* JADX INFO: renamed from: a */
    private static C21984a m138508a(int i3, C21435cx c21435cx, ca1 ca1Var) throws IOException {
        C21984a c21984aM138512a = C21984a.m138512a(c21435cx, ca1Var);
        while (c21984aM138512a.f155034a != i3) {
            oo0.m139506d("WavHeaderReader", "Ignoring unknown WAV chunk: " + c21984aM138512a.f155034a);
            long j3 = c21984aM138512a.f155035b + 8;
            if (j3 > 2147483647L) {
                throw ga1.m136629a("Chunk is too large (~2GB+) to skip; id: " + c21984aM138512a.f155034a);
            }
            c21435cx.mo135098a((int) j3);
            c21984aM138512a = C21984a.m138512a(c21435cx, ca1Var);
        }
        return c21984aM138512a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m138509a(C21435cx c21435cx) throws IOException {
        ca1 ca1Var = new ca1(8);
        int i3 = C21984a.m138512a(c21435cx, ca1Var).f155034a;
        if (i3 != 1380533830 && i3 != 1380333108) {
            return false;
        }
        c21435cx.mo135105b(ca1Var.m134762c(), 0, 4, false);
        ca1Var.m134766e(0);
        int iM134770h = ca1Var.m134770h();
        if (iM134770h == 1463899717) {
            return true;
        }
        oo0.m139503b("WavHeaderReader", "Unsupported form type: " + iM134770h);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static kb2 m138510b(C21435cx c21435cx) throws IOException {
        byte[] bArr;
        ca1 ca1Var = new ca1(16);
        C21984a c21984aM138508a = m138508a(1718449184, c21435cx, ca1Var);
        if (c21984aM138508a.f155035b < 16) {
            throw new IllegalStateException();
        }
        c21435cx.mo135105b(ca1Var.m134762c(), 0, 16, false);
        ca1Var.m134766e(0);
        int iM134777o = ca1Var.m134777o();
        int iM134777o2 = ca1Var.m134777o();
        int iM134773k = ca1Var.m134773k();
        if (iM134773k < 0) {
            throw new IllegalStateException(C22550uc.m141386a("Top bit not zero: ", iM134773k));
        }
        int iM134773k2 = ca1Var.m134773k();
        if (iM134773k2 < 0) {
            throw new IllegalStateException(C22550uc.m141386a("Top bit not zero: ", iM134773k2));
        }
        int iM134777o3 = ca1Var.m134777o();
        int iM134777o4 = ca1Var.m134777o();
        int i3 = ((int) c21984aM138508a.f155035b) - 16;
        if (i3 > 0) {
            byte[] bArr2 = new byte[i3];
            c21435cx.mo135105b(bArr2, 0, i3, false);
            bArr = bArr2;
        } else {
            bArr = u12.f159074f;
        }
        c21435cx.mo135098a((int) (c21435cx.mo135109d() - c21435cx.mo135097a()));
        return new kb2(iM134777o, iM134777o2, iM134773k, iM134777o3, iM134777o4, bArr);
    }

    /* JADX INFO: renamed from: c */
    public static Pair m138511c(C21435cx c21435cx) throws IOException {
        c21435cx.mo135108c();
        C21984a c21984aM138508a = m138508a(1684108385, c21435cx, new ca1(8));
        c21435cx.mo135098a(8);
        return Pair.create(Long.valueOf(c21435cx.mo135097a()), Long.valueOf(c21984aM138508a.f155035b));
    }
}
