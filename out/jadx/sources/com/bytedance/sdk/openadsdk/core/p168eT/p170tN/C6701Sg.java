package com.bytedance.sdk.openadsdk.core.p168eT.p170tN;

import android.R;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.C5879nc;
import com.bytedance.adsdk.ugeno.core.InterfaceC5871GA;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.AlY;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.DSW;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6708mn;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg;
import com.bytedance.sdk.openadsdk.core.p168eT.YFl.C6697Sg;
import com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6704Sg;
import com.bytedance.sdk.openadsdk.core.p168eT.p172wN.YFl;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.eT.tN.Sg */
/* JADX INFO: loaded from: classes14.dex */
public class C6701Sg implements InterfaceC5871GA, YFl.InterfaceC28308YFl {
    protected static int YFl = 8;
    private final Wwa AlY;
    private String DSW;

    /* JADX INFO: renamed from: EH */
    private float f66543EH;

    /* JADX INFO: renamed from: GA */
    private View f66544GA;
    private JSONObject NjR;

    /* JADX INFO: renamed from: Sg */
    private YFl f66545Sg;
    private long Wwa;
    private String YoT;
    private boolean aIu = true;

    /* JADX INFO: renamed from: eT */
    private YFl f66546eT;

    /* JADX INFO: renamed from: lG */
    private float f66547lG;

    /* JADX INFO: renamed from: nc */
    private final InterfaceC6704Sg f66548nc;
    private float pDU;

    /* JADX INFO: renamed from: qO */
    private long f66549qO;
    private String qsH;
    private float rkt;

    /* JADX INFO: renamed from: tN */
    private final Activity f66550tN;

    /* JADX INFO: renamed from: vc */
    private String f66551vc;

    /* JADX INFO: renamed from: wN */
    private final com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl f66552wN;

    public C6701Sg(Activity activity, Wwa wwa, com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl yFl, String str, InterfaceC6704Sg interfaceC6704Sg) {
        this.f66550tN = activity;
        this.YoT = str;
        this.AlY = wwa;
        this.f66548nc = interfaceC6704Sg;
        this.f66552wN = yFl;
    }

    /* JADX INFO: renamed from: Sg */
    private void m59138Sg() {
        int iMo59320ko = this.AlY.mo59320ko();
        if (iMo59320ko != 2 && iMo59320ko != 3) {
            if (iMo59320ko == 4) {
                DSW.YFl(this.f66550tN, this.AlY, this.YoT).AlY();
                return;
            } else {
                if (iMo59320ko != 5) {
                    return;
                }
                Sco.m60125tN(this.f66550tN, this.AlY.mo59258Jc());
                return;
            }
        }
        if (iMo59320ko == 3) {
            String strCqy = this.AlY.Cqy();
            if (!TextUtils.isEmpty(strCqy) && strCqy.contains("play.google.com/store")) {
                if (AlY.YFl(this.f66550tN, strCqy, strCqy.substring(strCqy.indexOf("?id=") + 4), this.YoT, this.AlY)) {
                    return;
                }
            }
        }
        Activity activity = this.f66550tN;
        Wwa wwa = this.AlY;
        int iYFl = Sco.YFl(this.YoT);
        String str = this.YoT;
        C6708mn.YFl((Context) activity, wwa, iYFl, (PAGNativeAd) null, (PangleAd) null, str, DSW.YFl(this.f66550tN, this.AlY, str), true, 0);
    }

    private void YFl(C5879nc c5879nc, Wwa wwa) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("down_x", this.pDU);
            jSONObject.put("down_y", this.f66543EH);
            jSONObject.put("down_time", this.Wwa);
            jSONObject.put("up_x", this.rkt);
            jSONObject.put("up_y", this.f66547lG);
            jSONObject.put("up_time", this.f66549qO);
            View viewNjR = c5879nc.YFl().NjR();
            int i3 = 1;
            if (viewNjR != null) {
                JSONObject jSONObject2 = new JSONObject();
                int[] iArr = new int[2];
                float width = viewNjR.getWidth();
                float height = viewNjR.getHeight();
                viewNjR.getLocationOnScreen(iArr);
                float f3 = iArr[0];
                float f4 = iArr[1];
                jSONObject2.put("width", width);
                jSONObject2.put("height", height);
                jSONObject2.put(TtmlNode.LEFT, f3);
                jSONObject2.put("top", f4);
                jSONObject.put("rectInfo", jSONObject2);
            }
            View view = this.f66544GA;
            if (view != null) {
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                jSONObject.put("button_x", iArr2[0]);
                jSONObject.put("button_y", iArr2[1]);
                jSONObject.put("button_width", this.f66544GA.getWidth());
                jSONObject.put("button_height", this.f66544GA.getHeight());
            }
            View viewFindViewById = this.f66550tN.findViewById(R.id.content);
            if (viewFindViewById != null) {
                int[] iArr3 = new int[2];
                viewFindViewById.getLocationOnScreen(iArr3);
                jSONObject.put("ad_x", iArr3[0]);
                jSONObject.put("ad_y", iArr3[1]);
                jSONObject.put("width", viewFindViewById.getWidth());
                jSONObject.put("height", viewFindViewById.getHeight());
            }
            jSONObject.put("click_area_type", c5879nc.YFl().m56535hQ());
            jSONObject.put("brick_id", c5879nc.YFl().Cfr());
            jSONObject.put("endcard_id", this.f66551vc);
            jSONObject.put("click_scence", 2);
            if (!this.aIu) {
                i3 = 2;
            }
            jSONObject.put("user_behavior_type", i3);
            YFl yFl = this.f66546eT;
            if (yFl != null) {
                jSONObject.put("endcard_type", yFl.YFl());
            }
            C6247tN.YFl(wwa, this.YoT, "click", jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(JSONObject jSONObject, JSONObject jSONObject2) {
        this.f66545Sg.YFl((YFl.InterfaceC28308YFl) this);
        this.f66545Sg.YFl((InterfaceC5871GA) this);
        this.f66548nc.YFl();
        this.f66545Sg.YFl(jSONObject, jSONObject2, new com.bytedance.sdk.openadsdk.core.p168eT.p172wN.AlY() { // from class: com.bytedance.sdk.openadsdk.core.eT.tN.Sg.2
            @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.AlY
            public void YFl(int i3, String str) {
                if (C6701Sg.this.f66548nc != null) {
                    C6701Sg.this.f66548nc.YFl(i3, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.AlY
            public void YFl(AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858Sg) {
                if (C6701Sg.this.f66548nc != null) {
                    C6701Sg.this.f66548nc.YFl(abstractViewOnTouchListenerC5858Sg);
                }
            }
        });
    }

    public void YFl() {
        if (this.AlY == null) {
            this.f66548nc.YFl(1, "material is null", "net");
            return;
        }
        if (this.f66552wN == null) {
            this.f66548nc.YFl(1, "material ugen template is null", "net");
            return;
        }
        this.f66545Sg = new YFl(this.f66550tN);
        this.qsH = this.f66552wN.m59143tN();
        this.f66551vc = this.f66552wN.YFl();
        this.DSW = this.f66552wN.m59141Sg();
        this.NjR = this.AlY.mo59336ni();
        this.f66548nc.YFl(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD);
        C6697Sg.YFl().YFl(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, this.qsH, this.f66551vc, this.DSW, "", new C6697Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.core.eT.tN.Sg.1
            @Override // com.bytedance.sdk.openadsdk.core.p168eT.YFl.C6697Sg.YFl
            public void YFl(int i3, String str, String str2) {
                C6701Sg.this.f66548nc.YFl(i3, str, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.p168eT.YFl.C6697Sg.YFl
            public void YFl(JSONObject jSONObject, String str) {
                C6701Sg c6701Sg = C6701Sg.this;
                c6701Sg.YFl(jSONObject, c6701Sg.NjR);
                C6701Sg.this.f66548nc.mo58371Sg(str);
            }
        });
    }

    public void YFl(View view) {
        this.f66544GA = view;
    }

    @Override // com.bytedance.adsdk.ugeno.core.InterfaceC5871GA
    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.Wwa = System.currentTimeMillis();
            this.pDU = motionEvent.getRawX();
            this.f66543EH = motionEvent.getRawY();
            this.aIu = true;
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            if (Math.abs(motionEvent.getRawX() - this.pDU) >= YFl || Math.abs(motionEvent.getRawY() - this.f66543EH) >= YFl) {
                this.aIu = false;
                return;
            }
            return;
        }
        this.rkt = motionEvent.getRawX();
        this.f66547lG = motionEvent.getRawY();
        if (Math.abs(this.rkt - this.pDU) >= YFl || Math.abs(this.f66547lG - this.f66543EH) >= YFl) {
            this.aIu = false;
        }
        this.f66549qO = System.currentTimeMillis();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p168eT.p170tN.YFl.InterfaceC28308YFl
    public void YFl(C5879nc c5879nc) {
        String strOptString = c5879nc.m56597tN().optString("type");
        strOptString.hashCode();
        switch (strOptString) {
            case "privacy":
                if (this.f66550tN != null && !TextUtils.isEmpty(C6707lG.AlY().Sco())) {
                    TTWebsiteActivity.YFl(this.f66550tN, this.AlY, this.YoT);
                    break;
                }
                break;
            case "close":
                YFl yFl = this.f66546eT;
                if (yFl != null) {
                    yFl.mo58372Sg();
                    break;
                }
                break;
            case "creative":
                if (this.f66550tN != null && this.AlY != null) {
                    m59138Sg();
                    ComponentCallbacks2 componentCallbacks2 = this.f66550tN;
                    if (componentCallbacks2 instanceof InterfaceC6596Sg) {
                        ((InterfaceC6596Sg) componentCallbacks2).AlY();
                    }
                    YFl(c5879nc, this.AlY);
                    break;
                }
                break;
        }
    }

    public void YFl(YFl yFl) {
        this.f66546eT = yFl;
    }
}
