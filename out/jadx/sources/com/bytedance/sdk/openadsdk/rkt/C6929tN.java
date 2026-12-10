package com.bytedance.sdk.openadsdk.rkt;

import android.content.Context;
import android.os.Handler;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.json.mediationsdk.metadata.C13781a;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.rkt.tN */
/* JADX INFO: loaded from: classes10.dex */
public class C6929tN {

    /* JADX INFO: renamed from: Sg */
    private static Boolean f67382Sg;
    private static volatile YFl YFl;

    /* JADX INFO: renamed from: Sg */
    public static void m60010Sg() {
        YFl().YFl(true);
    }

    /* JADX INFO: renamed from: Sg */
    public static void m60011Sg(AlY alY) {
        YFl().YFl(new C6930wN(alY, 0, 1, 0));
    }

    public static YFl YFl() {
        if (YFl == null) {
            synchronized (C6929tN.class) {
                try {
                    if (YFl == null) {
                        YFl = YFl.YFl(new InterfaceC6925Sg() { // from class: com.bytedance.sdk.openadsdk.rkt.tN.1
                            @Override // com.bytedance.sdk.openadsdk.rkt.InterfaceC6925Sg
                            public Context getContext() {
                                return C6707lG.YFl();
                            }

                            @Override // com.bytedance.sdk.openadsdk.rkt.InterfaceC6925Sg
                            public ExecutorService getExecutorService() {
                                return C6979mn.NjR();
                            }

                            @Override // com.bytedance.sdk.openadsdk.rkt.InterfaceC6925Sg
                            public Handler getHandler() {
                                return pDU.m59522Sg();
                            }

                            @Override // com.bytedance.sdk.openadsdk.rkt.InterfaceC6925Sg
                            public int getOnceLogCount() {
                                int iYFl = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("bus_monitor_config", "once_count", 10);
                                if (iYFl > 100 || iYFl < 5) {
                                    return 10;
                                }
                                return iYFl;
                            }

                            @Override // com.bytedance.sdk.openadsdk.rkt.InterfaceC6925Sg
                            public int getOnceLogInterval() {
                                int iYFl = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("bus_monitor_config", "once_interval", 10000);
                                if (iYFl < 10000) {
                                    return 10000;
                                }
                                return iYFl;
                            }

                            @Override // com.bytedance.sdk.openadsdk.rkt.InterfaceC6925Sg
                            public int getUploadIntervalTime() {
                                int iYFl = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("bus_monitor_config", "interval", 43200000);
                                if (iYFl < 3600000) {
                                    return 86400000;
                                }
                                return iYFl;
                            }

                            @Override // com.bytedance.sdk.openadsdk.rkt.InterfaceC6925Sg
                            public boolean isMonitorOpen() {
                                if (C6929tN.f67382Sg != null) {
                                    return C6929tN.f67382Sg.booleanValue();
                                }
                                Boolean unused = C6929tN.f67382Sg = Boolean.valueOf(com.bytedance.sdk.openadsdk.aIu.YFl.YFl("bus_monitor_config", C13781a.f101799j, 0) == 1);
                                return C6929tN.f67382Sg.booleanValue();
                            }

                            @Override // com.bytedance.sdk.openadsdk.rkt.InterfaceC6925Sg
                            public void onMonitorUpload(List<com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl> list) {
                                if (list == null || list.isEmpty()) {
                                    return;
                                }
                                for (final com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl yFl : list) {
                                    C6897tN.YFl();
                                    C6897tN.YFl("bus_monitor", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.rkt.tN.1.1
                                        @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
                                        public InterfaceC6895tN getLogStats() throws Exception {
                                            JSONObject jSONObject = new JSONObject();
                                            try {
                                                jSONObject.put("sdk_version", yFl.m59988Sg());
                                                jSONObject.put("scene", yFl.m59994tN());
                                                jSONObject.put("start_count", yFl.AlY());
                                                jSONObject.put("success_count", yFl.m59999wN());
                                                jSONObject.put("fail_count", yFl.m59997vc());
                                                jSONObject.put("rit", yFl.DSW());
                                                jSONObject.put("tag", yFl.qsH());
                                                jSONObject.put("label", yFl.NjR());
                                                jSONObject.put("mediation", yFl.m59992eT());
                                                jSONObject.put("is_init", yFl.YoT());
                                                jSONObject.put("extra", yFl.m59987GA());
                                                return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("bus_monitor").m59842Sg(jSONObject.toString());
                                            } catch (Exception e3) {
                                                YoT.YFl("BusMonitorUtils", "onMonitorUpload: ", e3);
                                                return null;
                                            }
                                        }
                                    });
                                }
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    public static void YFl(AlY alY) {
        YFl().YFl(new C6930wN(alY, 1, 0, 0));
    }

    /* JADX INFO: renamed from: tN */
    public static void m60013tN(AlY alY) {
        YFl().YFl(new C6930wN(alY, 0, 0, 1));
    }
}
