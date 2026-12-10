package com.bytedance.sdk.openadsdk.AlY.YFl;

import com.bytedance.sdk.openadsdk.pDU.C6897tN;

/* JADX INFO: loaded from: classes5.dex */
public class YFl {
    public static final C6235Sg YFl = new C6235Sg(0);

    /* JADX INFO: renamed from: Sg */
    public static final C6235Sg f64975Sg = new C6235Sg(1);

    /* JADX INFO: renamed from: tN */
    public static final C6235Sg f64976tN = new C6235Sg(2);
    public static final C6235Sg AlY = new C6235Sg(0);

    /* JADX INFO: renamed from: wN */
    public static final C6235Sg f64978wN = new C6235Sg(1);

    /* JADX INFO: renamed from: vc */
    public static final C6235Sg f64977vc = new C6235Sg(2);

    /* JADX INFO: renamed from: Sg */
    public static void m57863Sg() {
        try {
            C6897tN.m59898Sg("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.AlY.YFl.m59807Sg("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", ""));
            com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_net_ad");
            C6897tN.m59898Sg("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.AlY.YFl.m59807Sg("tt_sdk_event_net_state", "tt_sdk_event_net_state", ""));
            com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_net_state");
            C6897tN.m59898Sg("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.AlY.YFl.m59807Sg("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", ""));
            com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_net_trail");
            C6897tN.m59898Sg("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.AlY.YFl.m59807Sg("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", ""));
            com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_db_ad");
            C6897tN.m59898Sg("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.AlY.YFl.m59807Sg("tt_sdk_event_db_state", "tt_sdk_event_db_state", ""));
            com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_db_state");
            C6897tN.m59898Sg("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.AlY.YFl.m59807Sg("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", ""));
            com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_db_trail");
        } catch (Throwable unused) {
        }
    }

    public static void YFl() {
        try {
            C6235Sg c6235Sg = YFl;
            if (c6235Sg.DSW.get()) {
                com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", c6235Sg.YFl().toString());
            }
            C6235Sg c6235Sg2 = f64975Sg;
            if (c6235Sg2.DSW.get()) {
                com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_net_state", "tt_sdk_event_net_state", c6235Sg2.YFl().toString());
            }
            C6235Sg c6235Sg3 = f64976tN;
            if (c6235Sg3.DSW.get()) {
                com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", c6235Sg3.YFl().toString());
            }
            C6235Sg c6235Sg4 = AlY;
            if (c6235Sg4.DSW.get()) {
                com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", c6235Sg4.m57862Sg().toString());
            }
            C6235Sg c6235Sg5 = f64978wN;
            if (c6235Sg5.DSW.get()) {
                com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_db_state", "tt_sdk_event_db_state", c6235Sg5.m57862Sg().toString());
            }
            C6235Sg c6235Sg6 = f64977vc;
            if (c6235Sg6.DSW.get()) {
                com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", c6235Sg6.m57862Sg().toString());
            }
        } catch (Throwable unused) {
        }
    }

    public static void YFl(C6235Sg c6235Sg) {
        try {
            c6235Sg.DSW.getAndSet(true);
            c6235Sg.f64974wN.incrementAndGet();
        } catch (Throwable unused) {
        }
    }

    public static void YFl(C6235Sg c6235Sg, boolean z2) {
        try {
            c6235Sg.DSW.getAndSet(true);
            if (z2) {
                c6235Sg.YFl.incrementAndGet();
            } else {
                c6235Sg.f64971Sg.incrementAndGet();
            }
        } catch (Throwable unused) {
        }
    }

    public static void YFl(C6235Sg c6235Sg, boolean z2, int i3, long j3) {
        try {
            c6235Sg.DSW.getAndSet(true);
            if (z2) {
                c6235Sg.YFl.incrementAndGet();
                c6235Sg.f64972tN.addAndGet(j3);
                return;
            }
            c6235Sg.f64971Sg.incrementAndGet();
            Integer num = c6235Sg.f64973vc.get(Integer.valueOf(i3));
            if (num != null) {
                c6235Sg.f64973vc.put(Integer.valueOf(i3), Integer.valueOf(num.intValue() + 1));
            } else {
                c6235Sg.f64973vc.put(Integer.valueOf(i3), 1);
            }
        } catch (Throwable unused) {
        }
    }
}
