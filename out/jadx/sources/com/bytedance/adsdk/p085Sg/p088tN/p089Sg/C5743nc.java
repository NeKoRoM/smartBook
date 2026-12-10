package com.bytedance.adsdk.p085Sg.p088tN.p089Sg;

import android.graphics.PointF;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN;
import com.bytedance.adsdk.p085Sg.YFl.YFl.pDU;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.Sg.nc */
/* JADX INFO: loaded from: classes10.dex */
public class C5743nc implements InterfaceC5745tN {
    private final InterfaceC5748GA<PointF, PointF> AlY;
    private final C5749Sg DSW;
    private final C5749Sg NjR;

    /* JADX INFO: renamed from: Sg */
    private final YFl f63220Sg;
    private final String YFl;

    /* JADX INFO: renamed from: eT */
    private final boolean f63221eT;

    /* JADX INFO: renamed from: nc */
    private final boolean f63222nc;
    private final C5749Sg qsH;

    /* JADX INFO: renamed from: tN */
    private final C5749Sg f63223tN;

    /* JADX INFO: renamed from: vc */
    private final C5749Sg f63224vc;

    /* JADX INFO: renamed from: wN */
    private final C5749Sg f63225wN;

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.Sg.nc$YFl */
    /* JADX INFO: loaded from: classes7.dex */
    public enum YFl {
        STAR(1),
        POLYGON(2);


        /* JADX INFO: renamed from: tN */
        private final int f63227tN;

        YFl(int i3) {
            this.f63227tN = i3;
        }

        public static YFl YFl(int i3) {
            for (YFl yFl : values()) {
                if (yFl.f63227tN == i3) {
                    return yFl;
                }
            }
            return null;
        }
    }

    public C5743nc(String str, YFl yFl, C5749Sg c5749Sg, InterfaceC5748GA<PointF, PointF> interfaceC5748GA, C5749Sg c5749Sg2, C5749Sg c5749Sg3, C5749Sg c5749Sg4, C5749Sg c5749Sg5, C5749Sg c5749Sg6, boolean z2, boolean z3) {
        this.YFl = str;
        this.f63220Sg = yFl;
        this.f63223tN = c5749Sg;
        this.AlY = interfaceC5748GA;
        this.f63225wN = c5749Sg2;
        this.f63224vc = c5749Sg3;
        this.DSW = c5749Sg4;
        this.qsH = c5749Sg5;
        this.NjR = c5749Sg6;
        this.f63222nc = z2;
        this.f63221eT = z3;
    }

    public InterfaceC5748GA<PointF, PointF> AlY() {
        return this.AlY;
    }

    public C5749Sg DSW() {
        return this.DSW;
    }

    public C5749Sg NjR() {
        return this.NjR;
    }

    /* JADX INFO: renamed from: Sg */
    public YFl m56304Sg() {
        return this.f63220Sg;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN
    public InterfaceC5720tN YFl(NjR njR, DSW dsw, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl) {
        return new pDU(njR, yFl, this);
    }

    public String YFl() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: eT */
    public boolean m56305eT() {
        return this.f63221eT;
    }

    /* JADX INFO: renamed from: nc */
    public boolean m56306nc() {
        return this.f63222nc;
    }

    public C5749Sg qsH() {
        return this.qsH;
    }

    /* JADX INFO: renamed from: tN */
    public C5749Sg m56307tN() {
        return this.f63223tN;
    }

    /* JADX INFO: renamed from: vc */
    public C5749Sg m56308vc() {
        return this.f63224vc;
    }

    /* JADX INFO: renamed from: wN */
    public C5749Sg m56309wN() {
        return this.f63225wN;
    }
}
