package com.bytedance.sdk.openadsdk.core.p168eT.p170tN;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.AlY.C5831Sg;
import com.bytedance.adsdk.ugeno.core.C5879nc;
import com.bytedance.adsdk.ugeno.core.InterfaceC5871GA;
import com.bytedance.adsdk.ugeno.core.NjR;
import com.bytedance.adsdk.ugeno.core.YoT;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.bytedance.sdk.openadsdk.core.p168eT.p172wN.AlY;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.json.C12918ad;
import com.json.C14170v8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class YFl implements InterfaceC5871GA, YoT {
    private InterfaceC5871GA AlY;

    /* JADX INFO: renamed from: Sg */
    private AbstractViewOnTouchListenerC5858Sg<View> f66553Sg;
    private final Context YFl;

    /* JADX INFO: renamed from: tN */
    private InterfaceC28308YFl f66554tN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.eT.tN.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes3.dex */
    interface InterfaceC28308YFl {
        void YFl(C5879nc c5879nc);
    }

    public YFl(Context context) {
        this.YFl = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59139Sg(JSONObject jSONObject, JSONObject jSONObject2, AlY alY) {
        try {
            NjR njR = new NjR(this.YFl);
            AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858SgYFl = njR.YFl(jSONObject);
            this.f66553Sg = abstractViewOnTouchListenerC5858SgYFl;
            if (abstractViewOnTouchListenerC5858SgYFl == null) {
                if (alY != null) {
                    alY.YFl(3000, "ugen render fail");
                    return;
                }
                return;
            }
            View viewNjR = abstractViewOnTouchListenerC5858SgYFl.NjR();
            if (viewNjR != null) {
                viewNjR.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.eT.tN.YFl.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                    }
                });
            }
            njR.YFl((YoT) this);
            njR.YFl((InterfaceC5871GA) this);
            if (jSONObject2 != null) {
                try {
                    jSONObject2.put("language", com.bytedance.sdk.openadsdk.core.YoT.YFl());
                    jSONObject2.put(C12918ad.f95495y, C14170v8.f103965d);
                } catch (JSONException unused) {
                }
            }
            njR.m56573Sg(jSONObject2);
            if (alY != null) {
                alY.YFl(this.f66553Sg);
            }
        } catch (Exception e3) {
            if (alY != null) {
                alY.YFl(3000, "ugen render fail exception is" + e3.getMessage());
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.InterfaceC5871GA
    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, MotionEvent motionEvent) {
        InterfaceC5871GA interfaceC5871GA = this.AlY;
        if (interfaceC5871GA != null) {
            interfaceC5871GA.YFl(abstractViewOnTouchListenerC5858Sg, motionEvent);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.YoT
    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, String str, C5831Sg.YFl yFl) {
    }

    public void YFl(InterfaceC5871GA interfaceC5871GA) {
        this.AlY = interfaceC5871GA;
    }

    @Override // com.bytedance.adsdk.ugeno.core.YoT
    public void YFl(C5879nc c5879nc, YoT.InterfaceC5877Sg interfaceC5877Sg, YoT.YFl yFl) {
        InterfaceC28308YFl interfaceC28308YFl;
        if (c5879nc == null) {
            return;
        }
        if ((c5879nc.m56595Sg() == 1 || c5879nc.m56595Sg() == 4) && (interfaceC28308YFl = this.f66554tN) != null) {
            interfaceC28308YFl.YFl(c5879nc);
        }
        if (interfaceC5877Sg == null || c5879nc.AlY() == null) {
            return;
        }
        interfaceC5877Sg.YFl(c5879nc.AlY());
    }

    public void YFl(InterfaceC28308YFl interfaceC28308YFl) {
        this.f66554tN = interfaceC28308YFl;
    }

    public void YFl(final JSONObject jSONObject, final JSONObject jSONObject2, final AlY alY) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m59139Sg(jSONObject, jSONObject2, alY);
        } else {
            C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.eT.tN.YFl.1
                @Override // java.lang.Runnable
                public void run() {
                    YFl.this.m59139Sg(jSONObject, jSONObject2, alY);
                }
            });
        }
    }
}
