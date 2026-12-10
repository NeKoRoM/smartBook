package com.bytedance.adsdk.ugeno.AlY.YFl;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.AlY.C5831Sg;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class AlY extends YFl {
    public AlY(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, String str, C5831Sg.YFl yFl) {
        super(abstractViewOnTouchListenerC5858Sg, str, yFl);
    }

    private void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg) {
        if (abstractViewOnTouchListenerC5858Sg == null) {
            return;
        }
        for (String str : this.f63439vc.keySet()) {
            if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "id")) {
                abstractViewOnTouchListenerC5858Sg.YFl(str, this.f63439vc.get(str));
            }
        }
        abstractViewOnTouchListenerC5858Sg.mo56466Sg();
    }

    @Override // com.bytedance.adsdk.ugeno.AlY.YFl.YFl
    public void YFl() {
        Map<String, String> map = this.f63439vc;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.f63439vc.get("id");
        if (TextUtils.isEmpty(str)) {
            YFl(this.f63438tN);
            return;
        }
        AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg = this.f63438tN;
        AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858SgM56525Sg = abstractViewOnTouchListenerC5858Sg.m56525Sg(abstractViewOnTouchListenerC5858Sg);
        if (abstractViewOnTouchListenerC5858SgM56525Sg == null) {
            return;
        }
        YFl(abstractViewOnTouchListenerC5858SgM56525Sg.m56526Sg(str));
    }
}
