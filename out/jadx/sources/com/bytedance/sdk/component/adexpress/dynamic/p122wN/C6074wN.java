package com.bytedance.sdk.component.adexpress.dynamic.p122wN;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6001Sg;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6004vc;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.NjR;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.wN.wN */
/* JADX INFO: loaded from: classes3.dex */
public class C6074wN {
    private YFl AlY;

    /* JADX INFO: renamed from: Sg */
    protected C6069Sg f64436Sg;
    public C6001Sg YFl;

    /* JADX INFO: renamed from: tN */
    private qsH f64437tN;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.wN.wN$YFl */
    static class YFl {

        /* JADX INFO: renamed from: Sg */
        float f64438Sg;
        float YFl;

        /* JADX INFO: renamed from: tN */
        float f64439tN;

        YFl() {
        }
    }

    public C6074wN(double d3, int i3, double d4, String str, C5982GA c5982ga) {
        this.f64436Sg = new C6069Sg(d3, i3, d4, str, c5982ga);
    }

    private NjR YFl(C6001Sg c6001Sg, C6004vc c6004vc, float f3, float f4) {
        float f5;
        float f6;
        float f7 = c6001Sg.YFl;
        float f8 = c6001Sg.f64178Sg;
        float fDjU = c6004vc.DjU();
        float fM57259rE = c6004vc.m57259rE();
        float fM57216YP = c6004vc.m57216YP();
        float fAfY = c6004vc.AfY();
        boolean zHjb = c6004vc.Hjb();
        boolean zM57224dd = c6004vc.m57224dd();
        boolean zM57242lL = c6004vc.m57242lL();
        boolean zM57287zz = c6004vc.m57287zz();
        String strM57233ib = c6004vc.m57233ib();
        float f9 = c6001Sg.f64180tN;
        float f10 = c6001Sg.AlY;
        if (TextUtils.equals(strM57233ib, "0")) {
            if (zHjb) {
                f7 = c6001Sg.YFl + fDjU;
            } else if (zM57224dd) {
                f7 = ((c6001Sg.YFl + f9) - fM57216YP) - f3;
            }
            if (zM57242lL) {
                f6 = c6001Sg.f64178Sg;
                f8 = f6 + fM57259rE;
            } else if (zM57287zz) {
                f5 = c6001Sg.f64178Sg;
                f8 = ((f5 + f10) - fAfY) - f4;
            }
        } else if (TextUtils.equals(strM57233ib, "1")) {
            f7 = c6001Sg.YFl + ((f9 - f3) / 2.0f);
            if (zM57242lL) {
                f6 = c6001Sg.f64178Sg;
                f8 = f6 + fM57259rE;
            } else if (zM57287zz) {
                f5 = c6001Sg.f64178Sg;
                f8 = ((f5 + f10) - fAfY) - f4;
            }
        } else if (TextUtils.equals(strM57233ib, "2")) {
            f8 = c6001Sg.f64178Sg + ((f10 - f4) / 2.0f);
            if (zHjb) {
                f7 = c6001Sg.YFl + fDjU;
            } else if (zM57224dd) {
                f7 = ((c6001Sg.YFl + f9) - fM57216YP) - f3;
            }
        } else if (TextUtils.equals(strM57233ib, "3")) {
            f7 = c6001Sg.YFl + ((f9 - f3) / 2.0f);
            f8 = c6001Sg.f64178Sg + ((f10 - f4) / 2.0f);
        }
        return new NjR(f7, f8);
    }

    private NjR YFl(C6004vc c6004vc, C6069Sg.tN tNVar, C6069Sg.tN tNVar2) {
        float fDjU = c6004vc.DjU();
        float fM57259rE = c6004vc.m57259rE();
        float fM57216YP = c6004vc.m57216YP();
        float fAfY = c6004vc.AfY();
        boolean zHjb = c6004vc.Hjb();
        boolean zM57224dd = c6004vc.m57224dd();
        boolean zM57242lL = c6004vc.m57242lL();
        boolean zM57287zz = c6004vc.m57287zz();
        if (!zHjb) {
            if (zM57224dd) {
                float f3 = this.AlY.YFl;
                fDjU = ((f3 != 0.0f ? Math.min(f3, tNVar.YFl) : tNVar.YFl) - fM57216YP) - tNVar2.YFl;
            } else {
                fDjU = 0.0f;
            }
        }
        if (!zM57242lL) {
            if (zM57287zz) {
                float f4 = this.AlY.f64438Sg;
                if (f4 == 0.0f) {
                    f4 = tNVar.f64428Sg;
                }
                fM57259rE = (f4 - fAfY) - tNVar2.f64428Sg;
            } else {
                fM57259rE = 0.0f;
            }
        }
        return new NjR(fDjU, fM57259rE);
    }

    /* JADX WARN: Code duplicated, block: B:136:0x031e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:90:0x01fb  */
    public C6001Sg YFl(C6001Sg c6001Sg, float f3) {
        float fYFl;
        float fYFl2;
        float f4;
        float f5;
        float fYFl3;
        float fYFl4;
        C6001Sg c6001Sg2;
        NjR njRYFl;
        float f6;
        NjR njR;
        C6069Sg.tN tNVarYFl;
        C6069Sg.tN tNVarYFl2;
        C6001Sg c6001Sg3 = c6001Sg;
        qsH qsh = c6001Sg3.f64181vc;
        if (qsh == null) {
            return c6001Sg3;
        }
        qsh.wXo();
        List<List<qsH>> listM57166lG = qsh.m57166lG();
        if (listM57166lG == null || listM57166lG.size() <= 0) {
            return c6001Sg3;
        }
        C6004vc c6004vcM57294wN = qsh.m57167nc().m57294wN();
        float fM57238lG = c6004vcM57294wN.m57238lG();
        float fRkt = c6004vcM57294wN.rkt();
        float fPDU = c6004vcM57294wN.pDU();
        float fM57181EH = c6004vcM57294wN.m57181EH();
        float fYoT = c6004vcM57294wN.YoT();
        String strM57218ZU = c6004vcM57294wN.m57218ZU();
        String strBPI = c6004vcM57294wN.BPI();
        float f7 = c6001Sg3.YFl + fM57181EH;
        float f8 = c6001Sg3.f64178Sg + fM57238lG;
        float f9 = fYoT * 2.0f;
        float f10 = ((c6001Sg3.f64180tN - fM57181EH) - fRkt) - f9;
        float f11 = ((c6001Sg3.AlY - fM57238lG) - fPDU) - f9;
        NjR njR2 = new NjR(f7, f8);
        if (c6001Sg3.DSW == null) {
            c6001Sg3.DSW = new ArrayList();
        }
        Iterator<List<qsH>> it = listM57166lG.iterator();
        float f12 = 0.0f;
        while (it.hasNext()) {
            C6069Sg.tN tNVarYFl3 = this.f64436Sg.YFl(it.next());
            if (tNVarYFl3 != null) {
                f12 += tNVarYFl3.f64428Sg;
            }
        }
        String str = "space-between";
        String str2 = "space-around";
        if (f12 >= f11) {
            fYFl = 0.0f;
            fYFl2 = 0.0f;
        } else {
            if (TextUtils.equals(strBPI, TtmlNode.CENTER)) {
                fYFl2 = (f11 - f12) / 2.0f;
            } else if (TextUtils.equals(strBPI, "flex-end")) {
                fYFl2 = f11 - f12;
            } else if (TextUtils.equals(strBPI, "space-around")) {
                fYFl2 = C6071nc.YFl((f11 - f12) / (listM57166lG.size() + 1));
                fYFl = fYFl2;
            } else {
                if (!TextUtils.equals(strBPI, "space-between") || listM57166lG.size() <= 1) {
                    fYFl = 0.0f;
                } else {
                    fYFl = C6071nc.YFl((f11 - f12) / (listM57166lG.size() - 1));
                }
                fYFl2 = 0.0f;
            }
            fYFl = 0.0f;
        }
        njR2.f64177Sg += fYFl2;
        float f13 = f3;
        int i3 = 0;
        while (i3 < listM57166lG.size()) {
            List<qsH> list = listM57166lG.get(i3);
            i3++;
            List<List<qsH>> list2 = listM57166lG;
            if (i3 >= c6001Sg3.DSW.size()) {
                int size = (i3 - c6001Sg3.DSW.size()) + 1;
                int i4 = 0;
                while (i4 < size) {
                    c6001Sg3.DSW.add(new ArrayList());
                    i4++;
                    size = size;
                    fYFl = fYFl;
                }
                f4 = fYFl;
            } else {
                f4 = fYFl;
            }
            Iterator<qsH> it2 = list.iterator();
            float f14 = 0.0f;
            while (true) {
                f5 = f7;
                if (!it2.hasNext()) {
                    break;
                }
                qsH next = it2.next();
                C6004vc c6004vcM57294wN2 = next.m57167nc().m57294wN();
                String strDXO = c6004vcM57294wN2.dXO();
                Iterator<qsH> it3 = it2;
                int iM57267tQ = c6004vcM57294wN2.m57267tQ();
                if (!TextUtils.equals(strDXO, "flex") && iM57267tQ != 1 && iM57267tQ != 2 && (tNVarYFl2 = this.f64436Sg.YFl(next)) != null) {
                    f14 += tNVarYFl2.YFl;
                }
                f7 = f5;
                it2 = it3;
            }
            float fMax = Math.max(f10 - f14, 0.0f);
            Iterator<qsH> it4 = list.iterator();
            float f15 = 0.0f;
            while (it4.hasNext()) {
                qsH next2 = it4.next();
                C6004vc c6004vcM57294wN3 = next2.m57167nc().m57294wN();
                Iterator<qsH> it5 = it4;
                if (c6004vcM57294wN3.m57267tQ() != 1 && c6004vcM57294wN3.m57267tQ() != 2 && (tNVarYFl = this.f64436Sg.YFl(next2)) != null) {
                    f15 += tNVarYFl.YFl;
                }
                it4 = it5;
            }
            if (f15 >= f10) {
                fYFl3 = 0.0f;
                fYFl4 = 0.0f;
            } else {
                if (TextUtils.equals(strM57218ZU, TtmlNode.CENTER)) {
                    fYFl3 = (f10 - f15) / 2.0f;
                } else if (TextUtils.equals(strM57218ZU, "flex-end")) {
                    fYFl3 = f10 - f15;
                } else if (TextUtils.equals(strM57218ZU, str2)) {
                    fYFl3 = C6071nc.YFl((f10 - f15) / (list.size() + 1));
                    fYFl4 = fYFl3;
                } else if (!TextUtils.equals(strM57218ZU, str) || list.size() <= 1) {
                    fYFl3 = 0.0f;
                } else {
                    fYFl4 = C6071nc.YFl((f10 - f15) / (list.size() - 1.0f));
                    fYFl3 = 0.0f;
                }
                fYFl4 = 0.0f;
            }
            njR2.YFl += fYFl3;
            Iterator<qsH> it6 = list.iterator();
            float fMax2 = 0.0f;
            while (it6.hasNext()) {
                qsH next3 = it6.next();
                String str3 = str;
                float f16 = this.f64436Sg.YFl(next3) != null ? this.f64436Sg.YFl(next3).f64428Sg : 0.0f;
                C6004vc c6004vcM57294wN4 = next3.m57167nc().m57294wN();
                Iterator<qsH> it7 = it6;
                fMax2 = Math.max(fMax2, (c6004vcM57294wN4.m57267tQ() == 1 || c6004vcM57294wN4.m57267tQ() == 2) ? 0.0f : f16);
                str = str3;
                it6 = it7;
            }
            String str4 = str;
            Iterator<qsH> it8 = list.iterator();
            float f17 = f13;
            while (it8.hasNext()) {
                qsH next4 = it8.next();
                Iterator<qsH> it9 = it8;
                C6069Sg.tN tNVarYFl4 = this.f64436Sg.YFl(next4);
                float f18 = f17;
                C6004vc c6004vcM57294wN5 = next4.m57167nc().m57294wN();
                float f19 = f10;
                float fFIu = c6004vcM57294wN5.fIu();
                String str5 = str2;
                float fDGX = c6004vcM57294wN5.dGX();
                String str6 = strM57218ZU;
                float fM57232iY = c6004vcM57294wN5.m57232iY();
                float f20 = fYFl4;
                float fM57179Bh = c6004vcM57294wN5.m57179Bh();
                NjR njR3 = njR2;
                float f21 = tNVarYFl4 == null ? 0.0f : tNVarYFl4.YFl;
                float f22 = tNVarYFl4 == null ? 0.0f : tNVarYFl4.f64428Sg;
                qsH qsh2 = qsh;
                float f23 = TextUtils.equals(qsh.m57169tN(), "root") ? i3 : f18;
                int i5 = i3;
                if (c6004vcM57294wN5.m57267tQ() == 1) {
                    c6001Sg2 = c6001Sg;
                    njRYFl = YFl(c6001Sg2, c6004vcM57294wN5, (f21 - fDGX) - fM57179Bh, (f22 - fFIu) - fM57232iY);
                } else {
                    c6001Sg2 = c6001Sg;
                    njRYFl = njR3;
                }
                NjR njRYFl2 = c6004vcM57294wN5.m57267tQ() == 2 ? YFl(c6004vcM57294wN5, this.f64436Sg.YFl(this.f64437tN), new C6069Sg.tN((f21 - fDGX) - fM57179Bh, (f22 - fFIu) - fM57232iY)) : njRYFl;
                String strM57236kA = c6004vcM57294wN.m57236kA();
                if (fMax2 > f22 && !TextUtils.equals(strM57236kA, "flex-start")) {
                    strM57236kA.hashCode();
                    if (strM57236kA.equals(TtmlNode.CENTER)) {
                        f6 = (fMax2 - f22) / 2.0f;
                    } else {
                        f6 = !strM57236kA.equals("flex-end") ? 0.0f : fMax2 - f22;
                    }
                }
                C6001Sg c6001Sg4 = new C6001Sg();
                c6001Sg4.YFl = njRYFl2.YFl + fM57179Bh;
                c6001Sg4.f64178Sg = njRYFl2.f64177Sg + fFIu + f6;
                c6001Sg4.f64180tN = (f21 - fDGX) - fM57179Bh;
                c6001Sg4.AlY = (f22 - fFIu) - fM57232iY;
                c6001Sg4.f64182wN = c6001Sg2.f64182wN + "." + next4.m57169tN();
                c6001Sg4.qsH = c6001Sg2;
                c6001Sg4.f64181vc = next4;
                float f24 = fMax;
                c6001Sg4.NjR = f24;
                list = list;
                c6001Sg4.f64179nc = list;
                next4.m57170tN(c6001Sg4.YFl);
                c6001Sg4.f64181vc.AlY(c6001Sg4.f64178Sg);
                c6001Sg4.f64181vc.m57175wN(c6001Sg4.f64180tN);
                c6001Sg4.f64181vc.m57173vc(c6001Sg4.AlY);
                float f25 = f23;
                i3 = i5;
                c6001Sg2.DSW.get(i3).add(YFl(c6001Sg4, f25));
                if (c6004vcM57294wN5.m57267tQ() == 1) {
                    njR = njR3;
                } else if (c6004vcM57294wN5.m57267tQ() != 2) {
                    njR = njR3;
                    njR.YFl += f21 + f20;
                } else {
                    njR = njR3;
                }
                njR2 = njR;
                f10 = f19;
                str2 = str5;
                strM57218ZU = str6;
                fYFl4 = f20;
                qsh = qsh2;
                f17 = f25;
                fMax = f24;
                it8 = it9;
            }
            float f26 = f17;
            NjR njR4 = njR2;
            f7 = f5;
            njR4.YFl = f7;
            njR4.f64177Sg += fMax2 + f4;
            c6001Sg3 = c6001Sg;
            str = str4;
            listM57166lG = list2;
            fYFl = f4;
            f13 = f26;
            str2 = str2;
            qsh = qsh;
        }
        return c6001Sg3;
    }

    public void YFl() {
        this.f64436Sg.YFl();
    }

    public void YFl(C6001Sg c6001Sg) {
        if (c6001Sg == null) {
            return;
        }
        c6001Sg.f64181vc.m57167nc().m57288Sg();
        List<List<C6001Sg>> list = c6001Sg.DSW;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (List<C6001Sg> list2 : list) {
            if (list2 != null && list2.size() > 0) {
                Iterator<C6001Sg> it = list2.iterator();
                while (it.hasNext()) {
                    YFl(it.next());
                }
            }
        }
    }

    public void YFl(qsH qsh, float f3, float f4) {
        if (qsh != null) {
            this.f64437tN = qsh;
        }
        qsH qsh2 = this.f64437tN;
        float fQsH = qsh2.qsH();
        float fNjR = qsh2.NjR();
        float f5 = TextUtils.equals(qsh2.m57167nc().m57294wN().m57191Ga(), "fixed") ? fNjR : 65536.0f;
        this.f64436Sg.YFl();
        this.f64436Sg.m57341tN(qsh2, fQsH, f5);
        C6069Sg.tN tNVarYFl = this.f64436Sg.YFl(qsh2);
        C6001Sg c6001Sg = new C6001Sg();
        c6001Sg.YFl = f3;
        c6001Sg.f64178Sg = f4;
        if (tNVarYFl != null) {
            fQsH = tNVarYFl.YFl;
        }
        c6001Sg.f64180tN = fQsH;
        if (tNVarYFl != null) {
            fNjR = tNVarYFl.f64428Sg;
        }
        c6001Sg.AlY = fNjR;
        c6001Sg.f64182wN = "root";
        c6001Sg.NjR = 1280.0f;
        c6001Sg.f64181vc = qsh2;
        qsh2.m57170tN(f3);
        c6001Sg.f64181vc.AlY(c6001Sg.f64178Sg);
        c6001Sg.f64181vc.m57175wN(c6001Sg.f64180tN);
        c6001Sg.f64181vc.m57173vc(c6001Sg.AlY);
        C6001Sg c6001SgYFl = YFl(c6001Sg, 0.0f);
        this.YFl = c6001SgYFl;
        YFl(c6001SgYFl);
    }

    public void YFl(YFl yFl) {
        this.AlY = yFl;
    }
}
