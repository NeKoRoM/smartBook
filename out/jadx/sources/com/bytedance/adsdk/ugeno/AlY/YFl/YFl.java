package com.bytedance.adsdk.ugeno.AlY.YFl;

import com.bytedance.adsdk.ugeno.AlY.C5831Sg;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class YFl {
    public static final HashSet<String> YFl = new HashSet<>(Arrays.asList("convert", "dislike", "openAppPermission", "openAppPolicy", "openPrivacy", "openAppFunction", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "skip", "videoControl", "pauseVideo", "resumeVideo", "muteVideo"));
    protected String AlY;
    protected String DSW;

    /* JADX INFO: renamed from: Sg */
    protected C5831Sg.YFl f63437Sg;

    /* JADX INFO: renamed from: tN */
    protected AbstractViewOnTouchListenerC5858Sg f63438tN;

    /* JADX INFO: renamed from: vc */
    protected Map<String, String> f63439vc;

    /* JADX INFO: renamed from: wN */
    protected String f63440wN;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.AlY.YFl.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes7.dex */
    public static class C28260YFl {
        public static YFl YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, String str, C5831Sg.YFl yFl) {
            if (yFl == null) {
                return null;
            }
            String strM56472Sg = yFl.m56472Sg();
            if (YFl.YFl.contains(strM56472Sg)) {
                return new C5838tN(abstractViewOnTouchListenerC5858Sg, str, yFl);
            }
            strM56472Sg.hashCode();
            if (strM56472Sg.equals("update")) {
                return new AlY(abstractViewOnTouchListenerC5858Sg, str, yFl);
            }
            if (strM56472Sg.equals("emit")) {
                return new C5837Sg(abstractViewOnTouchListenerC5858Sg, str, yFl);
            }
            return null;
        }
    }

    public YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, String str, C5831Sg.YFl yFl) {
        this.f63438tN = abstractViewOnTouchListenerC5858Sg;
        this.f63437Sg = yFl;
        this.DSW = str;
        m56476Sg();
    }

    /* JADX INFO: renamed from: Sg */
    private void m56476Sg() {
        C5831Sg.YFl yFl = this.f63437Sg;
        if (yFl == null) {
            return;
        }
        this.AlY = yFl.YFl();
        this.f63440wN = this.f63437Sg.m56472Sg();
        this.f63439vc = this.f63437Sg.m56474tN();
    }

    public abstract void YFl();
}
