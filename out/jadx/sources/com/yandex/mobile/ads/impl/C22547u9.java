package com.yandex.mobile.ads.impl;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.u9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C22547u9 extends AbstractC22448si {

    /* JADX INFO: renamed from: f */
    private final InterfaceC22835yg f159154f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC22899zm f159155g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.u9$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f159156a;

        /* JADX INFO: renamed from: b */
        public final long f159157b;

        public a(long j3, long j4) {
            this.f159156a = j3;
            this.f159157b = j4;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f159156a == aVar.f159156a && this.f159157b == aVar.f159157b;
        }

        public final int hashCode() {
            return (((int) this.f159156a) * 31) + ((int) this.f159157b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.u9$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static class b implements o30.InterfaceC22161b {
        public b(int i3) {
            this((Object) null);
        }

        public b(Object obj) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final o30[] m141375a(o30.C22160a[] c22160aArr, InterfaceC22835yg interfaceC22835yg) {
            yf0 yf0VarM141372a = C22547u9.m141372a(c22160aArr);
            o30[] o30VarArr = new o30[c22160aArr.length];
            for (int i3 = 0; i3 < c22160aArr.length; i3++) {
                o30.C22160a c22160a = c22160aArr[i3];
                if (c22160a != null) {
                    int[] iArr = c22160a.f156155b;
                    if (iArr.length != 0) {
                        o30VarArr[i3] = iArr.length == 1 ? new u70(iArr[0], c22160a.f156156c, c22160a.f156154a) : new C22547u9(c22160a.f156154a, iArr, c22160a.f156156c, interfaceC22835yg, 10000, 25000, (yf0) yf0VarM141372a.get(i3), InterfaceC22899zm.f161956a);
                    }
                }
            }
            return o30VarArr;
        }
    }

    protected C22547u9(ry1 ry1Var, int[] iArr, int i3, InterfaceC22835yg interfaceC22835yg, long j3, long j4, yf0 yf0Var, InterfaceC22899zm interfaceC22899zm) {
        super(ry1Var, iArr);
        if (j4 < j3) {
            oo0.m139506d("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
        }
        this.f159154f = interfaceC22835yg;
        yf0.m143219a((Collection) yf0Var);
        this.f159155g = interfaceC22899zm;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static yf0<yf0<a>> m141372a(o30.C22160a[] c22160aArr) {
        int i3;
        int[] iArr;
        ArrayList arrayList = new ArrayList();
        char c3 = 0;
        int i4 = 0;
        while (true) {
            i3 = 1;
            if (i4 >= c22160aArr.length) {
                break;
            }
            o30.C22160a c22160a = c22160aArr[i4];
            if (c22160a == null || c22160a.f156155b.length <= 1) {
                arrayList.add(null);
            } else {
                yf0.C22831a c22831aM143223g = yf0.m143223g();
                c22831aM143223g.m142412b(new a(0L, 0L));
                arrayList.add(c22831aM143223g);
            }
            i4++;
        }
        int length = c22160aArr.length;
        long[][] jArr = new long[length][];
        for (int i5 = 0; i5 < c22160aArr.length; i5++) {
            o30.C22160a c22160a2 = c22160aArr[i5];
            if (c22160a2 == null) {
                jArr[i5] = new long[0];
            } else {
                jArr[i5] = new long[c22160a2.f156155b.length];
                int i6 = 0;
                while (true) {
                    int[] iArr2 = c22160a2.f156155b;
                    if (i6 >= iArr2.length) {
                        break;
                    }
                    jArr[i5][i6] = c22160a2.f156154a.m140585a(iArr2[i6]).f154451i;
                    i6++;
                }
                Arrays.sort(jArr[i5]);
            }
        }
        int[] iArr3 = new int[length];
        long[] jArr2 = new long[length];
        for (int i7 = 0; i7 < length; i7++) {
            long[] jArr3 = jArr[i7];
            jArr2[i7] = jArr3.length == 0 ? 0L : jArr3[0];
        }
        m141373a(arrayList, jArr2);
        sy0 sy0VarMo141800b = uy0.m141799a().m141801a().mo141800b();
        int i8 = 0;
        while (i8 < length) {
            long[] jArr4 = jArr[i8];
            if (jArr4.length <= i3) {
                iArr = iArr3;
            } else {
                int length2 = jArr4.length;
                double[] dArr = new double[length2];
                int i9 = 0;
                while (true) {
                    long[] jArr5 = jArr[i8];
                    double dLog = 0.0d;
                    if (i9 >= jArr5.length) {
                        break;
                    }
                    int[] iArr4 = iArr3;
                    long j3 = jArr5[i9];
                    if (j3 != -1) {
                        dLog = Math.log(j3);
                    }
                    dArr[i9] = dLog;
                    i9++;
                    iArr3 = iArr4;
                }
                iArr = iArr3;
                int i10 = length2 - 1;
                double d3 = dArr[i10] - dArr[c3];
                int i11 = 0;
                while (i11 < i10) {
                    double d4 = dArr[i11];
                    i11++;
                    sy0VarMo141800b.put(Double.valueOf(d3 == 0.0d ? 1.0d : (((d4 + dArr[i11]) * 0.5d) - dArr[c3]) / d3), Integer.valueOf(i8));
                    c3 = 0;
                }
            }
            i8++;
            iArr3 = iArr;
            c3 = 0;
            i3 = 1;
        }
        int[] iArr5 = iArr3;
        yf0 yf0VarM143219a = yf0.m143219a(sy0VarMo141800b.values());
        for (int i12 = 0; i12 < yf0VarM143219a.size(); i12++) {
            int iIntValue = ((Integer) yf0VarM143219a.get(i12)).intValue();
            int i13 = iArr5[iIntValue] + 1;
            iArr5[iIntValue] = i13;
            jArr2[iIntValue] = jArr[iIntValue][i13];
            m141373a(arrayList, jArr2);
        }
        for (int i14 = 0; i14 < c22160aArr.length; i14++) {
            if (arrayList.get(i14) != null) {
                jArr2[i14] = jArr2[i14] * 2;
            }
        }
        m141373a(arrayList, jArr2);
        yf0.C22831a c22831aM143223g2 = yf0.m143223g();
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            yf0.C22831a c22831a = (yf0.C22831a) arrayList.get(i15);
            c22831aM143223g2.m142412b((Object) (c22831a == null ? yf0.m143224h() : c22831a.m143227a()));
        }
        return c22831aM143223g2.m143227a();
    }

    /* JADX INFO: renamed from: a */
    private static void m141373a(ArrayList arrayList, long[] jArr) {
        long j3 = 0;
        for (long j4 : jArr) {
            j3 += j4;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            yf0.C22831a c22831a = (yf0.C22831a) arrayList.get(i3);
            if (c22831a != null) {
                c22831a.m142412b(new a(j3, jArr[i3]));
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22448si, com.yandex.mobile.ads.impl.o30
    /* JADX INFO: renamed from: a */
    public final void mo139342a(float f3) {
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22448si, com.yandex.mobile.ads.impl.o30
    @CallSuper
    /* JADX INFO: renamed from: c */
    public final void mo139344c() {
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22448si, com.yandex.mobile.ads.impl.o30
    @CallSuper
    /* JADX INFO: renamed from: d */
    public final void mo139345d() {
    }
}
