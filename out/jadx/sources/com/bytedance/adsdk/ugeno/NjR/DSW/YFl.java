package com.bytedance.adsdk.ugeno.NjR.DSW;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class YFl extends com.bytedance.adsdk.ugeno.p103Sg.YFl<com.bytedance.adsdk.ugeno.NjR.p099Sg.YFl> {
    public YFl(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.YFl, com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    /* JADX INFO: renamed from: Sg */
    public void mo56466Sg() {
        super.mo56466Sg();
    }

    @Override // com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg
    public void YFl(String str, String str2) {
        super.YFl(str, str2);
        str.hashCode();
        switch (str) {
            case "onVideoProgress":
            case "onVideoFinish":
            case "onVideoPlay":
            case "onVideoResume":
            case "onVideoPause":
                m56528Sg(str, str2);
                break;
        }
    }
}
