package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;

/* JADX INFO: loaded from: classes9.dex */
public class YFl {
    public static void YFl(final Wwa wwa, final boolean z2, final boolean z3) {
        com.bytedance.sdk.openadsdk.core.pDU.m59522Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.1
            @Override // java.lang.Runnable
            public void run() {
                if (wwa == null) {
                    return;
                }
                try {
                    Context contextYFl = C6707lG.YFl();
                    AdSlot adSlotMo59342pq = wwa.mo59342pq();
                    if (adSlotMo59342pq != null) {
                        int iM58608Sg = C6576wN.m58608Sg();
                        if (iM58608Sg == 0 || iM58608Sg == 2) {
                            if (z3) {
                                YoT.YFl(contextYFl).YFl(adSlotMo59342pq.getCodeId(), wwa);
                            } else {
                                C6576wN.YFl(contextYFl).YFl(adSlotMo59342pq.getCodeId(), wwa);
                            }
                        }
                        if (z2) {
                            if (z3) {
                                YoT.YFl(contextYFl).YFl(adSlotMo59342pq);
                            } else {
                                C6576wN.YFl(contextYFl).YFl(adSlotMo59342pq);
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static void YFl(com.bytedance.sdk.openadsdk.core.model.YFl yFl, int i3, boolean z2) {
        if (yFl == null || yFl.m59407tN() == null || yFl.m59407tN().size() <= 0) {
            return;
        }
        if (i3 >= yFl.m59407tN().size()) {
            i3 = 0;
        }
        Wwa wwa = yFl.m59407tN().get(i3);
        Context contextYFl = C6707lG.YFl();
        YFl(wwa, !TextUtils.isEmpty(z2 ? C6553eT.YFl(contextYFl).YFl(wwa) : AlY.YFl(contextYFl).YFl(wwa)), z2);
    }
}
