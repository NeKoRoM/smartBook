package com.applovin.impl;

import android.util.Pair;

/* JADX INFO: renamed from: com.applovin.impl.sc */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC4945sc extends AbstractC5213vo {

    /* JADX INFO: renamed from: c */
    private a f57990c;

    /* JADX INFO: renamed from: com.applovin.impl.sc$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final int f57991a;

        /* JADX INFO: renamed from: b */
        private final String[] f57992b;

        /* JADX INFO: renamed from: c */
        private final int[] f57993c;

        /* JADX INFO: renamed from: d */
        private final C4840po[] f57994d;

        /* JADX INFO: renamed from: e */
        private final int[] f57995e;

        /* JADX INFO: renamed from: f */
        private final int[][][] f57996f;

        /* JADX INFO: renamed from: g */
        private final C4840po f57997g;

        a(String[] strArr, int[] iArr, C4840po[] c4840poArr, int[] iArr2, int[][][] iArr3, C4840po c4840po) {
            this.f57992b = strArr;
            this.f57993c = iArr;
            this.f57994d = c4840poArr;
            this.f57996f = iArr3;
            this.f57995e = iArr2;
            this.f57997g = c4840po;
            this.f57991a = iArr.length;
        }

        /* JADX INFO: renamed from: a */
        public int m51497a() {
            return this.f57991a;
        }

        /* JADX INFO: renamed from: a */
        public int m51498a(int i3) {
            return this.f57993c[i3];
        }

        /* JADX INFO: renamed from: b */
        public C4840po m51499b(int i3) {
            return this.f57994d[i3];
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m51492a(InterfaceC4914ri[] interfaceC4914riArr, C4803oo c4803oo, int[] iArr, boolean z2) {
        int length = interfaceC4914riArr.length;
        int i3 = 0;
        boolean z3 = true;
        for (int i4 = 0; i4 < interfaceC4914riArr.length; i4++) {
            InterfaceC4914ri interfaceC4914ri = interfaceC4914riArr[i4];
            int iMax = 0;
            for (int i5 = 0; i5 < c4803oo.f57279a; i5++) {
                iMax = Math.max(iMax, d50.m47102d(interfaceC4914ri.mo46703a(c4803oo.m50595a(i5))));
            }
            boolean z4 = iArr[i4] == 0;
            if (iMax > i3 || (iMax == i3 && z2 && !z3 && z4)) {
                length = i4;
                z3 = z4;
                i3 = iMax;
            }
        }
        return length;
    }

    /* JADX INFO: renamed from: a */
    private static int[] m51493a(InterfaceC4914ri interfaceC4914ri, C4803oo c4803oo) {
        int[] iArr = new int[c4803oo.f57279a];
        for (int i3 = 0; i3 < c4803oo.f57279a; i3++) {
            iArr[i3] = interfaceC4914ri.mo46703a(c4803oo.m50595a(i3));
        }
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    private static int[] m51494a(InterfaceC4914ri[] interfaceC4914riArr) {
        int length = interfaceC4914riArr.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = interfaceC4914riArr[i3].mo47443m();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    protected abstract Pair mo49402a(a aVar, int[][][] iArr, int[] iArr2, InterfaceC4174ae.a aVar2, AbstractC4370fo abstractC4370fo);

    @Override // com.applovin.impl.AbstractC5213vo
    /* JADX INFO: renamed from: a */
    public final C5250wo mo51495a(InterfaceC4914ri[] interfaceC4914riArr, C4840po c4840po, InterfaceC4174ae.a aVar, AbstractC4370fo abstractC4370fo) {
        int[] iArr = new int[interfaceC4914riArr.length + 1];
        int length = interfaceC4914riArr.length + 1;
        C4803oo[][] c4803ooArr = new C4803oo[length][];
        int[][][] iArr2 = new int[interfaceC4914riArr.length + 1][][];
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = c4840po.f57409a;
            c4803ooArr[i3] = new C4803oo[i4];
            iArr2[i3] = new int[i4][];
        }
        int[] iArrM51494a = m51494a(interfaceC4914riArr);
        for (int i5 = 0; i5 < c4840po.f57409a; i5++) {
            C4803oo c4803ooM50723a = c4840po.m50723a(i5);
            int iM51492a = m51492a(interfaceC4914riArr, c4803ooM50723a, iArr, AbstractC4435hf.m48539e(c4803ooM50723a.m50595a(0).f54146m) == 5);
            int[] iArrM51493a = iM51492a == interfaceC4914riArr.length ? new int[c4803ooM50723a.f57279a] : m51493a(interfaceC4914riArr[iM51492a], c4803ooM50723a);
            int i6 = iArr[iM51492a];
            c4803ooArr[iM51492a][i6] = c4803ooM50723a;
            iArr2[iM51492a][i6] = iArrM51493a;
            iArr[iM51492a] = i6 + 1;
        }
        C4840po[] c4840poArr = new C4840po[interfaceC4914riArr.length];
        String[] strArr = new String[interfaceC4914riArr.length];
        int[] iArr3 = new int[interfaceC4914riArr.length];
        for (int i7 = 0; i7 < interfaceC4914riArr.length; i7++) {
            int i8 = iArr[i7];
            c4840poArr[i7] = new C4840po((C4803oo[]) AbstractC5288xp.m53952a(c4803ooArr[i7], i8));
            iArr2[i7] = (int[][]) AbstractC5288xp.m53952a(iArr2[i7], i8);
            strArr[i7] = interfaceC4914riArr[i7].getName();
            iArr3[i7] = interfaceC4914riArr[i7].mo47435e();
        }
        a aVar2 = new a(strArr, iArr3, c4840poArr, iArrM51494a, iArr2, new C4840po((C4803oo[]) AbstractC5288xp.m53952a(c4803ooArr[interfaceC4914riArr.length], iArr[interfaceC4914riArr.length])));
        Pair pairMo49402a = mo49402a(aVar2, iArr2, iArrM51494a, aVar, abstractC4370fo);
        return new C5250wo((C5096si[]) pairMo49402a.first, (InterfaceC4391g8[]) pairMo49402a.second, aVar2);
    }

    @Override // com.applovin.impl.AbstractC5213vo
    /* JADX INFO: renamed from: a */
    public final void mo51496a(Object obj) {
        this.f57990c = (a) obj;
    }
}
