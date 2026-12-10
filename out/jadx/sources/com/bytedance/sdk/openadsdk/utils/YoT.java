package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6717nc;
import com.bytedance.sdk.openadsdk.core.model.C6734tN;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class YoT implements com.bytedance.sdk.openadsdk.oem.YFl {

    /* JADX INFO: renamed from: Sg */
    private static com.bytedance.sdk.openadsdk.component.reward.YFl.YFl f67549Sg;
    private static final YoT YFl = new YoT();

    /* JADX INFO: renamed from: tN */
    private static boolean f67550tN;

    /* JADX INFO: renamed from: Sg */
    public static void m60144Sg() {
        f67550tN = true;
    }

    public static void YFl() {
        if (f67549Sg == null) {
            return;
        }
        f67549Sg = null;
        IPMiBroadcastReceiver iPMiBroadcastReceiverYFl = IPMiBroadcastReceiver.YFl(C6707lG.YFl());
        if (iPMiBroadcastReceiverYFl != null) {
            iPMiBroadcastReceiverYFl.YFl();
        }
        f67550tN = false;
    }

    public static void YFl(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl) {
        com.bytedance.sdk.openadsdk.core.model.wXo wxoAXS = yFl.f65809Sg.AXS();
        if (wxoAXS == null || !wxoAXS.YFl()) {
            return;
        }
        f67549Sg = yFl;
        IPMiBroadcastReceiver iPMiBroadcastReceiverYFl = IPMiBroadcastReceiver.YFl(yFl.BPI);
        if (iPMiBroadcastReceiverYFl != null) {
            iPMiBroadcastReceiverYFl.YFl(YFl);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.oem.YFl
    public void YFl(String str, final int i3) {
        C6734tN c6734tNMo59314in;
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = f67549Sg;
        if (yFl == null || (c6734tNMo59314in = yFl.f65809Sg.mo59314in()) == null) {
            return;
        }
        String strM59505tN = c6734tNMo59314in.m59505tN();
        if (TextUtils.isEmpty(strM59505tN) || !strM59505tN.equals(str)) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.YoT.1
            @Override // java.lang.Runnable
            public void run() {
                int i4;
                if (YoT.f67549Sg == null || (i4 = i3) <= 0 || i4 > 5) {
                    return;
                }
                boolean z2 = true;
                boolean z3 = i4 == 1;
                if (YoT.f67550tN) {
                    YoT.f67549Sg.f65815ZU.AlY();
                    HashMap map = new HashMap();
                    map.put("click_scence", 4);
                    C6247tN.YFl("click", YoT.f67549Sg.f65809Sg, new C6717nc.YFl().YFl(), YoT.f67549Sg.f65835wN, true, (Map<String, Object>) map, 1);
                } else {
                    z2 = z3;
                }
                if (z2) {
                    YoT.YFl();
                }
            }
        });
    }
}
