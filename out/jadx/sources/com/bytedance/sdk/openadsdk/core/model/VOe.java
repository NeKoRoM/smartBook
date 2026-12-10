package com.bytedance.sdk.openadsdk.core.model;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinErrorCodes;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import com.bytedance.sdk.component.adexpress.YFl.p117Sg.C5991Sg;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.p168eT.YFl.C6697Sg;
import com.bytedance.sdk.openadsdk.utils.C6987zB;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public class VOe extends Wwa {

    /* JADX INFO: renamed from: Af */
    private int f66626Af;
    private int AfY;
    private C5500Sg BPI;

    /* JADX INFO: renamed from: Bh */
    private boolean f66627Bh;
    private int Cfr;
    private int Cqy;
    private String EAq;
    private int ECi;

    /* JADX INFO: renamed from: EH */
    private C6709EH f66629EH;

    /* JADX INFO: renamed from: EQ */
    private int f66630EQ;

    /* JADX INFO: renamed from: GA */
    private int f66631GA;

    /* JADX INFO: renamed from: Ga */
    private C6734tN f66633Ga;
    private int Gmi;
    private volatile boolean HVP;

    /* JADX INFO: renamed from: JB */
    private int f66634JB;
    private String JGG;

    /* JADX INFO: renamed from: JT */
    private int f66635JT;

    /* JADX INFO: renamed from: Jc */
    private Wwa.YFl f66637Jc;
    private JSONObject JwO;

    /* JADX INFO: renamed from: LL */
    private boolean f66638LL;

    /* JADX INFO: renamed from: Ld */
    private boolean f66639Ld;

    /* JADX INFO: renamed from: Ne */
    private String f66641Ne;
    private int OPr;

    /* JADX INFO: renamed from: PT */
    private C6711Ne f66642PT;

    /* JADX INFO: renamed from: Pj */
    private boolean f66643Pj;
    private String QGo;

    /* JADX INFO: renamed from: RX */
    private String f66644RX;
    private String SVa;
    private com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl TMt;

    /* JADX INFO: renamed from: UI */
    private int f66645UI;
    private int UZM;

    /* JADX INFO: renamed from: Uv */
    private String f66647Uv;

    /* JADX INFO: renamed from: VB */
    private Map<String, Object> f66648VB;
    private int VJb;
    private String VOe;
    private AdSlot Vmj;

    /* JADX INFO: renamed from: YP */
    private JSONObject f66650YP;
    private int YoT;

    /* JADX INFO: renamed from: ZS */
    private C6716lG f66651ZS;

    /* JADX INFO: renamed from: ZU */
    private int f66652ZU;
    private String aIu;
    private String agS;

    /* JADX INFO: renamed from: bZ */
    private String f66653bZ;

    /* JADX INFO: renamed from: cC */
    private boolean f66654cC;
    private C6710GA dBO;
    private int dGX;

    /* JADX INFO: renamed from: dU */
    private int f66655dU;
    private C6715eT dXO;

    /* JADX INFO: renamed from: dc */
    private AlY f66656dc;

    /* JADX INFO: renamed from: eT */
    private int f66658eT;
    private boolean fIu;
    private int fcp;

    /* JADX INFO: renamed from: hQ */
    private String f66660hQ;

    /* JADX INFO: renamed from: hf */
    private JSONObject f66661hf;

    /* JADX INFO: renamed from: iY */
    private boolean f66662iY;

    /* JADX INFO: renamed from: id */
    private com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl f66664id;

    /* JADX INFO: renamed from: in */
    private int f66665in;

    /* JADX INFO: renamed from: iv */
    private UZM f66666iv;
    private boolean ivp;
    private C6736wN iyg;

    /* JADX INFO: renamed from: kA */
    private String f66668kA;

    /* JADX INFO: renamed from: ko */
    private C5500Sg f66670ko;

    /* JADX INFO: renamed from: ks */
    private boolean f66671ks;

    /* JADX INFO: renamed from: lG */
    private String f66672lG;

    /* JADX INFO: renamed from: lX */
    private wXo f66674lX;

    /* JADX INFO: renamed from: mB */
    private long f66676mB;

    /* JADX INFO: renamed from: mn */
    private String f66677mn;

    /* JADX INFO: renamed from: ni */
    private String f66679ni;

    /* JADX INFO: renamed from: oa */
    private boolean f66680oa;

    /* JADX INFO: renamed from: oc */
    private String f66681oc;
    private C6709EH pDU;

    /* JADX INFO: renamed from: pm */
    private com.bytedance.sdk.openadsdk.core.YoT.YFl f66683pm;

    /* JADX INFO: renamed from: pq */
    private String f66684pq;

    /* JADX INFO: renamed from: qf */
    private int f66686qf;
    private YoT qjy;
    private String rkt;
    private int rog;

    /* JADX INFO: renamed from: tQ */
    private JSONObject f66688tQ;
    private String toy;
    private String uGS;

    /* JADX INFO: renamed from: vc */
    public long f66689vc;
    private String wXo;
    private String wqc;
    private int xSx;

    /* JADX INFO: renamed from: zG */
    private C5500Sg f66695zG;

    /* JADX INFO: renamed from: zl */
    private String f66696zl;
    private final List<C6709EH> DSW = new ArrayList();
    private final List<String> qsH = new ArrayList();
    private final List<FilterWord> NjR = new ArrayList();

    /* JADX INFO: renamed from: nc */
    private final C6987zB f66678nc = C6987zB.m60194Sg();

    /* JADX INFO: renamed from: wN */
    public boolean f66690wN = false;
    private List<String> Wwa = new ArrayList();

    /* JADX INFO: renamed from: qO */
    private List<String> f66685qO = new ArrayList();

    /* JADX INFO: renamed from: YI */
    private String f66649YI = "0";

    /* JADX INFO: renamed from: zB */
    private String f66694zB = "";
    private int Sco = 0;

    /* JADX INFO: renamed from: GS */
    private int f66632GS = 2;

    /* JADX INFO: renamed from: lu */
    private int f66675lu = 0;

    /* JADX INFO: renamed from: ib */
    private int f66663ib = 0;
    private int Hjb = 1;

    /* JADX INFO: renamed from: dd */
    private NjR f66657dd = new NjR();

    /* JADX INFO: renamed from: lL */
    private int f66673lL = AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES;

    /* JADX INFO: renamed from: zz */
    private int f66697zz = 0;

    /* JADX INFO: renamed from: Bn */
    private int f66628Bn = 1;
    private int ZLB = 0;

    /* JADX INFO: renamed from: UT */
    private int f66646UT = 0;
    private int DjU = 0;

    /* JADX INFO: renamed from: rE */
    private int f66687rE = 1;

    /* JADX INFO: renamed from: jz */
    private int f66667jz = 1;
    private float Gnp = 100.0f;
    private int IXB = 2;

    /* JADX INFO: renamed from: xg */
    private int f66692xg = 1;

    /* JADX INFO: renamed from: yn */
    private int f66693yn = 0;

    /* JADX INFO: renamed from: ep */
    private int f66659ep = -1;

    /* JADX INFO: renamed from: Lx */
    private long f66640Lx = -1;

    /* JADX INFO: renamed from: ww */
    private int f66691ww = 0;
    private boolean Xrd = false;

    /* JADX INFO: renamed from: kU */
    private int f66669kU = 0;

    /* JADX INFO: renamed from: Ja */
    private int f66636Ja = 50;

    /* JADX INFO: renamed from: pE */
    private int f66682pE = -1;

    /* JADX INFO: renamed from: BL */
    private com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl m59232BL() {
        UZM uzmMo59280UI = mo59280UI();
        if (uzmMo59280UI == null) {
            return null;
        }
        return new com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl().YFl(uzmMo59280UI.YFl()).m59140Sg(uzmMo59280UI.m59228Sg()).m59142tN(uzmMo59280UI.m59229tN()).AlY(uzmMo59280UI.AlY()).m59144wN(mo59319kU() + "_v3");
    }

    public static boolean DSW(Wwa wwa) {
        if (wwa == null) {
            return false;
        }
        int iZLB = wwa.ZLB();
        return wwa.mo59368yn() || iZLB == 5 || iZLB == 15 || iZLB == 50;
    }

    /* JADX INFO: renamed from: Sg */
    private JSONObject m59233Sg(FilterWord filterWord) {
        if (filterWord == null) {
            return null;
        }
        try {
            if (filterWord.isValid()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", filterWord.getId());
                jSONObject.put("name", filterWord.getName());
                jSONObject.put("is_selected", filterWord.getIsSelected());
                if (filterWord.hasSecondOptions()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<FilterWord> it = filterWord.getOptions().iterator();
                    while (it.hasNext()) {
                        jSONArray.put(m59233Sg(it.next()));
                    }
                    if (jSONArray.length() > 0) {
                        jSONObject.put("options", jSONArray);
                    }
                }
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl uxx() {
        Wwa.YFl yFlMo59327lu = mo59327lu();
        if (yFlMo59327lu == null) {
            return null;
        }
        return Wwa.YFl.m59385Sg(yFlMo59327lu, String.valueOf(mo59319kU()));
    }

    /* JADX INFO: renamed from: vc */
    private static double m59234vc(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optDouble("pack_time", 0.0d);
        }
        return 0.0d;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public wXo AXS() {
        return this.f66674lX;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Af */
    public com.bytedance.sdk.openadsdk.core.YoT.YFl mo59235Af() {
        return this.f66683pm;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public Map<String, Object> AfY() {
        return this.f66648VB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void AlY(int i3) {
        this.f66632GS = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void AlY(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f66658eT = 4;
        this.f66649YI = jSONObject.optString("id");
        this.f66660hQ = jSONObject.optString("source");
        C6734tN c6734tN = new C6734tN();
        this.f66633Ga = c6734tN;
        c6734tN.m59506tN(jSONObject.optString("pkg_name"));
        this.f66633Ga.m59504Sg(jSONObject.optString("name"));
        this.f66633Ga.YFl(jSONObject.optString(DownloadModel.DOWNLOAD_URL));
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void AlY(boolean z2) {
        this.f66639Ld = z2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean AlY() {
        return this.fIu;
    }

    public int BJG() {
        return this.AfY;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public C5500Sg BPI() {
        return this.BPI;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void BPI(int i3) {
        this.f66636Ja = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Bh */
    public int mo59236Bh() {
        return this.OPr;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Bn */
    public C6715eT mo59237Bn() {
        return this.dXO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: CR */
    public com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl mo59238CR() {
        return this.TMt;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int Cfr() {
        if (mo59368yn()) {
            return 5;
        }
        if (qjy() != 100.0f || mo59266Ne() == 2) {
            return 0;
        }
        return this.f66697zz;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void Cfr(int i3) {
        this.VJb = i3;
    }

    public void Cfr(String str) {
        this.EAq = str;
    }

    /* JADX INFO: renamed from: Cl */
    public int m59239Cl() {
        return this.f66652ZU;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public String Cqy() {
        return this.rkt;
    }

    public String Cxk() {
        return this.f66653bZ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public String DSW() {
        return this.f66696zl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void DSW(int i3) {
        this.f66663ib = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void DSW(String str) {
        this.f66694zB = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void DSW(boolean z2) {
        this.f66638LL = z2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public String DjU() {
        return this.SVa;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public C6710GA EAq() {
        return this.dBO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean ECi() {
        return this.Xrd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: EH */
    public C6711Ne mo59240EH() {
        return this.f66642PT;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: EH */
    public void mo59241EH(int i3) {
        this.AfY = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: EH */
    public void mo59242EH(String str) {
        this.aIu = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int ENV() {
        return this.f66636Ja;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: EQ */
    public C6987zB mo59243EQ() {
        return this.f66678nc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Ef */
    public boolean mo59244Ef() {
        return this.f66654cC;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: GA */
    public int mo59245GA() {
        if (mo59293Zu()) {
            return 5;
        }
        if (mo59290ZS()) {
            return 4;
        }
        AlY alY = this.f66656dc;
        if (alY == null) {
            return 1;
        }
        return alY.m59196Sg();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: GA */
    public void mo59246GA(int i3) {
        this.f66673lL = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: GA */
    public void mo59247GA(String str) {
        this.rkt = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: GS */
    public int mo59248GS() {
        return this.Cqy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: GS */
    public void mo59249GS(int i3) {
        this.f66626Af = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: GT */
    public boolean mo59250GT() {
        return this.ivp;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Ga */
    public String mo59251Ga() {
        return this.f66668kA;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Ga */
    public void mo59252Ga(int i3) {
        this.f66655dU = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Ga */
    public void mo59253Ga(String str) {
        this.f66647Uv = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public JSONObject Gmi() {
        JSONObject jSONObjectMo59336ni = mo59336ni();
        JSONObject jSONObjectWwa = com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().Wwa(String.valueOf(mo59319kU()));
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObjectMo59336ni);
            jSONObject.put("creatives", jSONArray);
            jSONObject.put("did", 1);
            jSONObject.put("processing_time_ms", 100);
            jSONObject.put(CommonUrlParts.REQUEST_ID, "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa");
            jSONObject.put("s_receive_ts", 1);
            jSONObject.put("s_send_ts", 1);
            jSONObject.put("status_code", 20000);
            jSONObject.put("core_settings", jSONObjectWwa);
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("MaterialMeta", "toJsonObjPlus", e3.getMessage());
        }
        return jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean Gnp() {
        return !mo59368yn() && QXK() == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean HVP() {
        return this.HVP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl HaH() {
        return this.f66664id;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public String Hjb() {
        return this.aIu;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int IXB() {
        return this.ECi;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: JB */
    public JSONObject mo59254JB() {
        if (this.f66688tQ == null) {
            try {
                if (!TextUtils.isEmpty(this.f66677mn)) {
                    this.f66688tQ = new JSONObject(this.f66677mn);
                }
            } catch (JSONException e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("MaterialMeta", e3.getMessage());
            }
        }
        return this.f66688tQ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int JGG() {
        return this.f66659ep;
    }

    /* JADX INFO: renamed from: JO */
    public com.bytedance.sdk.component.adexpress.YFl.p118tN.AlY m59255JO() {
        Wwa.YFl yFlMo59327lu = mo59327lu();
        if (yFlMo59327lu == null) {
            return null;
        }
        return Wwa.YFl.YFl(yFlMo59327lu, String.valueOf(mo59319kU()));
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: JT */
    public com.bytedance.sdk.component.NjR.p113Sg.YFl mo59256JT() {
        com.bytedance.sdk.component.NjR.p113Sg.YFl yFl = new com.bytedance.sdk.component.NjR.p113Sg.YFl();
        yFl.YFl(this.Cqy);
        yFl.m56781Sg(this.f66649YI);
        yFl.YFl(uGS());
        return yFl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Ja */
    public int mo59257Ja() {
        return this.f66691ww;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Jc */
    public String mo59258Jc() {
        return this.f66672lG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean JwO() {
        return this.f66686qf == 1;
    }

    /* JADX INFO: renamed from: KY */
    public int m59259KY() {
        return this.f66628Bn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: LL */
    public String mo59260LL() {
        return this.VOe;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Ld */
    public C6709EH mo59261Ld() {
        return this.f66629EH;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Lx */
    public int mo59262Lx() {
        return this.f66635JT;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void MJU() {
        C5500Sg c5500Sg = this.BPI;
        if (c5500Sg == null || TextUtils.isEmpty(c5500Sg.m55739t())) {
            return;
        }
        try {
            if (!this.BPI.m55739t().contains("style_id")) {
                this.f66680oa = false;
            } else {
                this.f66680oa = true;
                this.JGG = Uri.parse(this.BPI.m55739t()).getQueryParameters("style_id").get(0);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.m57490Sg(th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: MZ */
    public boolean mo59263MZ() {
        return this.f66680oa;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: NW */
    public int mo59264NW() {
        if (this.f66682pE < 0) {
            try {
                JSONObject jSONObjectMo59254JB = mo59254JB();
                if (jSONObjectMo59254JB != null) {
                    this.f66682pE = jSONObjectMo59254JB.optInt("is_drop_to_retargeting_sample", 0);
                } else {
                    this.f66682pE = 0;
                }
            } catch (Throwable unused) {
                this.f66682pE = 0;
            }
        }
        return this.f66682pE;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: NZ */
    public String mo59265NZ() {
        return this.toy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Ne */
    public int mo59266Ne() {
        int i3 = this.YoT;
        if (i3 == 5 || i3 == 6 || i3 == 33) {
            return 1;
        }
        if (mo59270Pj()) {
            return 2;
        }
        return this.f66632GS;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Ne */
    public void mo59267Ne(int i3) {
        this.Cfr = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Ne */
    public void mo59268Ne(String str) {
        this.uGS = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public C6716lG NjR() {
        return this.f66651ZS;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void NjR(int i3) {
        this.f66646UT = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void NjR(String str) {
        this.f66668kA = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void NjR(boolean z2) {
        this.f66643Pj = z2;
    }

    public int OIY() {
        return this.f66665in;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void OPr() {
        this.f66678nc.AlY();
        DSW(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: PT */
    public String mo59269PT() {
        return this.wqc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean PVM() {
        return this.f66671ks;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Pj */
    public boolean mo59270Pj() {
        return mo59342pq() != null && mo59342pq().getDurationSlotType() == 8 && mo59290ZS();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean QGo() {
        C6710GA c6710ga;
        return mo59368yn() && !xSx() && (c6710ga = this.dBO) != null && c6710ga.YFl() == 1;
    }

    public int QXK() {
        return this.f66675lu;
    }

    public int QmD() {
        return this.f66630EQ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: RX */
    public List<String> mo59271RX() {
        return this.Wwa;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int SVa() {
        if (this.f66667jz != 2) {
            this.f66667jz = 1;
        }
        return this.f66667jz;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void Sco(int i3) {
        this.f66693yn = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean Sco() {
        return m59239Cl() == 100 || this.YoT == 20;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Sg */
    public void mo59272Sg(double d3) {
        if (d3 == 2.0d || d3 == 1.0d) {
            this.IXB = (int) d3;
        } else {
            this.IXB = 2;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Sg */
    public void mo59273Sg(int i3) {
        this.YoT = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Sg */
    public void mo59274Sg(long j3) {
        this.f66676mB = j3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Sg */
    public void mo59275Sg(C5500Sg c5500Sg) {
        this.f66670ko = c5500Sg;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Sg */
    public void mo59276Sg(com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl yFl) {
        this.TMt = yFl;
        C6697Sg.YFl().YFl(yFl, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Sg */
    public void mo59277Sg(C6709EH c6709eh) {
        this.f66629EH = c6709eh;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Sg */
    public void mo59278Sg(JSONObject jSONObject) {
        this.f66661hf = jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Sg */
    public void mo59279Sg(boolean z2) {
        this.f66662iY = z2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean TMt() {
        return mo59283Uv() == 7;
    }

    public int Tei() {
        return this.f66645UI;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: UI */
    public UZM mo59280UI() {
        return this.f66666iv;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: UI */
    public void mo59281UI(int i3) {
        this.f66634JB = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: UT */
    public List<FilterWord> mo59282UT() {
        return this.NjR;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int UZM() {
        return this.f66663ib;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public String UZM(String str) {
        JSONObject jSONObjectMo59254JB = mo59254JB();
        return jSONObjectMo59254JB != null ? jSONObjectMo59254JB.optString("rit", str) : str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void UZM(int i3) {
        this.f66675lu = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Uv */
    public int mo59283Uv() {
        if (this.f66659ep < 0) {
            JSONObject jSONObjectMo59254JB = mo59254JB();
            if (jSONObjectMo59254JB != null) {
                this.f66659ep = jSONObjectMo59254JB.optInt("ad_slot_type", 0);
            } else {
                this.f66659ep = 0;
            }
        }
        return this.f66659ep;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: VB */
    public List<C6709EH> mo59284VB() {
        return this.DSW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int VJb() {
        int i3 = this.f66655dU;
        if (i3 > 0) {
            return i3;
        }
        return 20;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void VOe(int i3) {
        this.f66645UI = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void VOe(String str) {
        this.wqc = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean VOe() {
        return this.ZLB == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean VRF() {
        return this.f66638LL;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public String Vmj() {
        return this.f66684pq;
    }

    /* JADX INFO: renamed from: Wm */
    public String m59285Wm() {
        return this.f66679ni;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int Wwa() {
        return this.f66692xg;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void Wwa(int i3) {
        this.xSx = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void Wwa(String str) {
        this.f66649YI = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean Xns() {
        if (this.f66659ep <= 0) {
            this.f66659ep = mo59283Uv();
        }
        int i3 = this.f66659ep;
        return (i3 == 7 || i3 == 8) && !DSW(this) && mo59322lG() != 21 && this.fcp == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean Xrd() {
        return mo59283Uv() == 5;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(double d3) {
        if (d3 == 2.0d || d3 == 1.0d) {
            this.f66692xg = (int) d3;
        } else {
            this.f66692xg = 1;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(float f3) {
        this.Gnp = f3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(int i3) {
        YFl(i3, -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(int i3, int i4) {
        this.f66631GA = i3;
        this.YoT = i3;
        if (this.Vmj == null) {
            this.YoT = 0;
            return;
        }
        if (i4 <= 0) {
            i4 = mo59283Uv();
        }
        if (this.Vmj.getNativeAdType() == 3 || this.Vmj.getDurationSlotType() == 3 || i4 == 3) {
            this.YoT = 14;
            return;
        }
        if (this.Vmj.getNativeAdType() != 7 && this.Vmj.getNativeAdType() != 8 && this.Vmj.getDurationSlotType() != 7 && this.Vmj.getDurationSlotType() != 8 && i4 != 7 && i4 != 8) {
            if (C6711Ne.m59213Sg(this)) {
                this.YoT = 4;
                return;
            }
            if (this.f66631GA == 4 && !C6711Ne.m59213Sg(this)) {
                this.YoT = 0;
            }
            if (i3 >= 5) {
                this.YoT = 0;
                return;
            }
            if (this.f66631GA == 2 && mo59320ko() != 3) {
                this.YoT = 0;
                return;
            } else {
                if (i3 == 0 || (i3 == 1 && mo59320ko() != 3)) {
                    this.YoT = 0;
                    return;
                }
                return;
            }
        }
        if (C6711Ne.m59219tN(this)) {
            this.YoT = 12;
            return;
        }
        if (C6711Ne.m59213Sg(this)) {
            this.YoT = 9;
            return;
        }
        if (this.f66631GA == 5 && !rkt.m59493tN(this)) {
            this.YoT = 7;
        }
        if (this.f66631GA == 6 && !rkt.m59483Sg(this)) {
            this.YoT = 7;
        }
        if (this.f66631GA == 8 && m59239Cl() != 100) {
            this.YoT = 7;
        }
        if (this.f66631GA == 19 && TextUtils.isEmpty(this.rkt)) {
            this.YoT = 7;
        }
        if (this.f66631GA == 20 && TextUtils.isEmpty(this.rkt)) {
            this.YoT = 7;
        }
        if (i3 < 5) {
            this.YoT = 7;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(C5500Sg c5500Sg) {
        this.BPI = c5500Sg;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(AdSlot adSlot) {
        this.Vmj = adSlot;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(FilterWord filterWord) {
        this.NjR.add(filterWord);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(com.bytedance.sdk.openadsdk.core.YoT.YFl yFl) {
        this.f66683pm = yFl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl yFl) {
        this.f66664id = yFl;
        C6697Sg.YFl().YFl(yFl, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(AlY alY) {
        this.f66656dc = alY;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(C6709EH c6709eh) {
        this.pDU = c6709eh;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(C6710GA c6710ga) {
        this.dBO = c6710ga;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(C6711Ne c6711Ne) {
        this.f66642PT = c6711Ne;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(NjR njR) {
        this.f66657dd = njR;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(UZM uzm) {
        this.f66666iv = uzm;
        if (uzm == null || TextUtils.isEmpty(uzm.m59229tN())) {
            return;
        }
        C6697Sg.YFl().YFl(m59232BL(), "adv3");
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(Wwa.YFl yFl) {
        this.f66637Jc = yFl;
        com.bytedance.sdk.component.adexpress.YFl.p118tN.AlY alYM59255JO = m59255JO();
        if (alYM59255JO != null && !mo59330mB()) {
            C5991Sg.YFl(alYM59255JO);
        }
        if (yFl == null || TextUtils.isEmpty(yFl.m59386EH())) {
            return;
        }
        C6697Sg.YFl().YFl(uxx(), "ad");
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(YoT yoT) {
        this.qjy = yoT;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(C6715eT c6715eT) {
        this.dXO = c6715eT;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(C6716lG c6716lG) {
        this.f66651ZS = c6716lG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(C6734tN c6734tN) {
        this.f66633Ga = c6734tN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(C6736wN c6736wN) {
        this.iyg = c6736wN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(wXo wxo) {
        this.f66674lX = wxo;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(Map<String, Object> map) {
        this.f66648VB = map;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YFl(boolean z2) {
        this.fIu = z2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: YI */
    public int mo59286YI() {
        return this.Hjb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: YI */
    public void mo59287YI(int i3) {
        this.Gmi = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: YI */
    public void mo59288YI(String str) {
        this.toy = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: YP */
    public long mo59289YP() {
        return this.f66676mB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int YoT() {
        AlY alY = this.f66656dc;
        if (alY == null) {
            return 2;
        }
        return alY.YFl();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YoT(int i3) {
        this.f66665in = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void YoT(String str) {
        this.f66653bZ = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int ZLB() {
        return this.Cfr;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: ZS */
    public boolean mo59290ZS() {
        return this.f66691ww == 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: ZU */
    public int mo59291ZU() {
        YoT yoT = this.qjy;
        if (yoT == null) {
            return 0;
        }
        return yoT.YFl();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: ZU */
    public void mo59292ZU(int i3) {
        this.f66669kU = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: Zu */
    public boolean mo59293Zu() {
        List<Integer> listM59395tN;
        return (mo59327lu() == null || (listM59395tN = mo59327lu().m59395tN()) == null || !listM59395tN.contains(57)) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public String aIu() {
        return this.f66694zB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void aIu(int i3) {
        this.f66630EQ = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void aIu(String str) {
        this.f66677mn = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int agS() {
        return this.f66626Af;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: bT */
    public String mo59294bT() {
        return this.QGo;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: bZ */
    public int mo59295bZ() {
        return this.DjU;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: bZ */
    public void mo59296bZ(int i3) {
        this.f66667jz = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: bZ */
    public void mo59297bZ(String str) {
        this.VOe = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: bg */
    public String mo59298bg() {
        return this.JGG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean blt() {
        return this.f66643Pj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public String bwE() {
        return this.f66647Uv;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    @Nullable
    /* JADX INFO: renamed from: cC */
    public String mo59299cC() {
        C6734tN c6734tNMo59314in = mo59314in();
        if (c6734tNMo59314in == null || TextUtils.isEmpty(c6734tNMo59314in.YFl())) {
            return null;
        }
        return c6734tNMo59314in.YFl();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int dBO() {
        return this.f66693yn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public C6709EH dGX() {
        return this.pDU;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: dU */
    public int mo59300dU() {
        return this.Gmi;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int dXO() {
        return this.f66646UT;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void dXO(int i3) {
        this.ECi = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void dXO(String str) {
        this.QGo = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: dc */
    public C5500Sg mo59301dc() {
        return this.f66695zG;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: dd */
    public String mo59302dd() {
        return this.wXo;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: eA */
    public void mo59303eA() {
        this.f66671ks = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: eT */
    public AlY mo59304eT() {
        return this.f66656dc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: eT */
    public void mo59305eT(int i3) {
        this.f66697zz = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: eT */
    public void mo59306eT(String str) {
        this.f66660hQ = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: ep */
    public int mo59307ep() {
        return this.rog;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Wwa wwa = (Wwa) obj;
            if (this.f66649YI.equals(wwa.mo59374zz()) && this.f66677mn.equals(wwa.uGS())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean fIu() {
        return this.xSx == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean fcp() {
        if (mo59368yn() && !xSx()) {
            int iNextInt = new Random().nextInt(100);
            C6710GA c6710ga = this.dBO;
            if (c6710ga != null && iNextInt < c6710ga.m59207tN()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: hQ */
    public NjR mo59308hQ() {
        return this.f66657dd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: hQ */
    public void mo59309hQ(int i3) {
        this.f66686qf = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: hf */
    public boolean mo59310hf() {
        return mo59283Uv() == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: iY */
    public boolean mo59311iY() {
        return this.f66630EQ == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: ib */
    public List<String> mo59312ib() {
        return this.qsH;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: id */
    public boolean mo59313id() {
        return mo59283Uv() == 3 || mo59283Uv() == 4;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: in */
    public C6734tN mo59314in() {
        return this.f66633Ga;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: iv */
    public boolean mo59315iv() {
        return mo59283Uv() == 8;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public String ivp() {
        JSONObject jSONObjectMo59254JB;
        String strOptString = this.EAq;
        if (TextUtils.isEmpty(strOptString) && (jSONObjectMo59254JB = mo59254JB()) != null) {
            strOptString = jSONObjectMo59254JB.optString("req_id", "");
            Cfr(strOptString);
        }
        return strOptString == null ? "" : strOptString;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public long iyg() {
        return this.f66689vc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean jqV() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: ju */
    public String m59316ju() {
        return this.uGS;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: jz */
    public boolean mo59317jz() {
        if (this.DSW.isEmpty()) {
            return false;
        }
        if (this.Cfr == 4 && this.DSW.size() < 3) {
            return false;
        }
        Iterator<C6709EH> it = this.DSW.iterator();
        while (it.hasNext()) {
            if (!it.next().m59205wN()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: kA */
    public JSONObject mo59318kA() {
        return this.f66650YP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: kU */
    public int mo59319kU() {
        JSONObject jSONObjectMo59254JB = mo59254JB();
        if (jSONObjectMo59254JB != null) {
            return jSONObjectMo59254JB.optInt("rit", 0);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public String kYz() {
        JSONObject jSONObjectMo59254JB;
        if (this.f66681oc == null && (jSONObjectMo59254JB = mo59254JB()) != null) {
            this.f66681oc = jSONObjectMo59254JB.optString(BidResponsedEx.KEY_CID, "");
        }
        return this.f66681oc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: ko */
    public int mo59320ko() {
        return this.f66658eT;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: ks */
    public double mo59321ks() {
        return m59234vc(mo59254JB());
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: lG */
    public int mo59322lG() {
        return this.f66631GA;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: lG */
    public void mo59323lG(int i3) {
        this.Cqy = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: lG */
    public void mo59324lG(String str) {
        this.f66641Ne = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: lL */
    public String mo59325lL() {
        if (!TextUtils.isEmpty(this.f66641Ne)) {
            return this.f66641Ne;
        }
        Context contextYFl = C6707lG.YFl();
        int iMo59320ko = mo59320ko();
        if (iMo59320ko != 2 && iMo59320ko != 3) {
            if (iMo59320ko == 4) {
                return contextYFl != null ? C6133qO.YFl(contextYFl, "tt_video_download_apk") : this.f66641Ne;
            }
            if (iMo59320ko != 8) {
                return this.f66641Ne;
            }
        }
        return contextYFl != null ? C6133qO.YFl(contextYFl, "tt_video_mobile_go_detail") : this.f66641Ne;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: lX */
    public boolean mo59326lX() {
        return this.f66690wN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: lu */
    public Wwa.YFl mo59327lu() {
        return this.f66637Jc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: lu */
    public void mo59328lu(int i3) {
        this.UZM = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: mB */
    public void mo59329mB(int i3) {
        this.f66691ww = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: mB */
    public boolean mo59330mB() {
        Wwa.YFl yFl = this.f66637Jc;
        if (yFl != null) {
            return !TextUtils.isEmpty(yFl.m59387GA());
        }
        int i3 = this.f66663ib;
        return i3 == 9 || i3 == 10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: mn */
    public int mo59331mn() {
        return this.f66673lL;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: mn */
    public void mo59332mn(int i3) {
        this.f66635JT = i3;
    }

    public int myS() {
        return this.xSx;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: nc */
    public C6736wN mo59333nc() {
        return this.iyg;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: nc */
    public void mo59334nc(int i3) {
        this.f66628Bn = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: nc */
    public void mo59335nc(String str) {
        this.f66644RX = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: ni */
    public JSONObject mo59336ni() {
        Object objM59520tN;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("interaction_type", mo59320ko());
            jSONObject.put(Wwa.f66699tN, myS());
            jSONObject.put("interaction_method", mo59322lG());
            jSONObject.put(Wwa.f66698Sg, QmD());
            jSONObject.put(Wwa.AlY, mo59236Bh());
            jSONObject.put("target_url", Cqy());
            jSONObject.put("app_log_url", Vmj());
            jSONObject.put("gecko_id", DjU());
            jSONObject.put("extension", wqc());
            jSONObject.put("ad_id", mo59374zz());
            jSONObject.put("source", mo59371zG());
            jSONObject.put("app_name", Cxk());
            jSONObject.put("screenshot", mo59348rE());
            jSONObject.put("dislike_control", QXK());
            jSONObject.put("play_bar_show_time", mo59331mn());
            jSONObject.put("play_bar_style", Cfr());
            jSONObject.put("if_block_lp", m59349rQ());
            jSONObject.put("cache_sort", utE());
            jSONObject.put("if_sp_cache", BJG());
            jSONObject.put("render_control", mo59266Ne());
            jSONObject.put("mrc_report", this.f66686qf);
            jSONObject.put("isMrcReportFinish", this.HVP);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C14170v8.h.f104138G0, mo59344qO());
            jSONObject2.put("other", Wwa());
            jSONObject.put("set_click_type", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(CampaignEx.JSON_KEY_REWARD_NAME, aIu());
            jSONObject3.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, wXo());
            jSONObject.put("reward_data", jSONObject3);
            if (!TextUtils.isEmpty(mo59357vc()) && !TextUtils.isEmpty(DSW())) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("adchoices_icon", mo59357vc());
                jSONObject4.put("adchoices_url", DSW());
                jSONObject.put("dsp_adchoices", jSONObject4);
            }
            C6709EH c6709ehDGX = dGX();
            if (c6709ehDGX != null && !TextUtils.isEmpty(c6709ehDGX.YFl())) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("url", c6709ehDGX.YFl());
                jSONObject5.put("height", c6709ehDGX.m59203tN());
                jSONObject5.put("width", c6709ehDGX.m59200Sg());
                jSONObject.put("icon", jSONObject5);
            }
            C6709EH c6709ehMo59261Ld = mo59261Ld();
            if (c6709ehMo59261Ld != null && !TextUtils.isEmpty(c6709ehMo59261Ld.YFl())) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("url", c6709ehMo59261Ld.YFl());
                jSONObject6.put("height", c6709ehMo59261Ld.m59203tN());
                jSONObject6.put("width", c6709ehMo59261Ld.m59200Sg());
                jSONObject.put("cover_image", jSONObject6);
            }
            Object objMo59318kA = mo59318kA();
            if (objMo59318kA != null) {
                jSONObject.put("session_params", objMo59318kA);
            }
            NjR njRMo59308hQ = mo59308hQ();
            if (njRMo59308hQ != null) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("click_upper_content_area", njRMo59308hQ.YFl);
                jSONObject7.put("click_upper_non_content_area", njRMo59308hQ.f66616Sg);
                jSONObject7.put("click_lower_content_area", njRMo59308hQ.f66617tN);
                jSONObject7.put("click_lower_non_content_area", njRMo59308hQ.AlY);
                jSONObject7.put("click_button_area", njRMo59308hQ.f66619wN);
                jSONObject7.put("click_video_area", njRMo59308hQ.f66618vc);
                jSONObject.put("click_area", jSONObject7);
            }
            C6736wN c6736wNMo59333nc = mo59333nc();
            if (c6736wNMo59333nc != null) {
                jSONObject.put("arbitrage_interceptor_params", c6736wNMo59333nc.qsH());
            }
            AdSlot adSlotMo59342pq = mo59342pq();
            if (adSlotMo59342pq != null) {
                jSONObject.put("adslot", adSlotMo59342pq.toJsonObj());
            }
            List<C6709EH> listMo59284VB = mo59284VB();
            if (listMo59284VB != null) {
                JSONArray jSONArray = new JSONArray();
                for (C6709EH c6709eh : listMo59284VB) {
                    JSONObject jSONObject8 = new JSONObject();
                    jSONObject8.put("url", c6709eh.YFl());
                    jSONObject8.put("height", c6709eh.m59203tN());
                    jSONObject8.put("width", c6709eh.m59200Sg());
                    jSONObject8.put("image_preview", c6709eh.m59204vc());
                    jSONObject8.put("image_key", c6709eh.DSW());
                    jSONArray.put(jSONObject8);
                }
                jSONObject.put("image", jSONArray);
            }
            List<String> listMo59271RX = mo59271RX();
            if (listMo59271RX != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it = listMo59271RX.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(it.next());
                }
                jSONObject.put("show_url", jSONArray2);
            }
            List<String> listMo59356tQ = mo59356tQ();
            if (listMo59356tQ != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator<String> it2 = listMo59356tQ.iterator();
                while (it2.hasNext()) {
                    jSONArray3.put(it2.next());
                }
                jSONObject.put(CampaignEx.JSON_KEY_CLICK_URL, jSONArray3);
            }
            List<String> listMo59312ib = mo59312ib();
            if (listMo59312ib != null) {
                JSONArray jSONArray4 = new JSONArray();
                Iterator<String> it3 = listMo59312ib.iterator();
                while (it3.hasNext()) {
                    jSONArray4.put(it3.next());
                }
                jSONObject.put("play_start", jSONArray4);
            }
            jSONObject.put("phone_num", mo59258Jc());
            jSONObject.put("title", Hjb());
            jSONObject.put("description", mo59302dd());
            jSONObject.put("ext", uGS());
            jSONObject.put("image_mode", ZLB());
            jSONObject.put("cover_click_area", m59239Cl());
            jSONObject.put("intercept_flag", OIY());
            jSONObject.put("button_text", mo59325lL());
            jSONObject.put("ad_logo", m59259KY());
            jSONObject.put("video_adaptation", dXO());
            jSONObject.put("feed_video_opentype", mo59295bZ());
            jSONObject.put("orientation", SVa());
            jSONObject.put("aspect_ratio", qjy());
            C6734tN c6734tNMo59314in = mo59314in();
            if (c6734tNMo59314in != null) {
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("app_name", c6734tNMo59314in.m59502Sg());
                jSONObject9.put("package_name", c6734tNMo59314in.m59505tN());
                jSONObject9.put(DownloadModel.DOWNLOAD_URL, c6734tNMo59314in.YFl());
                jSONObject9.put("score", c6734tNMo59314in.AlY());
                jSONObject9.put("comment_num", c6734tNMo59314in.m59508wN());
                jSONObject9.put(CampaignEx.JSON_KEY_APP_SIZE, c6734tNMo59314in.m59507vc());
                jSONObject9.put("app_category", c6734tNMo59314in.DSW());
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject9);
            }
            C6715eT c6715eTMo59237Bn = mo59237Bn();
            if (c6715eTMo59237Bn != null) {
                JSONObject jSONObject10 = new JSONObject();
                jSONObject10.put("deeplink_url", c6715eTMo59237Bn.YFl());
                jSONObject10.put("fallback_url", c6715eTMo59237Bn.m59420Sg());
                jSONObject10.put("fallback_type", c6715eTMo59237Bn.m59422tN());
                jSONObject.put(CampaignEx.JSON_KEY_DEEP_LINK_URL, jSONObject10);
            }
            wXo wxoAXS = AXS();
            if (wxoAXS != null && (objM59520tN = wxoAXS.m59520tN()) != null) {
                jSONObject.put("oem", objM59520tN);
            }
            List<FilterWord> listMo59282UT = mo59282UT();
            if (listMo59282UT != null) {
                JSONArray jSONArray5 = new JSONArray();
                Iterator<FilterWord> it4 = listMo59282UT.iterator();
                while (it4.hasNext()) {
                    JSONObject jSONObjectM59233Sg = m59233Sg(it4.next());
                    if (jSONObjectM59233Sg != null) {
                        jSONArray5.put(jSONObjectM59233Sg);
                    }
                }
                jSONObject.put("filter_words", jSONArray5);
            }
            mo59240EH().YFl(jSONObject);
            jSONObject.put("count_down", Tei());
            jSONObject.put("expiration_time", mo59289YP());
            C5500Sg c5500SgMo59373zl = mo59373zl();
            if (c5500SgMo59373zl != null) {
                jSONObject.put("video", c5500SgMo59373zl.m55733n());
            }
            C5500Sg c5500SgMo59301dc = mo59301dc();
            if (c5500SgMo59301dc != null) {
                jSONObject.put("h265_video", c5500SgMo59301dc.m55733n());
            }
            jSONObject.put("video_encode_type", agS());
            JSONObject jSONObject11 = new JSONObject();
            jSONObject11.put("if_send_click", mo59291ZU());
            jSONObject.put("download_conf", jSONObject11);
            if (AfY() != null) {
                JSONObject jSONObject12 = new JSONObject();
                Set<Map.Entry<String, Object>> setEntrySet = AfY().entrySet();
                if (!setEntrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : setEntrySet) {
                        jSONObject12.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("media_ext", jSONObject12);
            }
            Wwa.YFl yFlMo59327lu = mo59327lu();
            if (yFlMo59327lu != null) {
                JSONObject jSONObject13 = new JSONObject();
                jSONObject13.put("id", yFlMo59327lu.m59397vc());
                jSONObject13.put("md5", yFlMo59327lu.DSW());
                jSONObject13.put("url", yFlMo59327lu.qsH());
                jSONObject13.put("data", yFlMo59327lu.NjR());
                jSONObject13.put("diff_data", yFlMo59327lu.m59393nc());
                jSONObject13.put("version", yFlMo59327lu.m59399wN());
                jSONObject13.put("dynamic_creative", yFlMo59327lu.m59390eT());
                jSONObject13.put("engine_version", yFlMo59327lu.m59387GA());
                jSONObject13.put("ugen_data", yFlMo59327lu.m59392lG());
                jSONObject13.put("ugen_md5", yFlMo59327lu.rkt());
                jSONObject13.put("ugen_url", yFlMo59327lu.m59386EH());
                jSONObject.put("tpl_info", jSONObject13);
            }
            UZM uzm = this.f66666iv;
            if (uzm != null) {
                jSONObject.put("tpl_info_v3", uzm.m59230vc());
            }
            jSONObject.put("dynamic_creative", zlC());
            jSONObject.put("creative_extra", mo59369zB());
            jSONObject.put("market_url", m59316ju());
            jSONObject.put("auction_price", mo59251Ga());
            jSONObject.put("ad_info", m59285Wm());
            jSONObject.put("is_package_open", mo59300dU());
            jSONObject.put("playable_duration_time", VJb());
            jSONObject.put("playable_endcard_close_time", IXB());
            jSONObject.put("endcard_close_time", mo59367xg());
            JSONObject jSONObject14 = new JSONObject();
            jSONObject14.put("render_sequence", UZM());
            jSONObject14.put("backup_render_control", mo59286YI());
            jSONObject14.put("reserve_time", mo59307ep());
            jSONObject14.put("render_thread", mo59262Lx());
            jSONObject.put("render", jSONObject14);
            if (this.f66651ZS == null) {
                C6716lG c6716lG = new C6716lG();
                this.f66651ZS = c6716lG;
                c6716lG.YFl("");
                this.f66651ZS.YFl(10L);
                this.f66651ZS.m59424Sg(20L);
                this.f66651ZS.m59426tN(10L);
                this.f66651ZS.AlY(20L);
            }
            JSONObject jSONObject15 = new JSONObject();
            jSONObject15.put("onlylp_loading_maxtime", this.f66651ZS.YFl());
            jSONObject15.put("straight_lp_showtime", this.f66651ZS.m59423Sg());
            jSONObject15.put("onlyagg_loading_maxtime", this.f66651ZS.m59425tN());
            jSONObject15.put("straight_agg_showtime", this.f66651ZS.AlY());
            jSONObject15.put("loading_text", this.f66651ZS.m59427wN());
            jSONObject.put("interaction_method_params", jSONObject15);
            JSONObject jSONObject16 = new JSONObject();
            jSONObject16.put("splash_clickarea", YoT());
            jSONObject16.put("splash_layout_id", mo59245GA());
            jSONObject16.put("load_wait_time", pDU());
            jSONObject.put("splash_control", jSONObject16);
            if (mo59290ZS()) {
                jSONObject.put("dsp_html", this.wqc);
            }
            if (mo59368yn()) {
                jSONObject.put("vast_json", this.f66683pm.m59014nc());
            }
            jSONObject.put("dsp_material_type", mo59257Ja());
            jSONObject.put("deep_link_appname", this.VOe);
            jSONObject.put("landing_page_download_clicktype", this.UZM);
            C6710GA c6710ga = this.dBO;
            if (c6710ga != null) {
                jSONObject.put("dsp_style", c6710ga.m59208wN());
            }
            jSONObject.put("jump_probability", this.f66634JB);
            jSONObject.put("identificationOverlayContent", this.f66647Uv);
            if (this.f66664id != null) {
                JSONObject jSONObject17 = new JSONObject();
                jSONObject17.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, this.f66664id.YFl(this.TMt));
                jSONObject.put("ugen", jSONObject17);
            }
            jSONObject.put("preload_h5_type", rnG());
            jSONObject.put("hasReportShow", this.ivp);
            jSONObject.put("endcard_creative", this.QGo);
            jSONObject.put("image_stay", this.fcp);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: oa */
    public long mo59337oa() {
        if (this.f66640Lx < 0) {
            JSONObject jSONObjectMo59254JB = mo59254JB();
            if (jSONObjectMo59254JB != null) {
                this.f66640Lx = jSONObjectMo59254JB.optLong("ad_id", 0L);
            } else {
                this.f66640Lx = 0L;
            }
        }
        return this.f66640Lx;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: oc */
    public boolean mo59338oc() {
        int i3 = this.YoT;
        return (i3 == 2 || i3 == 1) && 3 == this.f66658eT;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: on */
    public void mo59339on() {
        this.f66654cC = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public long pDU() {
        AlY alY = this.f66656dc;
        if (alY == null) {
            return 0L;
        }
        return alY.m59198tN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void pDU(int i3) {
        this.f66687rE = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void pDU(String str) {
        this.f66672lG = str;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: pE */
    public boolean mo59340pE() {
        int iM59206Sg;
        if (!xSx()) {
            int iNextInt = new Random().nextInt(100);
            if (mo59368yn()) {
                C6710GA c6710ga = this.dBO;
                if (c6710ga != null) {
                    iM59206Sg = c6710ga.m59206Sg();
                } else {
                    iM59206Sg = 0;
                }
            } else if (C6711Ne.m59213Sg(this)) {
                iM59206Sg = 0;
            } else {
                iM59206Sg = this.f66634JB;
            }
            if (iNextInt < iM59206Sg) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: pm */
    public int mo59341pm() {
        JSONObject jSONObject = this.JwO;
        if (jSONObject != null) {
            return jSONObject.optInt("easy_playable_skip_duration", 0);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: pq */
    public AdSlot mo59342pq() {
        return this.Vmj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: pq */
    public void mo59343pq(int i3) {
        this.rog = Math.max(0, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: qO */
    public int mo59344qO() {
        return this.IXB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: qO */
    public void mo59345qO(int i3) {
        this.f66658eT = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: qO */
    public void mo59346qO(String str) {
        this.f66684pq = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: qf */
    public void mo59347qf() {
        this.HVP = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public float qjy() {
        if (this.Gnp <= 0.0f) {
            this.Gnp = 100.0f;
        }
        return (this.Gnp * 1000.0f) / 1000.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void qsH(int i3) {
        this.Hjb = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void qsH(String str) {
        this.f66679ni = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void qsH(boolean z2) {
        this.ivp = z2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean qsH() {
        return (TextUtils.isEmpty(mo59357vc()) || TextUtils.isEmpty(DSW())) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: rE */
    public boolean mo59348rE() {
        return this.f66639Ld;
    }

    /* JADX INFO: renamed from: rQ */
    public int m59349rQ() {
        return this.ZLB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int rkt() {
        return this.YoT;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void rkt(int i3) {
        this.f66652ZU = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void rkt(String str) {
        this.wXo = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int rnG() {
        return this.f66669kU;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int rog() {
        return this.dGX;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: tN */
    public void mo59350tN(int i3) {
        this.Sco = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: tN */
    public void mo59351tN(long j3) {
        this.f66689vc = j3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: tN */
    public void mo59352tN(C5500Sg c5500Sg) {
        this.f66695zG = c5500Sg;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: tN */
    public void mo59353tN(C6709EH c6709eh) {
        this.DSW.add(c6709eh);
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: tN */
    public void mo59354tN(JSONObject jSONObject) {
        this.f66650YP = jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: tN */
    public void mo59355tN(boolean z2) {
        this.f66627Bh = z2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: tQ */
    public List<String> mo59356tQ() {
        return this.f66685qO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int toy() {
        return this.UZM;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public String uGS() {
        return this.f66677mn;
    }

    public int utE() {
        return this.f66687rE;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: vc */
    public String mo59357vc() {
        return this.agS;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: vc */
    public void mo59358vc(int i3) {
        this.DjU = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: vc */
    public void mo59359vc(String str) {
        this.f66696zl = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: vc */
    public void mo59360vc(boolean z2) {
        this.f66690wN = z2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: wN */
    public void mo59361wN(int i3) {
        this.ZLB = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: wN */
    public void mo59362wN(String str) {
        this.agS = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: wN */
    public void mo59363wN(JSONObject jSONObject) {
        this.JwO = jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: wN */
    public void mo59364wN(boolean z2) {
        this.Xrd = z2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: wN */
    public boolean mo59365wN() {
        return this.f66662iY;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int wXo() {
        return this.Sco;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void wXo(int i3) {
        this.OPr = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public void wXo(String str) {
        this.SVa = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public JSONObject wqc() {
        return this.JwO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: ww */
    public boolean mo59366ww() {
        C5500Sg c5500Sg = this.BPI;
        return c5500Sg == null || c5500Sg.m55706A() != 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public boolean xSx() {
        return this.f66678nc.YFl > 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: xg */
    public int mo59367xg() {
        return this.VJb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: yn */
    public boolean mo59368yn() {
        int i3 = this.f66691ww;
        return (i3 == 1 || i3 == 3) && mo59235Af() != null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    public int ynx() {
        try {
            JSONObject jSONObjectMo59254JB = mo59254JB();
            if (jSONObjectMo59254JB != null) {
                return jSONObjectMo59254JB.optInt("rec_clk", 0);
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: zB */
    public String mo59369zB() {
        return this.f66644RX;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: zB */
    public void mo59370zB(int i3) {
        this.dGX = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: zG */
    public String mo59371zG() {
        return this.f66660hQ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: zG */
    public void mo59372zG(int i3) {
        this.fcp = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: zl */
    public C5500Sg mo59373zl() {
        return this.f66670ko;
    }

    public JSONObject zlC() {
        return this.f66661hf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.model.Wwa
    /* JADX INFO: renamed from: zz */
    public String mo59374zz() {
        return this.f66649YI;
    }
}
