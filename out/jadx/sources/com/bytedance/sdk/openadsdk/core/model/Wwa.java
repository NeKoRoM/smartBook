package com.bytedance.sdk.openadsdk.core.model;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.p161GA.YFl.C6613Sg;
import com.bytedance.sdk.openadsdk.utils.C6987zB;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p416o.AbstractC25372a;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Wwa {
    protected boolean YFl;

    /* JADX INFO: renamed from: wN */
    private long f66700wN = 0;

    /* JADX INFO: renamed from: Sg */
    public static final String f66698Sg = AbstractC25372a.m161934a("_", new CharSequence[]{"is", Sco.wXo()});

    /* JADX INFO: renamed from: tN */
    public static final String f66699tN = AbstractC25372a.m161934a("_", new CharSequence[]{"is", Sco.wXo(), "sample"});
    public static final String AlY = AbstractC25372a.m161934a("_", new CharSequence[]{Sco.wXo(), "strategy"});

    /* JADX INFO: loaded from: classes5.dex */
    public static class YFl {
        private String AlY;
        private String DSW;

        /* JADX INFO: renamed from: GA */
        private String f66701GA;
        private String NjR;

        /* JADX INFO: renamed from: Sg */
        private String f66702Sg;
        private String YFl;
        private String YoT;

        /* JADX INFO: renamed from: eT */
        private String f66703eT;

        /* JADX INFO: renamed from: nc */
        private String f66704nc;
        private String pDU;
        private List<Integer> qsH;

        /* JADX INFO: renamed from: tN */
        private String f66705tN;

        /* JADX INFO: renamed from: vc */
        private String f66706vc;

        /* JADX INFO: renamed from: wN */
        private String f66707wN;

        @NonNull
        /* JADX INFO: renamed from: Sg */
        public static com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl m59385Sg(YFl yFl, String str) {
            return new com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl().YFl(yFl.m59397vc()).m59140Sg(yFl.rkt()).m59142tN(yFl.m59386EH()).AlY(yFl.m59392lG()).m59144wN(str);
        }

        @NonNull
        public static com.bytedance.sdk.component.adexpress.YFl.p118tN.AlY YFl(YFl yFl, String str) {
            return com.bytedance.sdk.component.adexpress.YFl.p118tN.AlY.YFl().YFl(yFl.m59397vc()).m57059Sg(yFl.DSW()).m57060tN(yFl.qsH()).AlY(yFl.NjR()).m57062wN(yFl.m59399wN()).m57061vc(str);
        }

        public String AlY() {
            return this.NjR;
        }

        public void AlY(String str) {
            this.f66702Sg = str;
        }

        public String DSW() {
            return this.f66702Sg;
        }

        public void DSW(String str) {
            this.f66707wN = str;
        }

        /* JADX INFO: renamed from: EH */
        public String m59386EH() {
            return this.YoT;
        }

        /* JADX INFO: renamed from: GA */
        public String m59387GA() {
            return this.f66704nc;
        }

        /* JADX INFO: renamed from: GA */
        public void m59388GA(String str) {
            this.pDU = str;
        }

        public String NjR() {
            return this.AlY;
        }

        public void NjR(String str) {
            this.f66703eT = str;
        }

        /* JADX INFO: renamed from: Sg */
        public void m59389Sg(String str) {
            this.f66706vc = str;
        }

        public void YFl(String str) {
            this.NjR = str;
        }

        public void YFl(List<Integer> list) {
            this.qsH = list;
        }

        public String YoT() {
            return this.f66703eT;
        }

        public void YoT(String str) {
            this.f66701GA = str;
        }

        /* JADX INFO: renamed from: eT */
        public String m59390eT() {
            return this.DSW;
        }

        /* JADX INFO: renamed from: eT */
        public void m59391eT(String str) {
            this.YoT = str;
        }

        /* JADX INFO: renamed from: lG */
        public String m59392lG() {
            return this.pDU;
        }

        /* JADX INFO: renamed from: nc */
        public String m59393nc() {
            return this.f66707wN;
        }

        /* JADX INFO: renamed from: nc */
        public void m59394nc(String str) {
            this.f66704nc = str;
        }

        public boolean pDU() {
            return !TextUtils.isEmpty(this.f66704nc) && this.f66704nc.equals("v3");
        }

        public String qsH() {
            return this.f66705tN;
        }

        public void qsH(String str) {
            this.DSW = str;
        }

        public String rkt() {
            return this.f66701GA;
        }

        /* JADX INFO: renamed from: tN */
        public List<Integer> m59395tN() {
            return this.qsH;
        }

        /* JADX INFO: renamed from: tN */
        public void m59396tN(String str) {
            this.YFl = str;
        }

        /* JADX INFO: renamed from: vc */
        public String m59397vc() {
            return this.YFl;
        }

        /* JADX INFO: renamed from: vc */
        public void m59398vc(String str) {
            this.AlY = str;
        }

        /* JADX INFO: renamed from: wN */
        public String m59399wN() {
            return this.f66706vc;
        }

        /* JADX INFO: renamed from: wN */
        public void m59400wN(String str) {
            this.f66705tN = str;
        }
    }

    public Wwa() {
        this.YFl = false;
        this.YFl = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("is_new_playable", false);
    }

    public static int AlY(String str) {
        return YFl(m59379tN(str));
    }

    public static boolean AlY(Wwa wwa) {
        return (wwa == null || wwa.BPI() == null || wwa.BPI().m55734o() != 1) ? false : true;
    }

    private static double DSW(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optDouble("pack_time", 0.0d);
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: Sg */
    public static double m59375Sg(String str) {
        return DSW(m59379tN(str));
    }

    /* JADX INFO: renamed from: Sg */
    public static String m59376Sg(Context context, Wwa wwa) {
        if (context != null && wwa != null) {
            try {
                if (wwa.mo59320ko() != 8) {
                    if (wwa.mo59333nc().YFl()) {
                    }
                }
                String strYFl = com.bytedance.sdk.openadsdk.core.act.YFl.YFl(context);
                if (TextUtils.isEmpty(strYFl)) {
                    return null;
                }
                return strYFl;
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.YoT.YFl("MaterialMeta", th.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Sg */
    public static boolean m59377Sg(Wwa wwa) {
        return (YFl(wwa) || m59380tN(wwa)) ? false : true;
    }

    public static int YFl(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optInt("ut", 0);
        }
        return 0;
    }

    public static long YFl(String str) {
        return m59381vc(m59379tN(str));
    }

    public static C6613Sg YFl(String str, Wwa wwa) {
        int i3;
        wwa.Sco(0);
        int iMo59283Uv = wwa.mo59283Uv();
        if (iMo59283Uv == 3) {
            i3 = 4;
        } else if (iMo59283Uv != 7) {
            i3 = iMo59283Uv != 8 ? 3 : 2;
        } else {
            i3 = 1;
        }
        return new C6613Sg(str, wwa.mo59373zl(), wwa.mo59301dc(), wwa.dBO(), wwa.agS(), i3);
    }

    public static String YFl(Context context, Wwa wwa) {
        if (context == null || wwa == null || !((wwa.mo59283Uv() == 8 || wwa.mo59283Uv() == 7) && wwa.Sco())) {
            return null;
        }
        String strM59376Sg = m59376Sg(context, wwa);
        if (TextUtils.isEmpty(strM59376Sg) || com.bytedance.sdk.openadsdk.core.act.YFl.YFl() != 1) {
            return null;
        }
        return strM59376Sg;
    }

    public static boolean YFl(Wwa wwa) {
        return (wwa == null || wwa.BPI() == null || wwa.BPI().m55720a() != 1) ? false : true;
    }

    public static boolean YFl(Wwa wwa, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (YFl(wwa) || z5 || wwa == null || wwa.BPI() == null || TextUtils.isEmpty(wwa.BPI().m55739t())) {
            return false;
        }
        if (m59380tN(wwa)) {
            return z4;
        }
        return (wwa.BPI() == null || wwa.BPI().m55734o() != 1) ? z2 : z3;
    }

    /* JADX INFO: renamed from: tN */
    public static Wwa m59378tN() {
        return new VOe();
    }

    /* JADX INFO: renamed from: tN */
    public static JSONObject m59379tN(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return new JSONObject(str);
            } catch (JSONException e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("MaterialMeta", e3.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: tN */
    public static boolean m59380tN(Wwa wwa) {
        return (wwa == null || wwa.BPI() == null || wwa.BPI().m55720a() != 7 || C6711Ne.DSW(wwa)) ? false : true;
    }

    /* JADX INFO: renamed from: vc */
    private static long m59381vc(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optLong("uid", 0L);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: vc */
    public static boolean m59382vc(Wwa wwa) {
        Object obj;
        if (wwa == null) {
            return false;
        }
        try {
            Map<String, Object> mapAfY = wwa.AfY();
            return (mapAfY == null || (obj = mapAfY.get(TTAdConstant.SDK_BIDDING_TYPE)) == null || 2 != Integer.parseInt(obj.toString())) ? false : true;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("MaterialMeta", th.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: wN */
    public static boolean m59383wN(Wwa wwa) {
        if (wwa == null) {
            return false;
        }
        int iZLB = wwa.ZLB();
        return wwa.mo59368yn() || iZLB == 5 || iZLB == 15 || iZLB == 50;
    }

    public abstract wXo AXS();

    /* JADX INFO: renamed from: Af */
    public abstract com.bytedance.sdk.openadsdk.core.YoT.YFl mo59235Af();

    public abstract Map<String, Object> AfY();

    public abstract void AlY(int i3);

    public abstract void AlY(JSONObject jSONObject);

    public abstract void AlY(boolean z2);

    public abstract boolean AlY();

    public abstract C5500Sg BPI();

    public abstract void BPI(int i3);

    /* JADX INFO: renamed from: Bh */
    public abstract int mo59236Bh();

    /* JADX INFO: renamed from: Bn */
    public abstract C6715eT mo59237Bn();

    /* JADX INFO: renamed from: CR */
    public abstract com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl mo59238CR();

    public abstract int Cfr();

    public abstract void Cfr(int i3);

    public abstract String Cqy();

    public abstract String DSW();

    public abstract void DSW(int i3);

    public abstract void DSW(String str);

    public abstract void DSW(boolean z2);

    public abstract String DjU();

    public abstract C6710GA EAq();

    public abstract boolean ECi();

    /* JADX INFO: renamed from: EH */
    public abstract C6711Ne mo59240EH();

    /* JADX INFO: renamed from: EH */
    public abstract void mo59241EH(int i3);

    /* JADX INFO: renamed from: EH */
    public abstract void mo59242EH(String str);

    public abstract int ENV();

    /* JADX INFO: renamed from: EQ */
    public abstract C6987zB mo59243EQ();

    /* JADX INFO: renamed from: Ef */
    public abstract boolean mo59244Ef();

    /* JADX INFO: renamed from: GA */
    public abstract int mo59245GA();

    /* JADX INFO: renamed from: GA */
    public abstract void mo59246GA(int i3);

    /* JADX INFO: renamed from: GA */
    public abstract void mo59247GA(String str);

    /* JADX INFO: renamed from: GS */
    public abstract int mo59248GS();

    /* JADX INFO: renamed from: GS */
    public abstract void mo59249GS(int i3);

    /* JADX INFO: renamed from: GT */
    public abstract boolean mo59250GT();

    /* JADX INFO: renamed from: Ga */
    public abstract String mo59251Ga();

    /* JADX INFO: renamed from: Ga */
    public abstract void mo59252Ga(int i3);

    /* JADX INFO: renamed from: Ga */
    public abstract void mo59253Ga(String str);

    public abstract JSONObject Gmi();

    public abstract boolean Gnp();

    public abstract boolean HVP();

    public abstract com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl HaH();

    public abstract String Hjb();

    public abstract int IXB();

    /* JADX INFO: renamed from: JB */
    public abstract JSONObject mo59254JB();

    public abstract int JGG();

    /* JADX INFO: renamed from: JT */
    public abstract com.bytedance.sdk.component.NjR.p113Sg.YFl mo59256JT();

    /* JADX INFO: renamed from: Ja */
    public abstract int mo59257Ja();

    /* JADX INFO: renamed from: Jc */
    public abstract String mo59258Jc();

    public abstract boolean JwO();

    /* JADX INFO: renamed from: LL */
    public abstract String mo59260LL();

    /* JADX INFO: renamed from: Ld */
    public abstract C6709EH mo59261Ld();

    /* JADX INFO: renamed from: Lx */
    public abstract int mo59262Lx();

    public abstract void MJU();

    /* JADX INFO: renamed from: MZ */
    public abstract boolean mo59263MZ();

    /* JADX INFO: renamed from: NW */
    public abstract int mo59264NW();

    /* JADX INFO: renamed from: NZ */
    public abstract String mo59265NZ();

    /* JADX INFO: renamed from: Ne */
    public abstract int mo59266Ne();

    /* JADX INFO: renamed from: Ne */
    public abstract void mo59267Ne(int i3);

    /* JADX INFO: renamed from: Ne */
    public abstract void mo59268Ne(String str);

    public abstract C6716lG NjR();

    public abstract void NjR(int i3);

    public abstract void NjR(String str);

    public abstract void NjR(boolean z2);

    public abstract void OPr();

    /* JADX INFO: renamed from: PT */
    public abstract String mo59269PT();

    public abstract boolean PVM();

    /* JADX INFO: renamed from: Pj */
    public abstract boolean mo59270Pj();

    public abstract boolean QGo();

    /* JADX INFO: renamed from: RX */
    public abstract List<String> mo59271RX();

    public abstract int SVa();

    public abstract void Sco(int i3);

    public abstract boolean Sco();

    /* JADX INFO: renamed from: Sg */
    public long m59384Sg() {
        return this.f66700wN;
    }

    /* JADX INFO: renamed from: Sg */
    public abstract void mo59272Sg(double d3);

    /* JADX INFO: renamed from: Sg */
    public abstract void mo59273Sg(int i3);

    /* JADX INFO: renamed from: Sg */
    public abstract void mo59274Sg(long j3);

    /* JADX INFO: renamed from: Sg */
    public abstract void mo59275Sg(C5500Sg c5500Sg);

    /* JADX INFO: renamed from: Sg */
    public abstract void mo59276Sg(com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl yFl);

    /* JADX INFO: renamed from: Sg */
    public abstract void mo59277Sg(C6709EH c6709eh);

    /* JADX INFO: renamed from: Sg */
    public abstract void mo59278Sg(JSONObject jSONObject);

    /* JADX INFO: renamed from: Sg */
    public abstract void mo59279Sg(boolean z2);

    public abstract boolean TMt();

    /* JADX INFO: renamed from: UI */
    public abstract UZM mo59280UI();

    /* JADX INFO: renamed from: UI */
    public abstract void mo59281UI(int i3);

    /* JADX INFO: renamed from: UT */
    public abstract List<FilterWord> mo59282UT();

    public abstract int UZM();

    public abstract String UZM(String str);

    public abstract void UZM(int i3);

    /* JADX INFO: renamed from: Uv */
    public abstract int mo59283Uv();

    /* JADX INFO: renamed from: VB */
    public abstract List<C6709EH> mo59284VB();

    public abstract int VJb();

    public abstract void VOe(int i3);

    public abstract void VOe(String str);

    public abstract boolean VOe();

    public abstract boolean VRF();

    public abstract String Vmj();

    public abstract int Wwa();

    public abstract void Wwa(int i3);

    public abstract void Wwa(String str);

    public abstract boolean Xns();

    public abstract boolean Xrd();

    public abstract void YFl(double d3);

    public abstract void YFl(float f3);

    public abstract void YFl(int i3);

    public abstract void YFl(int i3, int i4);

    public void YFl(long j3) {
        this.f66700wN = j3;
    }

    public abstract void YFl(C5500Sg c5500Sg);

    public abstract void YFl(AdSlot adSlot);

    public abstract void YFl(FilterWord filterWord);

    public abstract void YFl(com.bytedance.sdk.openadsdk.core.YoT.YFl yFl);

    public abstract void YFl(com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl yFl);

    public abstract void YFl(AlY alY);

    public abstract void YFl(C6709EH c6709eh);

    public abstract void YFl(C6710GA c6710ga);

    public abstract void YFl(C6711Ne c6711Ne);

    public abstract void YFl(NjR njR);

    public abstract void YFl(UZM uzm);

    public abstract void YFl(YFl yFl);

    public abstract void YFl(YoT yoT);

    public abstract void YFl(C6715eT c6715eT);

    public abstract void YFl(C6716lG c6716lG);

    public abstract void YFl(C6734tN c6734tN);

    public abstract void YFl(C6736wN c6736wN);

    public abstract void YFl(wXo wxo);

    public abstract void YFl(Map<String, Object> map);

    public abstract void YFl(boolean z2);

    public boolean YFl() {
        int iRkt = rkt();
        return (mo59266Ne() != 2 || iRkt == 5 || iRkt == 6 || iRkt == 19 || iRkt == 12) ? false : true;
    }

    /* JADX INFO: renamed from: YI */
    public abstract int mo59286YI();

    /* JADX INFO: renamed from: YI */
    public abstract void mo59287YI(int i3);

    /* JADX INFO: renamed from: YI */
    public abstract void mo59288YI(String str);

    /* JADX INFO: renamed from: YP */
    public abstract long mo59289YP();

    public abstract int YoT();

    public abstract void YoT(int i3);

    public abstract void YoT(String str);

    public abstract int ZLB();

    /* JADX INFO: renamed from: ZS */
    public abstract boolean mo59290ZS();

    /* JADX INFO: renamed from: ZU */
    public abstract int mo59291ZU();

    /* JADX INFO: renamed from: ZU */
    public abstract void mo59292ZU(int i3);

    /* JADX INFO: renamed from: Zu */
    public abstract boolean mo59293Zu();

    public abstract String aIu();

    public abstract void aIu(int i3);

    public abstract void aIu(String str);

    public abstract int agS();

    /* JADX INFO: renamed from: bT */
    public abstract String mo59294bT();

    /* JADX INFO: renamed from: bZ */
    public abstract int mo59295bZ();

    /* JADX INFO: renamed from: bZ */
    public abstract void mo59296bZ(int i3);

    /* JADX INFO: renamed from: bZ */
    public abstract void mo59297bZ(String str);

    /* JADX INFO: renamed from: bg */
    public abstract String mo59298bg();

    public abstract boolean blt();

    public abstract String bwE();

    @Nullable
    /* JADX INFO: renamed from: cC */
    public abstract String mo59299cC();

    public abstract int dBO();

    public abstract C6709EH dGX();

    /* JADX INFO: renamed from: dU */
    public abstract int mo59300dU();

    public abstract int dXO();

    public abstract void dXO(int i3);

    public abstract void dXO(String str);

    /* JADX INFO: renamed from: dc */
    public abstract C5500Sg mo59301dc();

    /* JADX INFO: renamed from: dd */
    public abstract String mo59302dd();

    /* JADX INFO: renamed from: eA */
    public abstract void mo59303eA();

    /* JADX INFO: renamed from: eT */
    public abstract AlY mo59304eT();

    /* JADX INFO: renamed from: eT */
    public abstract void mo59305eT(int i3);

    /* JADX INFO: renamed from: eT */
    public abstract void mo59306eT(String str);

    /* JADX INFO: renamed from: ep */
    public abstract int mo59307ep();

    public abstract boolean fIu();

    public abstract boolean fcp();

    /* JADX INFO: renamed from: hQ */
    public abstract NjR mo59308hQ();

    /* JADX INFO: renamed from: hQ */
    public abstract void mo59309hQ(int i3);

    /* JADX INFO: renamed from: hf */
    public abstract boolean mo59310hf();

    /* JADX INFO: renamed from: iY */
    public abstract boolean mo59311iY();

    /* JADX INFO: renamed from: ib */
    public abstract List<String> mo59312ib();

    /* JADX INFO: renamed from: id */
    public abstract boolean mo59313id();

    /* JADX INFO: renamed from: in */
    public abstract C6734tN mo59314in();

    /* JADX INFO: renamed from: iv */
    public abstract boolean mo59315iv();

    public abstract String ivp();

    public abstract long iyg();

    public abstract boolean jqV();

    /* JADX INFO: renamed from: jz */
    public abstract boolean mo59317jz();

    /* JADX INFO: renamed from: kA */
    public abstract JSONObject mo59318kA();

    /* JADX INFO: renamed from: kU */
    public abstract int mo59319kU();

    public abstract String kYz();

    /* JADX INFO: renamed from: ko */
    public abstract int mo59320ko();

    /* JADX INFO: renamed from: ks */
    public abstract double mo59321ks();

    /* JADX INFO: renamed from: lG */
    public abstract int mo59322lG();

    /* JADX INFO: renamed from: lG */
    public abstract void mo59323lG(int i3);

    /* JADX INFO: renamed from: lG */
    public abstract void mo59324lG(String str);

    /* JADX INFO: renamed from: lL */
    public abstract String mo59325lL();

    /* JADX INFO: renamed from: lX */
    public abstract boolean mo59326lX();

    /* JADX INFO: renamed from: lu */
    public abstract YFl mo59327lu();

    /* JADX INFO: renamed from: lu */
    public abstract void mo59328lu(int i3);

    /* JADX INFO: renamed from: mB */
    public abstract void mo59329mB(int i3);

    /* JADX INFO: renamed from: mB */
    public abstract boolean mo59330mB();

    /* JADX INFO: renamed from: mn */
    public abstract int mo59331mn();

    /* JADX INFO: renamed from: mn */
    public abstract void mo59332mn(int i3);

    /* JADX INFO: renamed from: nc */
    public abstract C6736wN mo59333nc();

    /* JADX INFO: renamed from: nc */
    public abstract void mo59334nc(int i3);

    /* JADX INFO: renamed from: nc */
    public abstract void mo59335nc(String str);

    /* JADX INFO: renamed from: ni */
    public abstract JSONObject mo59336ni();

    /* JADX INFO: renamed from: oa */
    public abstract long mo59337oa();

    /* JADX INFO: renamed from: oc */
    public abstract boolean mo59338oc();

    /* JADX INFO: renamed from: on */
    public abstract void mo59339on();

    public abstract long pDU();

    public abstract void pDU(int i3);

    public abstract void pDU(String str);

    /* JADX INFO: renamed from: pE */
    public abstract boolean mo59340pE();

    /* JADX INFO: renamed from: pm */
    public abstract int mo59341pm();

    /* JADX INFO: renamed from: pq */
    public abstract AdSlot mo59342pq();

    /* JADX INFO: renamed from: pq */
    public abstract void mo59343pq(int i3);

    /* JADX INFO: renamed from: qO */
    public abstract int mo59344qO();

    /* JADX INFO: renamed from: qO */
    public abstract void mo59345qO(int i3);

    /* JADX INFO: renamed from: qO */
    public abstract void mo59346qO(String str);

    /* JADX INFO: renamed from: qf */
    public abstract void mo59347qf();

    public abstract float qjy();

    public abstract void qsH(int i3);

    public abstract void qsH(String str);

    public abstract void qsH(boolean z2);

    public boolean qsH() {
        return (TextUtils.isEmpty(mo59357vc()) || TextUtils.isEmpty(DSW())) ? false : true;
    }

    /* JADX INFO: renamed from: rE */
    public abstract boolean mo59348rE();

    public abstract int rkt();

    public abstract void rkt(int i3);

    public abstract void rkt(String str);

    public abstract int rnG();

    public abstract int rog();

    /* JADX INFO: renamed from: tN */
    public abstract void mo59350tN(int i3);

    /* JADX INFO: renamed from: tN */
    public abstract void mo59351tN(long j3);

    /* JADX INFO: renamed from: tN */
    public abstract void mo59352tN(C5500Sg c5500Sg);

    /* JADX INFO: renamed from: tN */
    public abstract void mo59353tN(C6709EH c6709eh);

    /* JADX INFO: renamed from: tN */
    public abstract void mo59354tN(JSONObject jSONObject);

    /* JADX INFO: renamed from: tN */
    public abstract void mo59355tN(boolean z2);

    /* JADX INFO: renamed from: tQ */
    public abstract List<String> mo59356tQ();

    public abstract int toy();

    public abstract String uGS();

    /* JADX INFO: renamed from: vc */
    public abstract String mo59357vc();

    /* JADX INFO: renamed from: vc */
    public abstract void mo59358vc(int i3);

    /* JADX INFO: renamed from: vc */
    public abstract void mo59359vc(String str);

    /* JADX INFO: renamed from: vc */
    public abstract void mo59360vc(boolean z2);

    /* JADX INFO: renamed from: wN */
    public abstract void mo59361wN(int i3);

    /* JADX INFO: renamed from: wN */
    public abstract void mo59362wN(String str);

    /* JADX INFO: renamed from: wN */
    public abstract void mo59363wN(JSONObject jSONObject);

    /* JADX INFO: renamed from: wN */
    public abstract void mo59364wN(boolean z2);

    /* JADX INFO: renamed from: wN */
    public abstract boolean mo59365wN();

    public abstract int wXo();

    public abstract void wXo(int i3);

    public abstract void wXo(String str);

    public abstract JSONObject wqc();

    /* JADX INFO: renamed from: ww */
    public abstract boolean mo59366ww();

    public abstract boolean xSx();

    /* JADX INFO: renamed from: xg */
    public abstract int mo59367xg();

    /* JADX INFO: renamed from: yn */
    public abstract boolean mo59368yn();

    public abstract int ynx();

    /* JADX INFO: renamed from: zB */
    public abstract String mo59369zB();

    /* JADX INFO: renamed from: zB */
    public abstract void mo59370zB(int i3);

    /* JADX INFO: renamed from: zG */
    public abstract String mo59371zG();

    /* JADX INFO: renamed from: zG */
    public abstract void mo59372zG(int i3);

    /* JADX INFO: renamed from: zl */
    public abstract C5500Sg mo59373zl();

    /* JADX INFO: renamed from: zz */
    public abstract String mo59374zz();
}
