package com.bytedance.sdk.openadsdk.component.YFl;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.DSW;
import com.bytedance.sdk.openadsdk.component.NjR.C6472Sg;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.bytedance.sdk.openadsdk.core.qsH.NjR;
import com.bytedance.sdk.openadsdk.core.qsH.qsH;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.YFl.Sg */
/* JADX INFO: loaded from: classes14.dex */
public class C6479Sg {
    /* JADX INFO: renamed from: Sg */
    public static qsH m58313Sg(Wwa wwa, Activity activity, final com.bytedance.sdk.openadsdk.component.qsH.YFl yFl, C6472Sg c6472Sg) {
        qsH qsh = new qsH(activity.getApplicationContext(), wwa, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.YFl.Sg.2
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.YFl, com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg, com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN
            public void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, boolean z2) {
                HashMap map = new HashMap();
                map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(yFl.m58314Sg()));
                YFl(map);
                super.YFl(view, f3, f4, f5, f6, sparseArray, z2);
            }
        };
        qsh.YFl((View) c6472Sg);
        YFl(activity.getApplicationContext(), wwa, qsh);
        YFl(qsh, wwa);
        return qsh;
    }

    public static YFl YFl(Wwa wwa, Activity activity, com.bytedance.sdk.openadsdk.component.qsH.YFl yFl) {
        YFl yFl2 = new YFl(activity.getApplicationContext(), wwa, "open_ad", 4, yFl);
        yFl2.YFl(activity.findViewById(R.id.content));
        yFl2.m58958Sg(activity.findViewById(520093713));
        YFl(activity.getApplicationContext(), wwa, yFl2);
        YFl(yFl2, wwa);
        return yFl2;
    }

    public static NjR YFl(Wwa wwa, Activity activity, final com.bytedance.sdk.openadsdk.component.qsH.YFl yFl, C6472Sg c6472Sg) {
        NjR njR = new NjR(activity, wwa, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.YFl.Sg.1
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg, com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN
            public void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, boolean z2) {
                HashMap map = new HashMap();
                map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(yFl.m58314Sg()));
                YFl(map);
                super.YFl(view, f3, f4, f5, f6, sparseArray, z2);
            }
        };
        njR.YFl(c6472Sg);
        YFl(activity.getApplicationContext(), wwa, njR);
        YFl(njR, wwa);
        return njR;
    }

    private static void YFl(Context context, Wwa wwa, C6639Sg c6639Sg) {
        if (wwa == null || wwa.mo59320ko() != 4) {
            return;
        }
        c6639Sg.YFl(DSW.YFl(context, wwa, "open_ad"));
    }

    public static void YFl(C6639Sg c6639Sg, Wwa wwa) {
        HashMap map = new HashMap();
        map.put("click_area", Integer.valueOf(wwa.YoT()));
        map.put("openad_creative_type", Wwa.m59383wN(wwa) ? "video_normal_ad" : "image_normal_ad");
        map.put("click_scence", Integer.valueOf(C6711Ne.m59219tN(wwa) ? 3 : 1));
        c6639Sg.YFl(map);
    }
}
