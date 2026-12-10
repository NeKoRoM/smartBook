package com.bytedance.sdk.openadsdk.component.YFl;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.VOe.YFl.C6287wN;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class YFl extends com.bytedance.sdk.openadsdk.core.p165Sg.YFl {
    private final com.bytedance.sdk.openadsdk.component.qsH.YFl YFl;

    public YFl(@NonNull Context context, @NonNull Wwa wwa, @NonNull String str, int i3, com.bytedance.sdk.openadsdk.component.qsH.YFl yFl) {
        super(context, wwa, str, i3);
        this.YFl = yFl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p165Sg.YFl, com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg, com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN
    public void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, boolean z2) {
        if (view.getTag() == "open_ad_click_button_tag") {
            YFl("click_bar");
        } else {
            YFl("click_material");
        }
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.YFl.m58314Sg()));
        YFl(map);
        super.YFl(view, f3, f4, f5, f6, sparseArray, z2);
        C6287wN.YFl(((C6639Sg) this).f66292vc, 9);
    }
}
