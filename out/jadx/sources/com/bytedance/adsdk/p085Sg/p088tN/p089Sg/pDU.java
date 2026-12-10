package com.bytedance.adsdk.p085Sg.p088tN.p089Sg;

import android.graphics.PointF;
import com.bytedance.adsdk.p085Sg.p088tN.YFl;
import com.bytedance.adsdk.p085Sg.p091vc.C5771wN;
import com.bytedance.component.sdk.annotation.FloatRange;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class pDU {

    /* JADX INFO: renamed from: Sg */
    private PointF f63228Sg;
    private final List<YFl> YFl;

    /* JADX INFO: renamed from: tN */
    private boolean f63229tN;

    public pDU() {
        this.YFl = new ArrayList();
    }

    public pDU(PointF pointF, boolean z2, List<YFl> list) {
        this.f63228Sg = pointF;
        this.f63229tN = z2;
        this.YFl = new ArrayList(list);
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m56310Sg() {
        return this.f63229tN;
    }

    public PointF YFl() {
        return this.f63228Sg;
    }

    public void YFl(float f3, float f4) {
        if (this.f63228Sg == null) {
            this.f63228Sg = new PointF();
        }
        this.f63228Sg.set(f3, f4);
    }

    public void YFl(pDU pdu, pDU pdu2, @FloatRange(from = 0.0d, to = 1.0d) float f3) {
        if (this.f63228Sg == null) {
            this.f63228Sg = new PointF();
        }
        this.f63229tN = pdu.m56310Sg() || pdu2.m56310Sg();
        if (pdu.m56311tN().size() != pdu2.m56311tN().size()) {
            pdu.m56311tN().size();
            pdu2.m56311tN().size();
        }
        int iMin = Math.min(pdu.m56311tN().size(), pdu2.m56311tN().size());
        if (this.YFl.size() < iMin) {
            for (int size = this.YFl.size(); size < iMin; size++) {
                this.YFl.add(new YFl());
            }
        } else if (this.YFl.size() > iMin) {
            for (int size2 = this.YFl.size() - 1; size2 >= iMin; size2--) {
                List<YFl> list = this.YFl;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFYFl = pdu.YFl();
        PointF pointFYFl2 = pdu2.YFl();
        YFl(C5771wN.YFl(pointFYFl.x, pointFYFl2.x, f3), C5771wN.YFl(pointFYFl.y, pointFYFl2.y, f3));
        for (int size3 = this.YFl.size() - 1; size3 >= 0; size3--) {
            YFl yFl = pdu.m56311tN().get(size3);
            YFl yFl2 = pdu2.m56311tN().get(size3);
            PointF pointFYFl3 = yFl.YFl();
            PointF pointFM56331Sg = yFl.m56331Sg();
            PointF pointFM56333tN = yFl.m56333tN();
            PointF pointFYFl4 = yFl2.YFl();
            PointF pointFM56331Sg2 = yFl2.m56331Sg();
            PointF pointFM56333tN2 = yFl2.m56333tN();
            this.YFl.get(size3).YFl(C5771wN.YFl(pointFYFl3.x, pointFYFl4.x, f3), C5771wN.YFl(pointFYFl3.y, pointFYFl4.y, f3));
            this.YFl.get(size3).m56332Sg(C5771wN.YFl(pointFM56331Sg.x, pointFM56331Sg2.x, f3), C5771wN.YFl(pointFM56331Sg.y, pointFM56331Sg2.y, f3));
            this.YFl.get(size3).m56334tN(C5771wN.YFl(pointFM56333tN.x, pointFM56333tN2.x, f3), C5771wN.YFl(pointFM56333tN.y, pointFM56333tN2.y, f3));
        }
    }

    public void YFl(boolean z2) {
        this.f63229tN = z2;
    }

    /* JADX INFO: renamed from: tN */
    public List<YFl> m56311tN() {
        return this.YFl;
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.YFl.size() + "closed=" + this.f63229tN + '}';
    }
}
