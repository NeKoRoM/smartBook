package com.bytedance.sdk.openadsdk.core.p161GA.p164wN;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bytedance.sdk.component.p114Sg.YFl.DSW;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6253eT;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6254nc;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.NjR;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YoT;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.google.android.gms.games.GamesStatusCodes;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class YFl {
    public static final com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl YFl = new com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.p047Sg.YFl();

    /* JADX INFO: renamed from: Sg */
    private static void m58897Sg(C5501tN c5501tN, Wwa wwa, AdSlot adSlot) {
        if (YFl(c5501tN)) {
            C6897tN.YFl("load_video_start", new com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl(wwa, Sco.m60123tN(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.YFl(wwa, (String) null, -1, c5501tN), new C6253eT(c5501tN.m55751GA(), c5501tN.m55757nc() ? c5501tN.NjR() : c5501tN.m55759tN())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static void m58898Sg(C5501tN c5501tN, Wwa wwa, AdSlot adSlot, long j3) {
        if (YFl(c5501tN)) {
            String strM60123tN = Sco.m60123tN(adSlot.getDurationSlotType());
            JSONObject jSONObjectYFl = com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.YFl(wwa, (String) null, -1, c5501tN);
            YoT yoT = new YoT();
            yoT.YFl(c5501tN.m55751GA());
            yoT.YFl(c5501tN.m55759tN());
            yoT.m57942Sg(j3);
            if (c5501tN.m55758qO() == 1) {
                yoT.m57943tN(1L);
            } else {
                yoT.m57943tN(0L);
            }
            C6897tN.YFl("load_video_success", new com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl(wwa, strM60123tN, jSONObjectYFl, yoT));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static void m58899Sg(C5501tN c5501tN, Wwa wwa, AdSlot adSlot, long j3, int i3, String str) {
        if (YFl(c5501tN)) {
            String strM60123tN = Sco.m60123tN(adSlot.getDurationSlotType());
            JSONObject jSONObjectYFl = com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.YFl(wwa, (String) null, -1, c5501tN);
            C6254nc c6254nc = new C6254nc();
            c6254nc.YFl(c5501tN.m55751GA());
            c6254nc.YFl(c5501tN.m55759tN());
            c6254nc.m57944Sg(j3);
            c6254nc.YFl(i3);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            c6254nc.m57945Sg(str);
            c6254nc.m57946tN("");
            com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.YFl((com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl<C6254nc>) new com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl(wwa, strM60123tN, jSONObjectYFl, c6254nc));
        }
    }

    public static void YFl(final C5501tN c5501tN, final com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl interfaceC28253YFl) {
        Wwa wwa;
        AdSlot adSlot;
        if ((c5501tN.m55759tN() > 0 || c5501tN.m55757nc()) && c5501tN.m55750EH() != -2) {
            if (c5501tN.m55750EH() != 1) {
                c5501tN.AlY(GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_CREATION_NOT_ALLOWED);
                c5501tN.m55766wN(GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_CREATION_NOT_ALLOWED);
                c5501tN.m55763vc(GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_CREATION_NOT_ALLOWED);
                boolean z2 = c5501tN.m55765wN("material_meta") != null && (c5501tN.m55765wN("material_meta") instanceof Wwa);
                boolean z3 = c5501tN.m55765wN("ad_slot") != null && (c5501tN.m55765wN("ad_slot") instanceof AdSlot);
                if (z2 && z3) {
                    wwa = (Wwa) c5501tN.m55765wN("material_meta");
                    AdSlot adSlot2 = (AdSlot) c5501tN.m55765wN("ad_slot");
                    m58897Sg(c5501tN, wwa, adSlot2);
                    adSlot = adSlot2;
                } else {
                    wwa = null;
                    adSlot = null;
                }
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                final Wwa wwa2 = wwa;
                final AdSlot adSlot3 = adSlot;
                final com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl interfaceC28253YFl2 = new com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl() { // from class: com.bytedance.sdk.openadsdk.core.GA.wN.YFl.1
                    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
                    /* JADX INFO: renamed from: Sg */
                    public void mo55771Sg(C5501tN c5501tN2, int i3) {
                        AdSlot adSlot4;
                        com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl interfaceC28253YFl3 = interfaceC28253YFl;
                        if (interfaceC28253YFl3 != null) {
                            interfaceC28253YFl3.YFl(c5501tN2, i3);
                        }
                        Wwa wwa3 = wwa2;
                        if (wwa3 != null && (adSlot4 = adSlot3) != null) {
                            YFl.m58900tN(c5501tN, wwa3, adSlot4);
                        }
                        c5501tN.pDU();
                    }

                    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
                    public void YFl(C5501tN c5501tN2, int i3) {
                        com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl interfaceC28253YFl3 = interfaceC28253YFl;
                        if (interfaceC28253YFl3 != null) {
                            interfaceC28253YFl3.YFl(c5501tN2, i3);
                        }
                        if (wwa2 == null || adSlot3 == null) {
                            return;
                        }
                        YFl.m58898Sg(c5501tN, wwa2, adSlot3, SystemClock.elapsedRealtime() - jElapsedRealtime);
                    }

                    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl
                    public void YFl(C5501tN c5501tN2, int i3, String str) {
                        com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl.InterfaceC28253YFl interfaceC28253YFl3 = interfaceC28253YFl;
                        if (interfaceC28253YFl3 != null) {
                            interfaceC28253YFl3.YFl(c5501tN2, i3, str);
                        }
                        if (wwa2 == null || adSlot3 == null) {
                            return;
                        }
                        YFl.m58899Sg(c5501tN, wwa2, adSlot3, SystemClock.elapsedRealtime() - jElapsedRealtime, i3, str);
                    }
                };
                if (YFl(c5501tN.m55751GA())) {
                    qsH qsh = new qsH("VideoPreload") { // from class: com.bytedance.sdk.openadsdk.core.GA.wN.YFl.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT < 23) {
                                com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p045vc.YFl.m55532c().m55536d(c5501tN);
                                return;
                            }
                            try {
                                YFl.YFl.mo55594a(C6707lG.YFl(), c5501tN, interfaceC28253YFl2);
                            } catch (Throwable th) {
                                th.getMessage();
                            }
                        }
                    };
                    if (C6979mn.m60185wN()) {
                        C6979mn.m60174Sg(qsh);
                        return;
                    } else {
                        qsh.run();
                        return;
                    }
                }
                if (interfaceC28253YFl != null) {
                    interfaceC28253YFl.YFl(c5501tN, 404, "unexpected url: " + c5501tN.m55751GA());
                }
                m58899Sg(c5501tN, wwa, adSlot, SystemClock.elapsedRealtime() - jElapsedRealtime, -1, "video url is invalid");
                return;
            }
        }
        if (interfaceC28253YFl != null) {
            interfaceC28253YFl.YFl(c5501tN, 100);
        }
    }

    private static boolean YFl(C5501tN c5501tN) {
        return Build.VERSION.SDK_INT >= 23 || c5501tN.m55750EH() != 0;
    }

    public static boolean YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.regionMatches(true, 0, "ws:", 0, 3)) {
            str = "http:" + str.substring(3);
        } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
            str = "https:" + str.substring(4);
        }
        return DSW.m56807tN(str) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public static void m58900tN(C5501tN c5501tN, Wwa wwa, AdSlot adSlot) {
        if (YFl(c5501tN)) {
            com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.m57954Sg((com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl<NjR>) new com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl(wwa, Sco.m60123tN(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.YFl(wwa, (String) null, -1, c5501tN), new NjR(c5501tN.m55751GA(), c5501tN.m55759tN())));
        }
    }
}
