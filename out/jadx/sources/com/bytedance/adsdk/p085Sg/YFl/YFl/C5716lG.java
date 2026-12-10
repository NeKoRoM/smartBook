package com.bytedance.adsdk.p085Sg.YFl.YFl;

import android.graphics.PointF;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5737GA;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.pDU;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.YFl.lG */
/* JADX INFO: loaded from: classes7.dex */
public class C5716lG implements YFl.InterfaceC28255YFl, InterfaceC5719qO {
    private pDU AlY;

    /* JADX INFO: renamed from: Sg */
    private final String f63109Sg;
    private final NjR YFl;

    /* JADX INFO: renamed from: tN */
    private final YFl<Float, Float> f63110tN;

    public C5716lG(NjR njR, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl, C5737GA c5737ga) {
        this.YFl = njR;
        this.f63109Sg = c5737ga.YFl();
        YFl<Float, Float> YFl = c5737ga.m56285Sg().YFl();
        this.f63110tN = YFl;
        yFl.YFl(YFl);
        YFl.YFl(this);
    }

    /* JADX INFO: renamed from: Sg */
    private static int m56243Sg(int i3, int i4) {
        int i5 = i3 / i4;
        return ((i3 ^ i4) >= 0 || i4 * i5 == i3) ? i5 : i5 - 1;
    }

    /* JADX INFO: renamed from: Sg */
    private pDU m56244Sg(pDU pdu) {
        List<com.bytedance.adsdk.p085Sg.p088tN.YFl> listM56311tN = pdu.m56311tN();
        boolean zM56310Sg = pdu.m56310Sg();
        int size = listM56311tN.size() - 1;
        int i3 = 0;
        while (size >= 0) {
            com.bytedance.adsdk.p085Sg.p088tN.YFl yFl = listM56311tN.get(size);
            com.bytedance.adsdk.p085Sg.p088tN.YFl yFl2 = listM56311tN.get(YFl(size - 1, listM56311tN.size()));
            PointF pointFM56333tN = (size != 0 || zM56310Sg) ? yFl2.m56333tN() : pdu.YFl();
            i3 = (((size != 0 || zM56310Sg) ? yFl2.m56331Sg() : pointFM56333tN).equals(pointFM56333tN) && yFl.YFl().equals(pointFM56333tN) && !(!pdu.m56310Sg() && size == 0 && size == listM56311tN.size() - 1)) ? i3 + 2 : i3 + 1;
            size--;
        }
        pDU pdu2 = this.AlY;
        if (pdu2 == null || pdu2.m56311tN().size() != i3) {
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 < i3; i4++) {
                arrayList.add(new com.bytedance.adsdk.p085Sg.p088tN.YFl());
            }
            this.AlY = new pDU(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.AlY.YFl(zM56310Sg);
        return this.AlY;
    }

    private static int YFl(int i3, int i4) {
        return i3 - (m56243Sg(i3, i4) * i4);
    }

    /* JADX INFO: renamed from: Sg */
    public YFl<Float, Float> m56245Sg() {
        return this.f63110tN;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5719qO
    public pDU YFl(pDU pdu) {
        boolean z2;
        List<com.bytedance.adsdk.p085Sg.p088tN.YFl> listM56311tN = pdu.m56311tN();
        if (listM56311tN.size() <= 2) {
            return pdu;
        }
        float fFloatValue = this.f63110tN.DSW().floatValue();
        if (fFloatValue == 0.0f) {
            return pdu;
        }
        pDU pduM56244Sg = m56244Sg(pdu);
        pduM56244Sg.YFl(pdu.YFl().x, pdu.YFl().y);
        List<com.bytedance.adsdk.p085Sg.p088tN.YFl> listM56311tN2 = pduM56244Sg.m56311tN();
        boolean zM56310Sg = pdu.m56310Sg();
        int i3 = 0;
        int i4 = 0;
        while (i3 < listM56311tN.size()) {
            com.bytedance.adsdk.p085Sg.p088tN.YFl yFl = listM56311tN.get(i3);
            com.bytedance.adsdk.p085Sg.p088tN.YFl yFl2 = listM56311tN.get(YFl(i3 - 1, listM56311tN.size()));
            com.bytedance.adsdk.p085Sg.p088tN.YFl yFl3 = listM56311tN.get(YFl(i3 - 2, listM56311tN.size()));
            PointF pointFM56333tN = (i3 != 0 || zM56310Sg) ? yFl2.m56333tN() : pdu.YFl();
            PointF pointFM56331Sg = (i3 != 0 || zM56310Sg) ? yFl2.m56331Sg() : pointFM56333tN;
            PointF pointFYFl = yFl.YFl();
            PointF pointFM56333tN2 = yFl3.m56333tN();
            PointF pointFM56333tN3 = yFl.m56333tN();
            if (!pdu.m56310Sg() && i3 == 0) {
                z2 = i3 == listM56311tN.size() + (-1);
            }
            if (pointFM56331Sg.equals(pointFM56333tN) && pointFYFl.equals(pointFM56333tN) && !z2) {
                float f3 = pointFM56333tN.x;
                float f4 = f3 - pointFM56333tN2.x;
                float f5 = pointFM56333tN.y;
                float f6 = f5 - pointFM56333tN2.y;
                float f7 = pointFM56333tN3.x - f3;
                float f8 = pointFM56333tN3.y - f5;
                float fHypot = (float) Math.hypot(f4, f6);
                float fHypot2 = (float) Math.hypot(f7, f8);
                float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                float f9 = pointFM56333tN.x;
                float f10 = ((pointFM56333tN2.x - f9) * fMin) + f9;
                float f11 = pointFM56333tN.y;
                float f12 = ((pointFM56333tN2.y - f11) * fMin) + f11;
                float f13 = ((pointFM56333tN3.x - f9) * fMin2) + f9;
                float f14 = ((pointFM56333tN3.y - f11) * fMin2) + f11;
                float f15 = f10 - ((f10 - f9) * 0.5519f);
                float f16 = f12 - ((f12 - f11) * 0.5519f);
                float f17 = f13 - ((f13 - f9) * 0.5519f);
                float f18 = f14 - ((f14 - f11) * 0.5519f);
                com.bytedance.adsdk.p085Sg.p088tN.YFl yFl4 = listM56311tN2.get(YFl(i4 - 1, listM56311tN2.size()));
                com.bytedance.adsdk.p085Sg.p088tN.YFl yFl5 = listM56311tN2.get(i4);
                yFl4.m56332Sg(f10, f12);
                yFl4.m56334tN(f10, f12);
                if (i3 == 0) {
                    pduM56244Sg.YFl(f10, f12);
                }
                yFl5.YFl(f15, f16);
                com.bytedance.adsdk.p085Sg.p088tN.YFl yFl6 = listM56311tN2.get(i4 + 1);
                yFl5.m56332Sg(f17, f18);
                yFl5.m56334tN(f13, f14);
                yFl6.YFl(f13, f14);
                i4 += 2;
            } else {
                com.bytedance.adsdk.p085Sg.p088tN.YFl yFl7 = listM56311tN2.get(YFl(i4 - 1, listM56311tN2.size()));
                com.bytedance.adsdk.p085Sg.p088tN.YFl yFl8 = listM56311tN2.get(i4);
                yFl7.m56332Sg(yFl2.m56331Sg().x, yFl2.m56331Sg().y);
                yFl7.m56334tN(yFl2.m56333tN().x, yFl2.m56333tN().y);
                yFl8.YFl(yFl.YFl().x, yFl.YFl().y);
                i4++;
            }
            i3++;
            listM56311tN = listM56311tN;
        }
        return pduM56244Sg;
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl
    public void YFl() {
        this.YFl.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN
    public void YFl(List<InterfaceC5720tN> list, List<InterfaceC5720tN> list2) {
    }
}
