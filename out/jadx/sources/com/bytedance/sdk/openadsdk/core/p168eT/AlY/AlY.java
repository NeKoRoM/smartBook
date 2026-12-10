package com.bytedance.sdk.openadsdk.core.p168eT.AlY;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.C5857Sg;
import com.bytedance.adsdk.ugeno.core.C5879nc;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.bytedance.adsdk.ugeno.p106tN.C5888Sg;
import com.bytedance.adsdk.ugeno.p107vc.InterfaceC5893tN;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.component.utils.C6125Sg;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class AlY {
    private AbstractViewOnTouchListenerC5858Sg AlY;
    private final Context DSW;

    /* JADX INFO: renamed from: EH */
    private boolean f66473EH;

    /* JADX INFO: renamed from: GA */
    private boolean f66474GA;
    private final String NjR;
    private final JSONObject YoT;

    /* JADX INFO: renamed from: eT */
    private JSONObject f66476eT;

    /* JADX INFO: renamed from: nc */
    private InterfaceC6844vc f66477nc;
    private boolean pDU;
    private final Wwa qsH;
    private JSONArray rkt;

    /* JADX INFO: renamed from: tN */
    private AbstractViewOnTouchListenerC5858Sg f66478tN;

    /* JADX INFO: renamed from: wN */
    private AbstractViewOnTouchListenerC5858Sg f66480wN;
    private int YFl = -1;

    /* JADX INFO: renamed from: Sg */
    private int f66475Sg = -1;

    /* JADX INFO: renamed from: vc */
    private final String f66479vc = "UGenSwiperEvent";

    public AlY(Context context, Wwa wwa, String str, JSONObject jSONObject) {
        this.DSW = context;
        this.qsH = wwa;
        this.NjR = str;
        this.YoT = jSONObject;
    }

    private Context YFl(View view) {
        Activity activityYFl = view != null ? C6125Sg.YFl(view) : null;
        return activityYFl == null ? this.DSW : activityYFl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("index", i3);
        } catch (Throwable unused) {
        }
        C6247tN.m57909Sg(this.qsH, this.NjR, "carousel_show", jSONObject);
    }

    private void YFl(TextView textView, int i3) {
        int currentTextColor = textView.getCurrentTextColor();
        textView.setTextColor(Color.argb(i3, Color.red(currentTextColor), Color.green(currentTextColor), Color.blue(currentTextColor)));
    }

    private void YFl(JSONObject jSONObject, View view) {
        if (YFl(jSONObject.optInt("landingStyle"), jSONObject.optString("url"), jSONObject.optString("fallback_url"))) {
            com.bytedance.sdk.openadsdk.core.Wwa.YFl(YFl(view), this.DSW instanceof Activity, jSONObject, this.qsH, this.NjR, Sco.YFl(this.NjR), null, this.f66477nc);
        }
    }

    private void YFl(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clickInfo");
        this.f66476eT = jSONObjectOptJSONObject;
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    this.f66476eT.putOpt(next, C5888Sg.YFl((String) this.f66476eT.opt(next), jSONObject2));
                } catch (Throwable unused) {
                }
            }
            try {
                jSONObject.putOpt("clickInfo", this.f66476eT);
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(boolean z2, boolean z3, boolean z4) {
        AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg = this.f66478tN;
        if (abstractViewOnTouchListenerC5858Sg == null || this.AlY == null) {
            return;
        }
        View viewNjR = abstractViewOnTouchListenerC5858Sg.NjR();
        View viewNjR2 = this.AlY.NjR();
        JSONArray jSONArray = this.rkt;
        if (jSONArray != null && jSONArray.length() == 1) {
            viewNjR.setVisibility(8);
            viewNjR2.setVisibility(8);
            return;
        }
        if (z2) {
            return;
        }
        if (z3) {
            if (viewNjR instanceof TextView) {
                YFl((TextView) viewNjR, 90);
            }
            if (viewNjR2 instanceof TextView) {
                YFl((TextView) viewNjR2, 255);
                return;
            }
            return;
        }
        if (z4) {
            if (viewNjR instanceof TextView) {
                YFl((TextView) viewNjR, 255);
            }
            if (viewNjR2 instanceof TextView) {
                YFl((TextView) viewNjR2, 90);
                return;
            }
            return;
        }
        if (viewNjR instanceof TextView) {
            YFl((TextView) viewNjR, 255);
        }
        if (viewNjR2 instanceof TextView) {
            YFl((TextView) viewNjR2, 255);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x001f  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    private boolean YFl(int i3, String str, String str2) {
        if (i3 == 1) {
            if (!C6122EH.YFl(str)) {
                return false;
            }
        } else if (i3 != 2) {
            if (i3 == 3) {
                if (!C6122EH.YFl(str)) {
                    return false;
                }
            }
        } else if ((TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || !C6122EH.YFl(str2)) {
            return false;
        }
        return true;
    }

    public JSONObject AlY() {
        return this.f66476eT;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59098Sg() {
        int i3;
        AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg = this.f66480wN;
        if (!(abstractViewOnTouchListenerC5858Sg instanceof C5857Sg) || (i3 = this.YFl) == -1) {
            return;
        }
        ((C5857Sg) abstractViewOnTouchListenerC5858Sg).YFl(i3 - 1);
    }

    public void YFl() {
        YFl(this.f66474GA, this.pDU, this.f66473EH);
    }

    public void YFl(AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858Sg) {
        AbstractViewOnTouchListenerC5858Sg<T> abstractViewOnTouchListenerC5858SgM56526Sg = abstractViewOnTouchListenerC5858Sg.m56526Sg("swiperLayout");
        this.f66480wN = abstractViewOnTouchListenerC5858SgM56526Sg;
        if (abstractViewOnTouchListenerC5858SgM56526Sg instanceof C5857Sg) {
            this.rkt = this.YoT.optJSONArray("dpa_data");
            this.f66478tN = abstractViewOnTouchListenerC5858Sg.m56526Sg("swiperLeftArrow");
            this.AlY = abstractViewOnTouchListenerC5858Sg.m56526Sg("swiperRightArrow");
            ((C5857Sg) this.f66480wN).YFl(new InterfaceC5893tN() { // from class: com.bytedance.sdk.openadsdk.core.eT.AlY.AlY.1
                @Override // com.bytedance.adsdk.ugeno.p107vc.InterfaceC5893tN
                public void YFl(boolean z2, int i3, int i4, boolean z3, boolean z4) {
                    AlY.this.f66475Sg = i3;
                    AlY.this.YFl = i4;
                    AlY.this.f66474GA = z2;
                    AlY.this.pDU = z3;
                    AlY.this.f66473EH = z4;
                    AlY.this.YFl(z2, z3, z4);
                    AlY.this.YFl(i3);
                }
            });
        }
    }

    public void YFl(InterfaceC6844vc interfaceC6844vc) {
        this.f66477nc = interfaceC6844vc;
    }

    public boolean YFl(C5879nc c5879nc) {
        JSONObject jSONObjectOptJSONObject;
        this.f66476eT = null;
        int i3 = this.f66475Sg;
        if (i3 != -1 && i3 != 0) {
            try {
                JSONObject jSONObjectM56597tN = c5879nc.m56597tN();
                if (jSONObjectM56597tN != null && (jSONObjectOptJSONObject = jSONObjectM56597tN.optJSONObject("related_dpa_click")) != null) {
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("enableOpenExternalUrl");
                    int iOptInt = jSONObjectOptJSONObject.optInt("landingStyle");
                    if (zOptBoolean && iOptInt != -1) {
                        if (this.rkt != null) {
                            String strYFl = C5888Sg.YFl(jSONObjectOptJSONObject.optString("url"), this.rkt.optJSONObject(this.f66475Sg));
                            String strYFl2 = C5888Sg.YFl(jSONObjectOptJSONObject.optString("fallback_url"), this.rkt.optJSONObject(this.f66475Sg));
                            jSONObjectOptJSONObject.put("url", strYFl);
                            jSONObjectOptJSONObject.put("fallback_url", strYFl2);
                            YFl(jSONObjectOptJSONObject, this.rkt.optJSONObject(this.f66475Sg));
                        }
                        YFl(jSONObjectOptJSONObject, c5879nc.YFl().NjR());
                        return true;
                    }
                    return false;
                }
            } catch (Throwable th) {
                YoT.YFl("UGenSwiperEvent", th.getMessage());
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: tN */
    public void m59099tN() {
        int i3;
        AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg = this.f66480wN;
        if (!(abstractViewOnTouchListenerC5858Sg instanceof C5857Sg) || (i3 = this.YFl) == -1) {
            return;
        }
        ((C5857Sg) abstractViewOnTouchListenerC5858Sg).YFl(i3 + 1);
    }
}
