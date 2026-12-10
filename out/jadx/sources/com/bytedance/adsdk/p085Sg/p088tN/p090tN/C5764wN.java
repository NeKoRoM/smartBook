package com.bytedance.adsdk.p085Sg.p088tN.p090tN;

import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5750eT;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5751nc;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.YoT;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.qsH;
import com.bytedance.adsdk.p085Sg.p092wN.C5788nc;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.tN.wN */
/* JADX INFO: loaded from: classes.dex */
public class C5764wN {
    private final long AlY;
    private final String DSW;

    /* JADX INFO: renamed from: EH */
    private final float f63303EH;

    /* JADX INFO: renamed from: GA */
    private final float f63304GA;

    /* JADX INFO: renamed from: Ne */
    private final boolean f63305Ne;
    private final YoT NjR;

    /* JADX INFO: renamed from: Sg */
    private final DSW f63306Sg;
    private final com.bytedance.adsdk.p085Sg.p088tN.p089Sg.YFl VOe;
    private final C5750eT Wwa;
    private final List<InterfaceC5745tN> YFl;
    private final int YoT;
    private final List<com.bytedance.adsdk.p085Sg.DSW.YFl<Float>> aIu;

    /* JADX INFO: renamed from: bZ */
    private final C5788nc f63307bZ;

    /* JADX INFO: renamed from: eT */
    private final int f63308eT;

    /* JADX INFO: renamed from: lG */
    private final C5751nc f63309lG;

    /* JADX INFO: renamed from: nc */
    private final int f63310nc;
    private final float pDU;

    /* JADX INFO: renamed from: qO */
    private final C5749Sg f63311qO;
    private final List<qsH> qsH;
    private final float rkt;

    /* JADX INFO: renamed from: tN */
    private final String f63312tN;

    /* JADX INFO: renamed from: vc */
    private final long f63313vc;

    /* JADX INFO: renamed from: wN */
    private final YFl f63314wN;
    private final Sg wXo;

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.tN.wN$Sg */
    /* JADX INFO: loaded from: classes12.dex */
    public enum Sg {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.tN.wN$YFl */
    /* JADX INFO: loaded from: classes13.dex */
    public enum YFl {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public C5764wN(List<InterfaceC5745tN> list, DSW dsw, String str, long j3, YFl yFl, long j4, String str2, List<qsH> list2, YoT yoT, int i3, int i4, int i5, float f3, float f4, float f5, float f6, C5751nc c5751nc, C5750eT c5750eT, List<com.bytedance.adsdk.p085Sg.DSW.YFl<Float>> list3, Sg sg, C5749Sg c5749Sg, boolean z2, com.bytedance.adsdk.p085Sg.p088tN.p089Sg.YFl yFl2, C5788nc c5788nc) {
        this.YFl = list;
        this.f63306Sg = dsw;
        this.f63312tN = str;
        this.AlY = j3;
        this.f63314wN = yFl;
        this.f63313vc = j4;
        this.DSW = str2;
        this.qsH = list2;
        this.NjR = yoT;
        this.f63310nc = i3;
        this.f63308eT = i4;
        this.YoT = i5;
        this.f63304GA = f3;
        this.pDU = f4;
        this.f63303EH = f5;
        this.rkt = f6;
        this.f63309lG = c5751nc;
        this.Wwa = c5750eT;
        this.aIu = list3;
        this.wXo = sg;
        this.f63311qO = c5749Sg;
        this.f63305Ne = z2;
        this.VOe = yFl2;
        this.f63307bZ = c5788nc;
    }

    List<com.bytedance.adsdk.p085Sg.DSW.YFl<Float>> AlY() {
        return this.aIu;
    }

    public String DSW() {
        return this.DSW;
    }

    /* JADX INFO: renamed from: EH */
    YoT m56367EH() {
        return this.NjR;
    }

    /* JADX INFO: renamed from: GA */
    long m56368GA() {
        return this.f63313vc;
    }

    /* JADX INFO: renamed from: Ne */
    public boolean m56369Ne() {
        return this.f63305Ne;
    }

    float NjR() {
        return this.rkt;
    }

    /* JADX INFO: renamed from: Sg */
    float m56370Sg() {
        return this.f63304GA;
    }

    public com.bytedance.adsdk.p085Sg.p088tN.p089Sg.YFl VOe() {
        return this.VOe;
    }

    int Wwa() {
        return this.f63310nc;
    }

    DSW YFl() {
        return this.f63306Sg;
    }

    public String YFl(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(m56377vc());
        sb.append("\n");
        C5764wN c5764wNYFl = this.f63306Sg.YFl(m56368GA());
        if (c5764wNYFl != null) {
            sb.append("\t\tParents: ");
            sb.append(c5764wNYFl.m56377vc());
            C5764wN c5764wNYFl2 = this.f63306Sg.YFl(c5764wNYFl.m56368GA());
            while (c5764wNYFl2 != null) {
                sb.append("->");
                sb.append(c5764wNYFl2.m56377vc());
                c5764wNYFl2 = this.f63306Sg.YFl(c5764wNYFl2.m56368GA());
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!m56374nc().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(m56374nc().size());
            sb.append("\n");
        }
        if (Wwa() != 0 && m56373lG() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(Wwa()), Integer.valueOf(m56373lG()), Integer.valueOf(rkt())));
        }
        if (!this.YFl.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (InterfaceC5745tN interfaceC5745tN : this.YFl) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(interfaceC5745tN);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    Sg YoT() {
        return this.wXo;
    }

    C5750eT aIu() {
        return this.Wwa;
    }

    /* JADX INFO: renamed from: bZ */
    public C5788nc m56371bZ() {
        return this.f63307bZ;
    }

    /* JADX INFO: renamed from: eT */
    public YFl m56372eT() {
        return this.f63314wN;
    }

    /* JADX INFO: renamed from: lG */
    int m56373lG() {
        return this.f63308eT;
    }

    /* JADX INFO: renamed from: nc */
    List<qsH> m56374nc() {
        return this.qsH;
    }

    List<InterfaceC5745tN> pDU() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: qO */
    C5751nc m56375qO() {
        return this.f63309lG;
    }

    float qsH() {
        return this.f63303EH;
    }

    int rkt() {
        return this.YoT;
    }

    /* JADX INFO: renamed from: tN */
    float m56376tN() {
        return this.pDU / this.f63306Sg.m56148lG();
    }

    public String toString() {
        return YFl("");
    }

    /* JADX INFO: renamed from: vc */
    public String m56377vc() {
        return this.f63312tN;
    }

    /* JADX INFO: renamed from: wN */
    public long m56378wN() {
        return this.AlY;
    }

    C5749Sg wXo() {
        return this.f63311qO;
    }
}
