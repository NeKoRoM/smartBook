package com.yandex.mobile.ads.impl;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class mp0 extends yy1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mp0$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C22083a {

        /* JADX INFO: renamed from: a */
        private final int f155608a;

        /* JADX INFO: renamed from: b */
        private final int[] f155609b;

        /* JADX INFO: renamed from: c */
        private final sy1[] f155610c;

        /* JADX INFO: renamed from: d */
        private final int[] f155611d;

        /* JADX INFO: renamed from: e */
        private final int[][][] f155612e;

        /* JADX INFO: renamed from: f */
        private final sy1 f155613f;

        @VisibleForTesting
        C22083a(int[] iArr, sy1[] sy1VarArr, int[] iArr2, int[][][] iArr3, sy1 sy1Var) {
            this.f155609b = iArr;
            this.f155610c = sy1VarArr;
            this.f155612e = iArr3;
            this.f155611d = iArr2;
            this.f155613f = sy1Var;
            this.f155608a = iArr.length;
        }

        /* JADX INFO: renamed from: a */
        public final int m138929a() {
            return this.f155608a;
        }

        /* JADX INFO: renamed from: a */
        public final int m138930a(int i3) {
            return this.f155609b[i3];
        }

        /* JADX INFO: renamed from: a */
        public final int m138931a(int i3, int i4) {
            int i5 = this.f155610c[i3].m140896a(i4).f158134b;
            int[] iArr = new int[i5];
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                if (m138932a(i3, i4, i8) == 4) {
                    iArr[i7] = i8;
                    i7++;
                }
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i7);
            int iMin = 16;
            String str = null;
            boolean z2 = false;
            int i9 = 0;
            while (i6 < iArrCopyOf.length) {
                String str2 = this.f155610c[i3].m140896a(i4).m140585a(iArrCopyOf[i6]).f154455m;
                int i10 = i9 + 1;
                if (i9 == 0) {
                    str = str2;
                } else {
                    z2 |= !u12.m141302a(str, str2);
                }
                iMin = Math.min(iMin, this.f155612e[i3][i4][i6] & 24);
                i6++;
                i9 = i10;
            }
            return z2 ? Math.min(iMin, this.f155611d[i3]) : iMin;
        }

        /* JADX INFO: renamed from: a */
        public final int m138932a(int i3, int i4, int i5) {
            return this.f155612e[i3][i4][i5] & 7;
        }

        /* JADX INFO: renamed from: b */
        public final sy1 m138933b() {
            return this.f155613f;
        }

        /* JADX INFO: renamed from: b */
        public final sy1 m138934b(int i3) {
            return this.f155610c[i3];
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract Pair<pi1[], o30[]> mo138923a(C22083a c22083a, int[][][] iArr, int[] iArr2, ds0.C21498b c21498b, cy1 cy1Var) throws t20;

    @Override // com.yandex.mobile.ads.impl.yy1
    /* JADX INFO: renamed from: a */
    public final zy1 mo138924a(oi1[] oi1VarArr, sy1 sy1Var, ds0.C21498b c21498b, cy1 cy1Var) throws t20 {
        boolean z2;
        int[] iArr;
        sy1 sy1Var2 = sy1Var;
        int[] iArr2 = new int[oi1VarArr.length + 1];
        int length = oi1VarArr.length + 1;
        ry1[][] ry1VarArr = new ry1[length][];
        int[][][] iArr3 = new int[oi1VarArr.length + 1][][];
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = sy1Var2.f158522b;
            ry1VarArr[i3] = new ry1[i4];
            iArr3[i3] = new int[i4][];
        }
        int length2 = oi1VarArr.length;
        int[] iArr4 = new int[length2];
        for (int i5 = 0; i5 < length2; i5++) {
            iArr4[i5] = oi1VarArr[i5].mo139474f();
        }
        int i6 = 0;
        while (i6 < sy1Var2.f158522b) {
            ry1 ry1VarM140896a = sy1Var2.m140896a(i6);
            boolean z3 = ry1VarM140896a.f158136d == 5;
            int length3 = oi1VarArr.length;
            int i7 = 0;
            boolean z4 = true;
            for (int i8 = 0; i8 < oi1VarArr.length; i8++) {
                oi1 oi1Var = oi1VarArr[i8];
                int iMax = 0;
                for (int i9 = 0; i9 < ry1VarM140896a.f158134b; i9++) {
                    iMax = Math.max(iMax, oi1Var.mo116251a(ry1VarM140896a.m140585a(i9)) & 7);
                }
                boolean z5 = iArr2[i8] == 0;
                if (iMax > i7 || (iMax == i7 && z3 && !z4 && z5)) {
                    z4 = z5;
                    i7 = iMax;
                    length3 = i8;
                }
            }
            if (length3 == oi1VarArr.length) {
                iArr = new int[ry1VarM140896a.f158134b];
            } else {
                oi1 oi1Var2 = oi1VarArr[length3];
                int[] iArr5 = new int[ry1VarM140896a.f158134b];
                for (int i10 = 0; i10 < ry1VarM140896a.f158134b; i10++) {
                    iArr5[i10] = oi1Var2.mo116251a(ry1VarM140896a.m140585a(i10));
                }
                iArr = iArr5;
            }
            int i11 = iArr2[length3];
            ry1VarArr[length3][i11] = ry1VarM140896a;
            iArr3[length3][i11] = iArr;
            iArr2[length3] = i11 + 1;
            i6++;
            sy1Var2 = sy1Var;
        }
        sy1[] sy1VarArr = new sy1[oi1VarArr.length];
        String[] strArr = new String[oi1VarArr.length];
        int[] iArr6 = new int[oi1VarArr.length];
        for (int i12 = 0; i12 < oi1VarArr.length; i12++) {
            int i13 = iArr2[i12];
            sy1VarArr[i12] = new sy1((ry1[]) u12.m141303a(i13, ry1VarArr[i12]));
            iArr3[i12] = (int[][]) u12.m141303a(i13, iArr3[i12]);
            strArr[i12] = oi1VarArr[i12].getName();
            iArr6[i12] = ((AbstractC22319qi) oi1VarArr[i12]).mo139154m();
        }
        C22083a c22083a = new C22083a(iArr6, sy1VarArr, iArr4, iArr3, new sy1((ry1[]) u12.m141303a(iArr2[oi1VarArr.length], ry1VarArr[oi1VarArr.length])));
        Pair<pi1[], o30[]> pairMo138923a = mo138923a(c22083a, iArr3, iArr4, c21498b, cy1Var);
        vy1[] vy1VarArr = (vy1[]) pairMo138923a.second;
        List[] listArr = new List[vy1VarArr.length];
        for (int i14 = 0; i14 < vy1VarArr.length; i14++) {
            vy1 vy1Var = vy1VarArr[i14];
            listArr[i14] = vy1Var != null ? yf0.m143217a(vy1Var) : yf0.m143224h();
        }
        yf0.C22831a c22831a = new yf0.C22831a();
        for (int i15 = 0; i15 < c22083a.f155608a; i15++) {
            sy1 sy1Var3 = c22083a.f155610c[i15];
            List list = listArr[i15];
            for (int i16 = 0; i16 < sy1Var3.f158522b; i16++) {
                ry1 ry1VarM140896a2 = sy1Var3.m140896a(i16);
                boolean z6 = c22083a.m138931a(i15, i16) != 0;
                int i17 = ry1VarM140896a2.f158134b;
                int[] iArr7 = new int[i17];
                boolean[] zArr = new boolean[i17];
                for (int i18 = 0; i18 < ry1VarM140896a2.f158134b; i18++) {
                    iArr7[i18] = c22083a.m138932a(i15, i16, i18);
                    int i19 = 0;
                    while (true) {
                        if (i19 >= list.size()) {
                            z2 = false;
                            break;
                        }
                        vy1 vy1Var2 = (vy1) list.get(i19);
                        if (vy1Var2.mo140745a().equals(ry1VarM140896a2) && vy1Var2.mo140748c(i18) != -1) {
                            z2 = true;
                            break;
                        }
                        i19++;
                    }
                    zArr[i18] = z2;
                }
                c22831a.m142412b(new sz1.C22472a(ry1VarM140896a2, z6, iArr7, zArr));
            }
        }
        sy1 sy1Var4 = c22083a.f155613f;
        for (int i20 = 0; i20 < sy1Var4.f158522b; i20++) {
            ry1 ry1VarM140896a3 = sy1Var4.m140896a(i20);
            int[] iArr8 = new int[ry1VarM140896a3.f158134b];
            Arrays.fill(iArr8, 0);
            c22831a.m142412b(new sz1.C22472a(ry1VarM140896a3, false, iArr8, new boolean[ry1VarM140896a3.f158134b]));
        }
        return new zy1((pi1[]) pairMo138923a.first, (o30[]) pairMo138923a.second, new sz1(c22831a.m143227a()), c22083a);
    }

    @Override // com.yandex.mobile.ads.impl.yy1
    /* JADX INFO: renamed from: a */
    public final void mo138925a(@Nullable Object obj) {
    }
}
