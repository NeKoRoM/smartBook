package com.bytedance.sdk.openadsdk.core.p173nc;

import android.content.Context;
import com.bytedance.sdk.component.DSW.p112tN.qsH;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.p178lG.C6854Sg;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;

/* JADX INFO: loaded from: classes.dex */
public class YFl {
    public static boolean YFl;

    /* JADX INFO: renamed from: Sg */
    private static final int f66819Sg = Integer.parseInt("1371");

    /* JADX INFO: renamed from: tN */
    private static long f66820tN = System.currentTimeMillis();

    /* JADX INFO: renamed from: Sg */
    public static void m59521Sg() {
        if (YFl) {
            InterfaceC6798vc interfaceC6798vcAlY = C6707lG.AlY();
            if (interfaceC6798vcAlY.NjR()) {
                long jMo59646YP = interfaceC6798vcAlY.mo59646YP();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - f66820tN >= jMo59646YP) {
                    f66820tN = jCurrentTimeMillis;
                    Context contextYFl = C6707lG.YFl();
                    if (contextYFl == null) {
                        return;
                    }
                    qsH.YFl().YFl(f66819Sg, contextYFl).m56749tN();
                }
            }
        }
    }

    public static void YFl() {
        Context contextYFl;
        if (!C6707lG.AlY().NjR() || YFl || (contextYFl = C6707lG.YFl()) == null) {
            return;
        }
        try {
            C6859tN.YFl().m59796Sg().YFl(contextYFl, true, new C6854Sg(contextYFl));
            C6859tN.YFl().m59796Sg().YFl(contextYFl, C6863Sg.m59812tN());
            f66820tN = System.currentTimeMillis();
            YFl = true;
        } catch (Exception e3) {
            YoT.YFl("TncHelper", "initTTAdNet: ", e3.getMessage());
        }
    }
}
