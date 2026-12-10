package com.bytedance.sdk.openadsdk.AlY.YFl;

import android.content.Context;
import com.bytedance.sdk.component.p129vc.YFl.C6145Sg;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.pDU.p184tN.InterfaceC6898Sg;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes13.dex */
public class AlY {
    public static AtomicInteger YFl = new AtomicInteger(0);

    /* JADX INFO: renamed from: Sg */
    public static final AtomicBoolean f64967Sg = new AtomicBoolean(false);

    /* JADX INFO: renamed from: Sg */
    public static void m57860Sg() {
        C6145Sg.m57547tN();
    }

    public static InterfaceC6898Sg YFl() {
        return YoT.YFl;
    }

    public static void YFl(Context context, boolean z2) {
        if (f64967Sg.compareAndSet(false, true)) {
            C6145Sg.YFl(new com.bytedance.sdk.component.p129vc.YFl.YFl.C28287YFl().YFl(new C6238nc()).m57625Sg(com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl.m57536tN()).m57626tN(com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl.m57537wN()).YFl(com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl.AlY()).YFl(z2).YFl(new C6237eT()).YFl(qsH.YFl).m57624Sg(C6707lG.AlY().pDU()).YFl(C6707lG.AlY().mo59624EH()).YFl(C6707lG.AlY().ZLB()).YFl(), context);
            m57860Sg();
        }
    }

    public static void YFl(com.bytedance.sdk.openadsdk.AlY.YFl yFl) {
        com.bytedance.sdk.component.p129vc.YFl.AlY.YFl.YFl yFl2 = new com.bytedance.sdk.component.p129vc.YFl.AlY.YFl.YFl(yFl.AlY(), yFl);
        yFl2.mo57526Sg(yFl.m57847wN() ? (byte) 1 : (byte) 2);
        yFl2.YFl((byte) 0);
        if (C6145Sg.m57546Sg()) {
            YFl(C6707lG.YFl(), C6863Sg.m59812tN());
        }
        C6145Sg.YFl(yFl2);
    }

    public static void YFl(String str) {
        YFl(str, false);
    }

    public static void YFl(String str, boolean z2) {
        if (C6145Sg.m57546Sg()) {
            YFl(C6707lG.YFl(), C6863Sg.m59812tN());
        }
        C6145Sg.YFl(str, z2);
    }

    public static void YFl(final List<String> list, final int i3, final String str) {
        if (list == null) {
            return;
        }
        C6247tN.YFl(new com.bytedance.sdk.component.qsH.qsH("track") { // from class: com.bytedance.sdk.openadsdk.AlY.YFl.AlY.1
            @Override // java.lang.Runnable
            public void run() {
                if (C6145Sg.m57546Sg()) {
                    AlY.YFl(C6707lG.YFl(), C6863Sg.m59812tN());
                }
                C6145Sg.YFl(com.bytedance.sdk.openadsdk.core.YoT.YFl(C6707lG.YFl()), list, true, i3, str);
            }
        });
    }

    /* JADX INFO: renamed from: tN */
    public static void m57861tN() {
        try {
            C6145Sg.AlY();
            C6145Sg.m57548wN();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("AdLogSwitchUtils", th.getMessage());
        }
    }
}
