package com.bytedance.sdk.component.adexpress.dynamic.AlY;

import android.graphics.Color;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.p122wN.C6070eT;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class DSW {
    private C6004vc AlY;

    /* JADX INFO: renamed from: Sg */
    public String f64173Sg;
    public int YFl;

    /* JADX INFO: renamed from: tN */
    public JSONObject f64174tN;

    /* JADX INFO: renamed from: vc */
    private String f64175vc;

    /* JADX INFO: renamed from: wN */
    private C6005wN f64176wN;

    public DSW(C6005wN c6005wN) {
        this.f64176wN = c6005wN;
        this.YFl = c6005wN.YFl();
        this.f64173Sg = c6005wN.m57291tN();
        this.f64174tN = c6005wN.m57294wN().m57234in();
        this.f64175vc = c6005wN.AlY();
        if (com.bytedance.sdk.component.adexpress.AlY.m56890tN() == 1) {
            this.AlY = c6005wN.DSW();
        } else {
            this.AlY = c6005wN.m57294wN();
        }
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            this.AlY = c6005wN.m57294wN();
        }
    }

    private boolean AfY() {
        return (com.bytedance.sdk.component.adexpress.AlY.m56889Sg() && (this.f64176wN.m57288Sg().contains("logo-union") || this.f64176wN.m57288Sg().contains("logounion") || this.f64176wN.m57288Sg().contains("logoad"))) || "logo-union".equals(this.f64176wN.m57288Sg()) || "logounion".equals(this.f64176wN.m57288Sg()) || "logoad".equals(this.f64176wN.m57288Sg());
    }

    /* JADX INFO: renamed from: Sg */
    public static float[] m57084Sg(String str) {
        String[] strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(StringUtils.COMMA);
        return (strArrSplit == null || strArrSplit.length != 4) ? new float[]{0.0f, 0.0f, 0.0f, 0.0f} : new float[]{Float.parseFloat(strArrSplit[0]), Float.parseFloat(strArrSplit[1]), Float.parseFloat(strArrSplit[2]), Float.parseFloat(strArrSplit[3])};
    }

    public static int YFl(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str)) {
            return -16777216;
        }
        if (str.equals(C14170v8.h.f104156T)) {
            return 0;
        }
        if (str.charAt(0) == '#' && str.length() == 7) {
            return Color.parseColor(str);
        }
        if (str.charAt(0) == '#' && str.length() == 9) {
            return Color.parseColor(str);
        }
        if (str.startsWith("rgba") && (strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(StringUtils.COMMA)) != null) {
            try {
                if (strArrSplit.length == 4) {
                    return (((int) ((Float.parseFloat(strArrSplit[3]) * 255.0f) + 0.5f)) << 24) | (((int) Float.parseFloat(strArrSplit[0])) << 16) | (((int) Float.parseFloat(strArrSplit[1])) << 8) | ((int) Float.parseFloat(strArrSplit[2]));
                }
            } catch (NumberFormatException unused) {
                return 0;
            }
        }
        return -16777216;
    }

    /* JADX INFO: renamed from: kA */
    private boolean m57085kA() {
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.f64173Sg) && this.f64173Sg.contains("adx:")) || C6070eT.m57343Sg();
    }

    public int AlY() {
        return (int) this.AlY.rkt();
    }

    public String BPI() {
        return this.AlY.m57243lu();
    }

    /* JADX INFO: renamed from: Bh */
    public int m57086Bh() {
        return this.AlY.IXB();
    }

    /* JADX INFO: renamed from: Bn */
    public String m57087Bn() {
        return this.AlY.Gnp();
    }

    public double Cfr() {
        return this.AlY.qsH();
    }

    public String Cqy() {
        return this.AlY.Cfr();
    }

    public int DSW() {
        return YFl(this.AlY.m57198Ne());
    }

    public int DjU() {
        return this.AlY.Gmi();
    }

    /* JADX INFO: renamed from: EH */
    public float m57088EH() {
        return this.AlY.m57225eT();
    }

    /* JADX INFO: renamed from: GA */
    public double m57089GA() {
        if (this.YFl == 11) {
            try {
                double d3 = Double.parseDouble(this.f64173Sg);
                return !com.bytedance.sdk.component.adexpress.AlY.m56889Sg() ? (int) d3 : d3;
            } catch (NumberFormatException unused) {
            }
        }
        return -1.0d;
    }

    /* JADX INFO: renamed from: GS */
    public String m57090GS() {
        return this.AlY.m57247nc();
    }

    /* JADX INFO: renamed from: Ga */
    public int m57091Ga() {
        String strM57244mB = this.AlY.m57244mB();
        if ("skip-with-time-skip-btn".equals(this.f64176wN.m57288Sg()) || "skip".equals(this.f64176wN.m57288Sg()) || TextUtils.equals("skip-with-countdowns-skip-btn", this.f64176wN.m57288Sg())) {
            return 6;
        }
        if (!"skip-with-time-countdown".equals(this.f64176wN.m57288Sg()) && !"skip-with-time".equals(this.f64176wN.m57288Sg())) {
            if (this.YFl == 10 && TextUtils.equals(this.AlY.m57210UI(), "click")) {
                return 5;
            }
            if (AfY() && m57085kA()) {
                return 0;
            }
            if (AfY()) {
                return 7;
            }
            if ("feedback-dislike".equals(this.f64176wN.m57288Sg())) {
                return 3;
            }
            if (!TextUtils.isEmpty(strM57244mB) && !strM57244mB.equals("none")) {
                if (strM57244mB.equals("video") || (this.f64176wN.YFl() == 7 && TextUtils.equals(strM57244mB, "normal"))) {
                    return (com.bytedance.sdk.component.adexpress.AlY.m56889Sg() && this.f64176wN.m57294wN() != null && this.f64176wN.m57294wN().m57197Lx()) ? 11 : 4;
                }
                if (strM57244mB.equals("normal")) {
                    return 1;
                }
                return (strM57244mB.equals("creative") || "slide".equals(this.AlY.m57210UI())) ? 2 : 0;
            }
        }
        return 0;
    }

    public int Hjb() {
        return this.AlY.m57245mn();
    }

    /* JADX INFO: renamed from: Jc */
    public String m57092Jc() {
        return this.AlY.rog();
    }

    /* JADX INFO: renamed from: Ld */
    public boolean m57093Ld() {
        return this.AlY.m57281xg();
    }

    /* JADX INFO: renamed from: Ne */
    public boolean m57094Ne() {
        return this.AlY.m57285zG();
    }

    public int NjR() {
        int iQsH = qsH();
        if (iQsH == 4) {
            return 17;
        }
        return iQsH == 3 ? 8388613 : 8388611;
    }

    /* JADX INFO: renamed from: RX */
    public boolean m57095RX() {
        return this.AlY.m57188GA();
    }

    public int Sco() {
        return this.AlY.NjR();
    }

    /* JADX INFO: renamed from: Sg */
    public int m57096Sg() {
        return (int) this.AlY.m57238lG();
    }

    /* JADX INFO: renamed from: UI */
    public int m57097UI() {
        return this.AlY.m57211UT();
    }

    /* JADX INFO: renamed from: UT */
    public int m57098UT() {
        return this.AlY.m57222dU();
    }

    public String UZM() {
        return this.AlY.m57195LL();
    }

    /* JADX INFO: renamed from: VB */
    public String m57099VB() {
        return this.AlY.m57282yn();
    }

    public int VOe() {
        return this.AlY.m57237ko();
    }

    public int Vmj() {
        return this.AlY.m57178Af();
    }

    public int Wwa() {
        return this.AlY.JwO();
    }

    public int YFl() {
        return (int) this.AlY.pDU();
    }

    public void YFl(float f3) {
        this.AlY.YFl(f3);
    }

    public boolean YFl(int i3) {
        C6005wN c6005wN = this.f64176wN;
        if (c6005wN == null) {
            return false;
        }
        if (i3 == 1) {
            this.AlY = c6005wN.DSW();
        } else {
            this.AlY = c6005wN.m57294wN();
        }
        return this.AlY != null;
    }

    /* JADX INFO: renamed from: YI */
    public long m57100YI() {
        return this.AlY.toy();
    }

    /* JADX INFO: renamed from: YP */
    public boolean m57101YP() {
        return this.AlY.m57281xg();
    }

    public String YoT() {
        return this.f64175vc;
    }

    public int ZLB() {
        return this.AlY.ECi();
    }

    /* JADX INFO: renamed from: ZU */
    public int m57102ZU() {
        return this.AlY.ZLB();
    }

    public boolean aIu() {
        return this.AlY.m57258qf();
    }

    /* JADX INFO: renamed from: bZ */
    public String m57103bZ() {
        return this.AlY.m57244mB();
    }

    public int dGX() {
        return this.AlY.m57235jz();
    }

    public int dXO() {
        return YFl(this.AlY.VOe());
    }

    /* JADX INFO: renamed from: dd */
    public int m57104dd() {
        return this.AlY.m57283zB();
    }

    /* JADX INFO: renamed from: eT */
    public String m57105eT() {
        return this.YFl == 1 ? this.f64173Sg : "";
    }

    public int fIu() {
        return this.AlY.wqc();
    }

    /* JADX INFO: renamed from: hQ */
    public int m57106hQ() {
        return this.AlY.m57260tN();
    }

    /* JADX INFO: renamed from: iY */
    public int m57107iY() {
        return this.AlY.EAq();
    }

    /* JADX INFO: renamed from: ib */
    public String m57108ib() {
        return this.AlY.m57230hQ();
    }

    /* JADX INFO: renamed from: in */
    public String m57109in() {
        return this.AlY.agS();
    }

    /* JADX INFO: renamed from: ko */
    public int m57110ko() {
        return this.AlY.DSW();
    }

    /* JADX INFO: renamed from: lG */
    public float m57111lG() {
        return this.AlY.YoT();
    }

    /* JADX INFO: renamed from: lL */
    public double m57112lL() {
        return this.AlY.Sco();
    }

    /* JADX INFO: renamed from: lu */
    public String m57113lu() {
        return this.AlY.m57210UI();
    }

    /* JADX INFO: renamed from: mB */
    public boolean m57114mB() {
        return this.AlY.uGS();
    }

    /* JADX INFO: renamed from: mn */
    public int m57115mn() {
        return this.AlY.m57274wN();
    }

    /* JADX INFO: renamed from: nc */
    public String m57116nc() {
        int i3 = this.YFl;
        return (i3 == 2 || i3 == 13) ? this.f64173Sg : "";
    }

    public double pDU() {
        return this.AlY.m57255qO();
    }

    /* JADX INFO: renamed from: pq */
    public int m57117pq() {
        return this.AlY.m57203Sg();
    }

    /* JADX INFO: renamed from: qO */
    public int m57118qO() {
        return this.AlY.HVP();
    }

    public int qsH() {
        String strWXo = this.AlY.wXo();
        if (TtmlNode.LEFT.equals(strWXo)) {
            return 17;
        }
        if (TtmlNode.CENTER.equals(strWXo)) {
            return 4;
        }
        return TtmlNode.RIGHT.equals(strWXo) ? 3 : 2;
    }

    /* JADX INFO: renamed from: rE */
    public String m57119rE() {
        return this.AlY.UZM();
    }

    public int rkt() {
        return YFl(this.AlY.m57213YI());
    }

    /* JADX INFO: renamed from: tN */
    public int m57120tN() {
        return (int) this.AlY.m57181EH();
    }

    /* JADX INFO: renamed from: tQ */
    public boolean m57121tQ() {
        return this.AlY.m57254pq();
    }

    public boolean uGS() {
        return this.AlY.m57251ni();
    }

    /* JADX INFO: renamed from: vc */
    public String m57122vc() {
        if (this.YFl == 0) {
            return !TextUtils.isEmpty(this.f64173Sg) ? this.f64173Sg : this.f64174tN.optString(com.bytedance.sdk.component.adexpress.AlY.qsH.m56897tN(com.bytedance.sdk.component.adexpress.AlY.YFl()));
        }
        return "";
    }

    /* JADX INFO: renamed from: wN */
    public float m57123wN() {
        return this.AlY.Wwa();
    }

    public String wXo() {
        return this.AlY.m57219bZ();
    }

    /* JADX INFO: renamed from: zB */
    public int m57124zB() {
        return this.AlY.AlY();
    }

    /* JADX INFO: renamed from: zG */
    public boolean m57125zG() {
        return this.AlY.VJb();
    }

    /* JADX INFO: renamed from: zz */
    public double m57126zz() {
        return this.AlY.m57189GS();
    }
}
