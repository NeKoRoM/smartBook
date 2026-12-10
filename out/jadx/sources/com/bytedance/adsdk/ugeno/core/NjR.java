package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.bytedance.adsdk.ugeno.p106tN.C5888Sg;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class NjR {
    private InterfaceC5881vc AlY;
    private InterfaceC5871GA DSW;
    private String NjR;

    /* JADX INFO: renamed from: Sg */
    private JSONObject f63617Sg;
    private Context YFl;

    /* JADX INFO: renamed from: eT */
    private JSONObject f63618eT;

    /* JADX INFO: renamed from: nc */
    private qsH f63619nc;
    private C5882wN qsH;

    /* JADX INFO: renamed from: tN */
    private AbstractViewOnTouchListenerC5858Sg<View> f63620tN;

    /* JADX INFO: renamed from: vc */
    private InterfaceC5870EH f63621vc;

    /* JADX INFO: renamed from: wN */
    private YoT f63622wN;
    private boolean YoT = true;

    /* JADX INFO: renamed from: GA */
    private boolean f63616GA = false;

    public NjR(Context context) {
        this.YFl = context;
    }

    private void YFl(AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858Sg) {
        List<AbstractViewOnTouchListenerC5858Sg<View>> listYFl;
        if (abstractViewOnTouchListenerC5858Sg == null) {
            return;
        }
        JSONObject jSONObjectM56524Ne = abstractViewOnTouchListenerC5858Sg.m56524Ne();
        Iterator<String> itKeys = jSONObjectM56524Ne.keys();
        com.bytedance.adsdk.ugeno.p103Sg.YFl yFlDXO = abstractViewOnTouchListenerC5858Sg.dXO();
        com.bytedance.adsdk.ugeno.p103Sg.YFl.C28263YFl c28263YFlMo56504tN = yFlDXO != null ? yFlDXO.mo56504tN() : null;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strYFl = C5888Sg.YFl(jSONObjectM56524Ne.optString(next), this.f63617Sg);
            abstractViewOnTouchListenerC5858Sg.YFl(next, strYFl);
            if (c28263YFlMo56504tN != null) {
                c28263YFlMo56504tN.YFl(this.YFl, next, strYFl);
            }
        }
        abstractViewOnTouchListenerC5858Sg.YFl(this.AlY);
        abstractViewOnTouchListenerC5858Sg.YFl(this.f63622wN);
        abstractViewOnTouchListenerC5858Sg.YFl(this.DSW);
        if ((abstractViewOnTouchListenerC5858Sg instanceof com.bytedance.adsdk.ugeno.p103Sg.YFl) && (listYFl = ((com.bytedance.adsdk.ugeno.p103Sg.YFl) abstractViewOnTouchListenerC5858Sg).YFl()) != null && listYFl.size() > 0) {
            Iterator<AbstractViewOnTouchListenerC5858Sg<View>> it = listYFl.iterator();
            while (it.hasNext()) {
                YFl(it.next());
            }
        }
        if (c28263YFlMo56504tN != null) {
            abstractViewOnTouchListenerC5858Sg.YFl(c28263YFlMo56504tN.YFl());
        }
        abstractViewOnTouchListenerC5858Sg.mo56466Sg();
    }

    /* JADX INFO: renamed from: Sg */
    public AbstractViewOnTouchListenerC5858Sg<View> m56572Sg(C5882wN.YFl yFl, AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858Sg) {
        List<C5882wN.YFl> listM56602tN;
        com.bytedance.adsdk.ugeno.p103Sg.YFl.C28263YFl c28263YFlMo56504tN = null;
        if (!C5882wN.YFl(yFl)) {
            return null;
        }
        String strM56607tN = yFl.m56607tN();
        C5872Sg c5872SgYFl = AlY.YFl(strM56607tN);
        if (c5872SgYFl == null) {
            Log.d("UGTemplateEngine", "not found component ".concat(String.valueOf(strM56607tN)));
            return null;
        }
        AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858SgYFl = c5872SgYFl.YFl(this.YFl);
        if (abstractViewOnTouchListenerC5858SgYFl == null) {
            return null;
        }
        abstractViewOnTouchListenerC5858SgYFl.m56543tN(C5888Sg.YFl(yFl.YFl(), this.f63617Sg));
        abstractViewOnTouchListenerC5858SgYFl.AlY(strM56607tN);
        abstractViewOnTouchListenerC5858SgYFl.m56529Sg(yFl.AlY());
        abstractViewOnTouchListenerC5858SgYFl.YFl(yFl);
        abstractViewOnTouchListenerC5858SgYFl.YFl(this.f63619nc);
        if (abstractViewOnTouchListenerC5858Sg instanceof com.bytedance.adsdk.ugeno.p103Sg.YFl) {
            com.bytedance.adsdk.ugeno.p103Sg.YFl yFl2 = (com.bytedance.adsdk.ugeno.p103Sg.YFl) abstractViewOnTouchListenerC5858Sg;
            abstractViewOnTouchListenerC5858SgYFl.YFl(yFl2);
            c28263YFlMo56504tN = yFl2.mo56504tN();
        }
        Iterator<String> itKeys = yFl.AlY().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strYFl = C5888Sg.YFl(yFl.AlY().optString(next), this.f63617Sg);
            abstractViewOnTouchListenerC5858SgYFl.YFl(next, strYFl);
            if (c28263YFlMo56504tN != null) {
                c28263YFlMo56504tN.YFl(this.YFl, next, strYFl);
            }
        }
        if (abstractViewOnTouchListenerC5858SgYFl instanceof com.bytedance.adsdk.ugeno.p103Sg.YFl) {
            List<C5882wN.YFl> listM56608wN = yFl.m56608wN();
            if (listM56608wN == null || listM56608wN.size() <= 0) {
                if (TextUtils.equals(abstractViewOnTouchListenerC5858SgYFl.m56535hQ(), "RecyclerLayout") && (listM56602tN = this.qsH.m56602tN()) != null && listM56602tN.size() > 0) {
                    Iterator<C5882wN.YFl> it = listM56602tN.iterator();
                    while (it.hasNext()) {
                        AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858SgM56572Sg = m56572Sg(it.next(), abstractViewOnTouchListenerC5858SgYFl);
                        if (abstractViewOnTouchListenerC5858SgM56572Sg != null && abstractViewOnTouchListenerC5858SgM56572Sg.m56546zB()) {
                            ((com.bytedance.adsdk.ugeno.p103Sg.YFl) abstractViewOnTouchListenerC5858SgYFl).YFl(abstractViewOnTouchListenerC5858SgM56572Sg);
                        }
                    }
                }
                return abstractViewOnTouchListenerC5858SgYFl;
            }
            if (TextUtils.equals(abstractViewOnTouchListenerC5858SgYFl.m56535hQ(), "Swiper") && listM56608wN.size() != 1) {
                Log.e("UGTemplateEngine", "Swiper must be only one widget");
            }
            Iterator<C5882wN.YFl> it2 = listM56608wN.iterator();
            while (it2.hasNext()) {
                AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858SgM56572Sg2 = m56572Sg(it2.next(), abstractViewOnTouchListenerC5858SgYFl);
                if (abstractViewOnTouchListenerC5858SgM56572Sg2 != null && abstractViewOnTouchListenerC5858SgM56572Sg2.m56546zB()) {
                    ((com.bytedance.adsdk.ugeno.p103Sg.YFl) abstractViewOnTouchListenerC5858SgYFl).YFl(abstractViewOnTouchListenerC5858SgM56572Sg2);
                }
            }
        }
        if (c28263YFlMo56504tN != null) {
            abstractViewOnTouchListenerC5858SgYFl.YFl(c28263YFlMo56504tN.YFl());
        }
        this.f63620tN = abstractViewOnTouchListenerC5858SgYFl;
        return abstractViewOnTouchListenerC5858SgYFl;
    }

    /* JADX INFO: renamed from: Sg */
    public void m56573Sg(JSONObject jSONObject) {
        InterfaceC5870EH interfaceC5870EH = this.f63621vc;
        if (interfaceC5870EH != null) {
            interfaceC5870EH.mo56571tN();
        }
        this.f63617Sg = jSONObject;
        YFl(this.f63620tN, jSONObject);
        YFl(this.f63620tN);
        if (this.f63621vc != null) {
            pDU pdu = new pDU();
            pdu.YFl(0);
            pdu.YFl(this.f63620tN);
            this.f63621vc.YFl(pdu);
        }
    }

    public AbstractViewOnTouchListenerC5858Sg<View> YFl(C5882wN.YFl yFl, AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858Sg) {
        List<C5882wN.YFl> listM56602tN;
        com.bytedance.adsdk.ugeno.p103Sg.YFl.C28263YFl c28263YFlMo56504tN = null;
        if (!C5882wN.YFl(yFl)) {
            return null;
        }
        String strM56607tN = yFl.m56607tN();
        C5872Sg c5872SgYFl = AlY.YFl(strM56607tN);
        if (c5872SgYFl == null) {
            Log.d("UGTemplateEngine", "not found component ".concat(String.valueOf(strM56607tN)));
            return null;
        }
        AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858SgYFl = c5872SgYFl.YFl(this.YFl);
        if (abstractViewOnTouchListenerC5858SgYFl == null) {
            return null;
        }
        JSONObject jSONObjectAlY = yFl.AlY();
        abstractViewOnTouchListenerC5858SgYFl.m56543tN(C5888Sg.YFl(yFl.YFl(), this.f63617Sg));
        abstractViewOnTouchListenerC5858SgYFl.AlY(strM56607tN);
        abstractViewOnTouchListenerC5858SgYFl.m56529Sg(jSONObjectAlY);
        abstractViewOnTouchListenerC5858SgYFl.YFl(yFl);
        abstractViewOnTouchListenerC5858SgYFl.YFl(this.qsH.AlY());
        abstractViewOnTouchListenerC5858SgYFl.YFl(this.f63619nc);
        Iterator<String> itKeys = jSONObjectAlY.keys();
        if (abstractViewOnTouchListenerC5858Sg instanceof com.bytedance.adsdk.ugeno.p103Sg.YFl) {
            com.bytedance.adsdk.ugeno.p103Sg.YFl yFl2 = (com.bytedance.adsdk.ugeno.p103Sg.YFl) abstractViewOnTouchListenerC5858Sg;
            c28263YFlMo56504tN = yFl2.mo56504tN();
            abstractViewOnTouchListenerC5858SgYFl.YFl(yFl2);
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strYFl = C5888Sg.YFl(jSONObjectAlY.optString(next), this.f63617Sg);
            abstractViewOnTouchListenerC5858SgYFl.YFl(next, strYFl);
            if (c28263YFlMo56504tN != null) {
                c28263YFlMo56504tN.YFl(this.YFl, next, strYFl);
            }
        }
        if (c28263YFlMo56504tN != null) {
            abstractViewOnTouchListenerC5858SgYFl.YFl(c28263YFlMo56504tN.YFl());
        }
        if (abstractViewOnTouchListenerC5858SgYFl instanceof com.bytedance.adsdk.ugeno.p103Sg.YFl) {
            List<C5882wN.YFl> listM56608wN = yFl.m56608wN();
            if (listM56608wN == null || listM56608wN.size() <= 0) {
                if (TextUtils.equals(abstractViewOnTouchListenerC5858SgYFl.m56535hQ(), "RecyclerLayout") && (listM56602tN = this.qsH.m56602tN()) != null && listM56602tN.size() > 0) {
                    Iterator<C5882wN.YFl> it = listM56602tN.iterator();
                    while (it.hasNext()) {
                        AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858SgYFl2 = YFl(it.next(), (AbstractViewOnTouchListenerC5858Sg<View>) abstractViewOnTouchListenerC5858SgYFl);
                        if (abstractViewOnTouchListenerC5858SgYFl2 != null && abstractViewOnTouchListenerC5858SgYFl2.m56546zB()) {
                            ((com.bytedance.adsdk.ugeno.p103Sg.YFl) abstractViewOnTouchListenerC5858SgYFl).YFl(abstractViewOnTouchListenerC5858SgYFl2);
                        }
                    }
                }
                return abstractViewOnTouchListenerC5858SgYFl;
            }
            if (TextUtils.equals(abstractViewOnTouchListenerC5858SgYFl.m56535hQ(), "Swiper") && listM56608wN.size() != 1) {
                Log.e("UGTemplateEngine", "Swiper must be only one widget");
            }
            Iterator<C5882wN.YFl> it2 = listM56608wN.iterator();
            while (it2.hasNext()) {
                AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858SgYFl3 = YFl(it2.next(), (AbstractViewOnTouchListenerC5858Sg<View>) abstractViewOnTouchListenerC5858SgYFl);
                if (abstractViewOnTouchListenerC5858SgYFl3 != null && abstractViewOnTouchListenerC5858SgYFl3.m56546zB()) {
                    ((com.bytedance.adsdk.ugeno.p103Sg.YFl) abstractViewOnTouchListenerC5858SgYFl).YFl(abstractViewOnTouchListenerC5858SgYFl3, abstractViewOnTouchListenerC5858SgYFl3.UZM());
                }
            }
        }
        this.f63620tN = abstractViewOnTouchListenerC5858SgYFl;
        return abstractViewOnTouchListenerC5858SgYFl;
    }

    public AbstractViewOnTouchListenerC5858Sg<View> YFl(JSONObject jSONObject) {
        InterfaceC5870EH interfaceC5870EH = this.f63621vc;
        if (interfaceC5870EH != null) {
            interfaceC5870EH.YFl();
        }
        C5882wN c5882wN = new C5882wN(jSONObject, this.f63617Sg);
        this.qsH = c5882wN;
        YoT yoT = this.f63622wN;
        if (yoT instanceof com.bytedance.adsdk.ugeno.core.YFl.YFl) {
            ((com.bytedance.adsdk.ugeno.core.YFl.YFl) yoT).YFl(c5882wN.m56601Sg());
        }
        this.f63620tN = m56572Sg(this.qsH.YFl(), null);
        InterfaceC5870EH interfaceC5870EH2 = this.f63621vc;
        if (interfaceC5870EH2 != null) {
            interfaceC5870EH2.mo56570Sg();
            this.f63620tN.YFl(this.f63621vc);
        }
        return this.f63620tN;
    }

    public AbstractViewOnTouchListenerC5858Sg<View> YFl(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.f63617Sg = jSONObject2;
        InterfaceC5870EH interfaceC5870EH = this.f63621vc;
        if (interfaceC5870EH != null) {
            interfaceC5870EH.YFl();
        }
        C5882wN c5882wN = new C5882wN(jSONObject, jSONObject2, jSONObject3);
        this.qsH = c5882wN;
        YoT yoT = this.f63622wN;
        if (yoT instanceof com.bytedance.adsdk.ugeno.core.YFl.YFl) {
            ((com.bytedance.adsdk.ugeno.core.YFl.YFl) yoT).YFl(c5882wN.m56601Sg());
        }
        this.f63620tN = YFl(this.qsH.YFl(), (AbstractViewOnTouchListenerC5858Sg<View>) null);
        InterfaceC5870EH interfaceC5870EH2 = this.f63621vc;
        if (interfaceC5870EH2 != null) {
            interfaceC5870EH2.mo56570Sg();
            this.f63620tN.YFl(this.f63621vc);
        }
        YFl(this.f63620tN);
        return this.f63620tN;
    }

    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, JSONObject jSONObject) {
        if (abstractViewOnTouchListenerC5858Sg == null) {
            return;
        }
        if (!(abstractViewOnTouchListenerC5858Sg instanceof com.bytedance.adsdk.ugeno.p103Sg.YFl)) {
            abstractViewOnTouchListenerC5858Sg.YFl(jSONObject);
            return;
        }
        abstractViewOnTouchListenerC5858Sg.YFl(jSONObject);
        List<AbstractViewOnTouchListenerC5858Sg<View>> listYFl = ((com.bytedance.adsdk.ugeno.p103Sg.YFl) abstractViewOnTouchListenerC5858Sg).YFl();
        if (listYFl == null || listYFl.size() <= 0) {
            return;
        }
        Iterator<AbstractViewOnTouchListenerC5858Sg<View>> it = listYFl.iterator();
        while (it.hasNext()) {
            YFl(it.next(), jSONObject);
        }
    }

    public void YFl(InterfaceC5871GA interfaceC5871GA) {
        this.DSW = interfaceC5871GA;
    }

    public void YFl(YoT yoT) {
        com.bytedance.adsdk.ugeno.core.YFl.YFl yFl = new com.bytedance.adsdk.ugeno.core.YFl.YFl(yoT);
        yFl.YFl(this.f63618eT);
        yFl.YFl(this.YoT);
        yFl.m56594Sg(this.f63616GA);
        C5882wN c5882wN = this.qsH;
        if (c5882wN != null) {
            yFl.YFl(c5882wN.m56601Sg());
        }
        this.f63622wN = yFl;
    }

    public void YFl(String str, qsH qsh) {
        this.f63619nc = qsh;
        this.NjR = str;
        if (qsh != null) {
            this.f63617Sg = qsh.YFl();
        }
    }
}
