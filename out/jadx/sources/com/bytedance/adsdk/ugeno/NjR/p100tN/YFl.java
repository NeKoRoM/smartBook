package com.bytedance.adsdk.ugeno.NjR.p100tN;

import android.content.Context;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.NjR.AlY.C5852tN;

/* JADX INFO: loaded from: classes5.dex */
public class YFl extends C5852tN {
    private int Gmi;

    public YFl(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: vc */
    private String m56511vc(String str) {
        str.hashCode();
        switch (str) {
            case "unmuted":
                return "local://tt_reward_full_unmute";
            case "back":
                return "local://tt_ugen_back";
            case "logo":
                return "local://tt_ad_logo";
            case "close":
                return "local://tt_close_btn";
            case "muted":
                return "local://tt_reward_full_mute";
            default:
                return "";
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NjR.AlY.C5852tN, com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: Sg */
    public void mo56466Sg() {
        ((C5852tN) this).YFl = m56511vc(((C5852tN) this).YFl);
        super.mo56466Sg();
        ((com.bytedance.adsdk.ugeno.NjR.AlY.YFl) this.f63561wN).setColorFilter(this.Gmi);
        ((com.bytedance.adsdk.ugeno.NjR.AlY.YFl) this.f63561wN).setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    @Override // com.bytedance.adsdk.ugeno.NjR.AlY.C5852tN, com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    public void YFl(String str, String str2) {
        super.YFl(str, str2);
        str.hashCode();
        if (str.equals("textColor")) {
            this.Gmi = com.bytedance.adsdk.ugeno.DSW.YFl.YFl(str2);
        }
    }
}
