package com.bytedance.adsdk.ugeno.core.p105Sg;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.adsdk.ugeno.DSW.NjR;
import com.bytedance.adsdk.ugeno.core.C5879nc;
import com.bytedance.adsdk.ugeno.core.YoT;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.bytedance.adsdk.ugeno.p106tN.C5888Sg;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.core.Sg.wN */
/* JADX INFO: loaded from: classes.dex */
public class C5875wN implements NjR.YFl {
    private Context AlY;
    private Handler DSW = new NjR(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: Sg */
    private int f63634Sg;
    private boolean YFl;

    /* JADX INFO: renamed from: tN */
    private YoT f63635tN;

    /* JADX INFO: renamed from: vc */
    private AbstractViewOnTouchListenerC5858Sg f63636vc;

    /* JADX INFO: renamed from: wN */
    private C5879nc f63637wN;

    public C5875wN(Context context, C5879nc c5879nc, AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg) {
        this.AlY = context;
        this.f63637wN = c5879nc;
        this.f63636vc = abstractViewOnTouchListenerC5858Sg;
    }

    public void YFl() {
        C5879nc c5879nc = this.f63637wN;
        if (c5879nc == null) {
            return;
        }
        JSONObject jSONObjectM56597tN = c5879nc.m56597tN();
        try {
            this.f63634Sg = Integer.parseInt(C5888Sg.YFl(jSONObjectM56597tN.optString("interval", "8000"), this.f63636vc.m56539nc()));
            this.YFl = jSONObjectM56597tN.optBoolean("repeat");
            this.DSW.sendEmptyMessageDelayed(1001, this.f63634Sg);
        } catch (NumberFormatException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.DSW.NjR.YFl
    public void YFl(Message message) {
        if (message.what != 1001) {
            return;
        }
        YoT yoT = this.f63635tN;
        if (yoT != null) {
            C5879nc c5879nc = this.f63637wN;
            AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg = this.f63636vc;
            yoT.YFl(c5879nc, abstractViewOnTouchListenerC5858Sg, abstractViewOnTouchListenerC5858Sg);
        }
        if (this.YFl) {
            this.DSW.sendEmptyMessageDelayed(1001, this.f63634Sg);
        } else {
            this.DSW.removeMessages(1001);
        }
    }

    public void YFl(YoT yoT) {
        this.f63635tN = yoT;
    }
}
