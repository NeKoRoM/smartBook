package com.bytedance.adsdk.ugeno.core.p105Sg;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.DSW.NjR;
import com.bytedance.adsdk.ugeno.core.C5879nc;
import com.bytedance.adsdk.ugeno.core.DSW;
import com.bytedance.adsdk.ugeno.core.YoT;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.bytedance.adsdk.ugeno.p106tN.C5888Sg;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public class YFl implements NjR.YFl {
    private C5879nc AlY;

    /* JADX INFO: renamed from: Sg */
    private YoT f63630Sg;
    private int YFl;

    /* JADX INFO: renamed from: tN */
    private Context f63631tN;

    /* JADX INFO: renamed from: vc */
    private Handler f63632vc = new NjR(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: wN */
    private AbstractViewOnTouchListenerC5858Sg f63633wN;

    public YFl(Context context, C5879nc c5879nc, AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg) {
        this.f63631tN = context;
        this.AlY = c5879nc;
        this.f63633wN = abstractViewOnTouchListenerC5858Sg;
    }

    public void YFl() {
        C5879nc c5879nc = this.AlY;
        if (c5879nc == null) {
            return;
        }
        try {
            int i3 = Integer.parseInt(C5888Sg.YFl(c5879nc.m56597tN().optString("delay"), this.f63633wN.m56539nc()));
            this.YFl = i3;
            this.f63632vc.sendEmptyMessageDelayed(1001, i3);
        } catch (NumberFormatException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.DSW.NjR.YFl
    public void YFl(Message message) {
        if (message.what != 1001) {
            return;
        }
        JSONObject jSONObjectM56597tN = this.AlY.m56597tN();
        if (TextUtils.equals(jSONObjectM56597tN.optString("type"), "onAnimation")) {
            String strOptString = jSONObjectM56597tN.optString("nodeId");
            AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg = this.f63633wN;
            AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858SgM56526Sg = abstractViewOnTouchListenerC5858Sg.m56525Sg(abstractViewOnTouchListenerC5858Sg).m56526Sg(strOptString);
            new DSW(abstractViewOnTouchListenerC5858SgM56526Sg.NjR(), com.bytedance.adsdk.ugeno.core.YFl.YFl(jSONObjectM56597tN.optJSONObject("animatorSet"), abstractViewOnTouchListenerC5858SgM56526Sg)).YFl();
        } else {
            YoT yoT = this.f63630Sg;
            if (yoT != null) {
                C5879nc c5879nc = this.AlY;
                AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg2 = this.f63633wN;
                yoT.YFl(c5879nc, abstractViewOnTouchListenerC5858Sg2, abstractViewOnTouchListenerC5858Sg2);
            }
        }
        this.f63632vc.removeMessages(1001);
    }

    public void YFl(YoT yoT) {
        this.f63630Sg = yoT;
    }
}
