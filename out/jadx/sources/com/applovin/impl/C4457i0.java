package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.i0 */
/* JADX INFO: loaded from: classes12.dex */
public class C4457i0 extends AbstractC4348f2 {

    /* JADX INFO: renamed from: h */
    private final InterfaceC5301y1 f55027h;

    /* JADX INFO: renamed from: i */
    private final long f55028i;

    /* JADX INFO: renamed from: j */
    private final long f55029j;

    /* JADX INFO: renamed from: k */
    private final long f55030k;

    /* JADX INFO: renamed from: l */
    private final float f55031l;

    /* JADX INFO: renamed from: m */
    private final float f55032m;

    /* JADX INFO: renamed from: n */
    private final AbstractC4283db f55033n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC4570l3 f55034o;

    /* JADX INFO: renamed from: p */
    private float f55035p;

    /* JADX INFO: renamed from: q */
    private int f55036q;

    /* JADX INFO: renamed from: r */
    private int f55037r;

    /* JADX INFO: renamed from: s */
    private long f55038s;

    /* JADX INFO: renamed from: com.applovin.impl.i0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f55039a;

        /* JADX INFO: renamed from: b */
        public final long f55040b;

        public a(long j3, long j4) {
            this.f55039a = j3;
            this.f55040b = j4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f55039a == aVar.f55039a && this.f55040b == aVar.f55040b;
        }

        public int hashCode() {
            return (((int) this.f55039a) * 31) + ((int) this.f55040b);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.i0$b */
    /* JADX INFO: loaded from: classes5.dex */
    public static class b implements InterfaceC4391g8.b {

        /* JADX INFO: renamed from: a */
        private final int f55041a;

        /* JADX INFO: renamed from: b */
        private final int f55042b;

        /* JADX INFO: renamed from: c */
        private final int f55043c;

        /* JADX INFO: renamed from: d */
        private final float f55044d;

        /* JADX INFO: renamed from: e */
        private final float f55045e;

        /* JADX INFO: renamed from: f */
        private final InterfaceC4570l3 f55046f;

        public b() {
            this(10000, 25000, 25000, 0.7f, 0.75f, InterfaceC4570l3.f55957a);
        }

        public b(int i3, int i4, int i5, float f3, float f4, InterfaceC4570l3 interfaceC4570l3) {
            this.f55041a = i3;
            this.f55042b = i4;
            this.f55043c = i5;
            this.f55044d = f3;
            this.f55045e = f4;
            this.f55046f = interfaceC4570l3;
        }

        /* JADX INFO: renamed from: a */
        protected C4457i0 m48624a(C4803oo c4803oo, int[] iArr, int i3, InterfaceC5301y1 interfaceC5301y1, AbstractC4283db abstractC4283db) {
            return new C4457i0(c4803oo, iArr, i3, interfaceC5301y1, this.f55041a, this.f55042b, this.f55043c, this.f55044d, this.f55045e, abstractC4283db, this.f55046f);
        }

        @Override // com.applovin.impl.InterfaceC4391g8.b
        /* JADX INFO: renamed from: a */
        public final InterfaceC4391g8[] mo48216a(InterfaceC4391g8.a[] aVarArr, InterfaceC5301y1 interfaceC5301y1, InterfaceC4174ae.a aVar, AbstractC4370fo abstractC4370fo) {
            AbstractC4283db abstractC4283dbM48622b = C4457i0.m48622b(aVarArr);
            InterfaceC4391g8[] interfaceC4391g8Arr = new InterfaceC4391g8[aVarArr.length];
            for (int i3 = 0; i3 < aVarArr.length; i3++) {
                InterfaceC4391g8.a aVar2 = aVarArr[i3];
                if (aVar2 != null) {
                    int[] iArr = aVar2.f54640b;
                    if (iArr.length != 0) {
                        interfaceC4391g8Arr[i3] = iArr.length == 1 ? new C4941s8(aVar2.f54639a, iArr[0], aVar2.f54641c) : m48624a(aVar2.f54639a, iArr, aVar2.f54641c, interfaceC5301y1, (AbstractC4283db) abstractC4283dbM48622b.get(i3));
                    }
                }
            }
            return interfaceC4391g8Arr;
        }
    }

    protected C4457i0(C4803oo c4803oo, int[] iArr, int i3, InterfaceC5301y1 interfaceC5301y1, long j3, long j4, long j5, float f3, float f4, List list, InterfaceC4570l3 interfaceC4570l3) {
        super(c4803oo, iArr, i3);
        if (j5 < j3) {
            AbstractC4791oc.m50452d("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j5 = j3;
        }
        this.f55027h = interfaceC5301y1;
        this.f55028i = j3 * 1000;
        this.f55029j = j4 * 1000;
        this.f55030k = j5 * 1000;
        this.f55031l = f3;
        this.f55032m = f4;
        this.f55033n = AbstractC4283db.m47264a((Collection) list);
        this.f55034o = interfaceC4570l3;
        this.f55035p = 1.0f;
        this.f55037r = 0;
        this.f55038s = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC4283db m48620a(long[][] jArr) {
        InterfaceC4321ec interfaceC4321ecMo53163b = AbstractC5204vf.m53160a().m53164a().mo53163b();
        for (int i3 = 0; i3 < jArr.length; i3++) {
            long[] jArr2 = jArr[i3];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i4 = 0;
                while (true) {
                    long[] jArr3 = jArr[i3];
                    double dLog = 0.0d;
                    if (i4 >= jArr3.length) {
                        break;
                    }
                    long j3 = jArr3[i4];
                    if (j3 != -1) {
                        dLog = Math.log(j3);
                    }
                    dArr[i4] = dLog;
                    i4++;
                }
                int i5 = length - 1;
                double d3 = dArr[i5] - dArr[0];
                int i6 = 0;
                while (i6 < i5) {
                    double d4 = dArr[i6];
                    i6++;
                    interfaceC4321ecMo53163b.put(Double.valueOf(d3 == 0.0d ? 1.0d : (((d4 + dArr[i6]) * 0.5d) - dArr[0]) / d3), Integer.valueOf(i3));
                }
            }
        }
        return AbstractC4283db.m47264a(interfaceC4321ecMo53163b.values());
    }

    /* JADX INFO: renamed from: a */
    private static void m48621a(List list, long[] jArr) {
        long j3 = 0;
        for (long j4 : jArr) {
            j3 += j4;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            AbstractC4283db.a aVar = (AbstractC4283db.a) list.get(i3);
            if (aVar != null) {
                aVar.m47277b(new a(j3, jArr[i3]));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static AbstractC4283db m48622b(InterfaceC4391g8.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC4391g8.a aVar : aVarArr) {
            if (aVar == null || aVar.f54640b.length <= 1) {
                arrayList.add(null);
            } else {
                AbstractC4283db.a aVarM47270f = AbstractC4283db.m47270f();
                aVarM47270f.m47277b(new a(0L, 0L));
                arrayList.add(aVarM47270f);
            }
        }
        long[][] jArrM48623c = m48623c(aVarArr);
        int[] iArr = new int[jArrM48623c.length];
        long[] jArr = new long[jArrM48623c.length];
        for (int i3 = 0; i3 < jArrM48623c.length; i3++) {
            long[] jArr2 = jArrM48623c[i3];
            jArr[i3] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        m48621a(arrayList, jArr);
        AbstractC4283db abstractC4283dbM48620a = m48620a(jArrM48623c);
        for (int i4 = 0; i4 < abstractC4283dbM48620a.size(); i4++) {
            int iIntValue = ((Integer) abstractC4283dbM48620a.get(i4)).intValue();
            int i5 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i5;
            jArr[iIntValue] = jArrM48623c[iIntValue][i5];
            m48621a(arrayList, jArr);
        }
        for (int i6 = 0; i6 < aVarArr.length; i6++) {
            if (arrayList.get(i6) != null) {
                jArr[i6] = jArr[i6] * 2;
            }
        }
        m48621a(arrayList, jArr);
        AbstractC4283db.a aVarM47270f2 = AbstractC4283db.m47270f();
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            AbstractC4283db.a aVar2 = (AbstractC4283db.a) arrayList.get(i7);
            aVarM47270f2.m47277b(aVar2 == null ? AbstractC4283db.m47271h() : aVar2.m47276a());
        }
        return aVarM47270f2.m47276a();
    }

    /* JADX INFO: renamed from: c */
    private static long[][] m48623c(InterfaceC4391g8.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i3 = 0; i3 < aVarArr.length; i3++) {
            InterfaceC4391g8.a aVar = aVarArr[i3];
            if (aVar == null) {
                jArr[i3] = new long[0];
            } else {
                jArr[i3] = new long[aVar.f54640b.length];
                int i4 = 0;
                while (true) {
                    int[] iArr = aVar.f54640b;
                    if (i4 >= iArr.length) {
                        break;
                    }
                    jArr[i3][i4] = aVar.f54639a.m50595a(iArr[i4]).f54142i;
                    i4++;
                }
                Arrays.sort(jArr[i3]);
            }
        }
        return jArr;
    }

    @Override // com.applovin.impl.AbstractC4348f2, com.applovin.impl.InterfaceC4391g8
    /* JADX INFO: renamed from: a */
    public void mo47761a(float f3) {
        this.f55035p = f3;
    }

    @Override // com.applovin.impl.AbstractC4348f2, com.applovin.impl.InterfaceC4391g8
    /* JADX INFO: renamed from: f */
    public void mo47765f() {
    }

    @Override // com.applovin.impl.InterfaceC4391g8
    /* JADX INFO: renamed from: h */
    public int mo48215h() {
        return this.f55036q;
    }

    @Override // com.applovin.impl.AbstractC4348f2, com.applovin.impl.InterfaceC4391g8
    /* JADX INFO: renamed from: i */
    public void mo47767i() {
        this.f55038s = C16907C.TIME_UNSET;
    }
}
