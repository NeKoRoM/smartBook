package com.bytedance.adsdk.p085Sg.p088tN.YFl;

import com.bytedance.adsdk.p085Sg.DSW.YFl;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.C5709wN;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.AlY;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.YFl.tN */
/* JADX INFO: loaded from: classes10.dex */
public class C5752tN extends pDU<AlY, AlY> {
    public C5752tN(List<YFl<AlY>> list) {
        super(YFl(list));
    }

    private static YFl<AlY> YFl(YFl<AlY> yFl) {
        AlY alY = yFl.YFl;
        AlY alY2 = yFl.f62971Sg;
        if (alY == null || alY2 == null || alY.YFl().length == alY2.YFl().length) {
            return yFl;
        }
        float[] fArrYFl = YFl(alY.YFl(), alY2.YFl());
        return yFl.YFl(alY.YFl(fArrYFl), alY2.YFl(fArrYFl));
    }

    private static List<YFl<AlY>> YFl(List<YFl<AlY>> list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            list.set(i3, YFl(list.get(i3)));
        }
        return list;
    }

    static float[] YFl(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f3 = Float.NaN;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            float f4 = fArr3[i4];
            if (f4 != f3) {
                fArr3[i3] = f4;
                i3++;
                f3 = fArr3[i4];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i3);
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.YFl.pDU, com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA
    /* JADX INFO: renamed from: Sg */
    public /* bridge */ /* synthetic */ boolean mo56335Sg() {
        return super.mo56335Sg();
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA
    public com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<AlY, AlY> YFl() {
        return new C5709wN(this.YFl);
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.YFl.pDU, com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA
    /* JADX INFO: renamed from: tN */
    public /* bridge */ /* synthetic */ List mo56336tN() {
        return super.mo56336tN();
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.YFl.pDU
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
