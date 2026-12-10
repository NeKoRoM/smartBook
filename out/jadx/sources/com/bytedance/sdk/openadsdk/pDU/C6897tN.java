package com.bytedance.sdk.openadsdk.pDU;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.InterfaceC6255tN;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.core.settings.rkt;
import com.bytedance.sdk.openadsdk.pDU.YFl.AlY;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.C12918ad;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.pDU.tN */
/* JADX INFO: loaded from: classes3.dex */
public class C6897tN {
    private static volatile C6897tN YFl;

    private C6897tN() {
    }

    public static void AlY() {
        YFl("disk_log", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.11
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                File file = new File(CacheDirFactory.getRootDir());
                long j3 = 0;
                if (file.exists() && file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        long jYFl = C6897tN.YFl(file2);
                        j3 += jYFl;
                        jSONObject.put(file2.getName(), jYFl);
                    }
                }
                if (j3 < 524288000) {
                    return null;
                }
                return AlY.m59839Sg().YFl("disk_log").m59842Sg(jSONObject.toString());
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public static void m59896Sg() {
        C6979mn.m60181tN(new qsH("showFailLog") { // from class: com.bytedance.sdk.openadsdk.pDU.tN.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C6897tN.YFl().YFl("show_fail_log", new JSONObject());
                } catch (Throwable th) {
                    YoT.YFl("StatsLogManager", th.getMessage());
                }
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public static void m59897Sg(final Wwa wwa) {
        if (Sco.YFl(wwa) == null || TextUtils.isEmpty(wwa.DjU())) {
            return;
        }
        YFl("download_gecko_start", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.18
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            @Nullable
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", wwa.Cqy());
                jSONObject.put("channel_name", wwa.DjU());
                return AlY.m59839Sg().YFl("download_gecko_start").YFl(wwa.JGG()).m59842Sg(jSONObject.toString());
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public static void m59898Sg(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                final AlY alYM59842Sg = AlY.m59839Sg().YFl(str).m59842Sg(str2);
                C6707lG.m59193wN().YFl(new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.13
                    @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
                    public InterfaceC6895tN getLogStats() throws Exception {
                        return alYM59842Sg;
                    }
                }, false);
            }
        } catch (Throwable th) {
            YoT.YFl("StatsLogManager", th.getMessage());
        }
    }

    public static long YFl(File file) {
        if (file.isFile()) {
            return file.length();
        }
        long jYFl = 0;
        for (File file2 : file.listFiles()) {
            jYFl += YFl(file2);
        }
        return jYFl;
    }

    public static C6897tN YFl() {
        if (YFl == null) {
            synchronized (C6897tN.class) {
                try {
                    if (YFl == null) {
                        YFl = new C6897tN();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    public static void YFl(int i3, String str) {
        YFl(i3, str, 0, (String) null);
    }

    public static void YFl(final int i3, final String str, final int i4, final String str2) {
        YFl("ipv6_req", false, (InterfaceC6891Sg) new InterfaceC6891Sg<InterfaceC6895tN>() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.16
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            @Nullable
            public InterfaceC6895tN getLogStats() throws Exception {
                String str3;
                JSONObject jSONObject = new JSONObject();
                int i5 = i3;
                if (i5 == 1) {
                    str3 = "success";
                } else if (i5 == -1) {
                    jSONObject.put("error_code", i4);
                    jSONObject.put("error_msg", str2);
                    str3 = C14170v8.f.f104067e;
                } else {
                    str3 = "start";
                }
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("url", str);
                }
                jSONObject.put("status", str3);
                return AlY.m59839Sg().YFl("ipv6_req").m59842Sg(jSONObject.toString());
            }
        });
    }

    public static void YFl(long j3, long j4, final String str, final int i3) {
        if (j3 == 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        final long j5 = jElapsedRealtime - j3;
        final long j6 = jElapsedRealtime - j4;
        final long j7 = j4 - j3;
        YFl("ad_show_cost_time", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.14
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, j5);
                jSONObject.put("renderDuration", j6);
                jSONObject.put("showToRenderDuration", j7);
                jSONObject.put("tag", str);
                jSONObject.put("renderType", i3);
                return AlY.m59839Sg().YFl("ad_show_cost_time").m59842Sg(jSONObject.toString());
            }
        });
    }

    public static void YFl(final Wwa wwa) {
        if (wwa == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        YFl("bidding_receive", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.1
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            @Nullable
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("reveice_ts", jCurrentTimeMillis);
                if (wwa.JGG() == 3) {
                    jSONObject.put("is_icon_only", wwa.mo59293Zu() ? 1 : 0);
                }
                return AlY.m59839Sg().YFl("bidding_receive").m59842Sg(jSONObject.toString());
            }
        });
    }

    public static void YFl(Wwa wwa, final long j3) {
        if (wwa == null) {
            return;
        }
        YFl("bidding_load", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.12
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            @Nullable
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, j3);
                return AlY.m59839Sg().YFl("bidding_load").m59842Sg(jSONObject.toString());
            }
        });
    }

    public static void YFl(final Wwa wwa, final JSONObject jSONObject) {
        if (Sco.YFl(wwa) == null || TextUtils.isEmpty(wwa.DjU())) {
            return;
        }
        YFl("download_gecko_end", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.19
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            @Nullable
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", wwa.Cqy());
                jSONObject2.put("channel_name", wwa.DjU());
                jSONObject2.put("data", jSONObject);
                return AlY.m59839Sg().YFl("download_gecko_end").YFl(wwa.JGG()).m59842Sg(jSONObject2.toString());
            }
        });
    }

    public static void YFl(final String str, final com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl yFl) {
        if (yFl == null) {
            return;
        }
        YFl(str, false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.17
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            @Nullable
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObjectM57940tN = yFl.m57940tN();
                if (jSONObjectM57940tN == null) {
                    jSONObjectM57940tN = new JSONObject();
                }
                InterfaceC6255tN interfaceC6255tNAlY = yFl.AlY();
                if (interfaceC6255tNAlY != null) {
                    interfaceC6255tNAlY.YFl(jSONObjectM57940tN);
                }
                return AlY.m59839Sg().YFl(str).YFl(yFl.YFl().JGG()).m59842Sg(jSONObjectM57940tN.toString());
            }
        });
    }

    public static void YFl(String str, boolean z2, InterfaceC6891Sg interfaceC6891Sg) {
        int iMo59638Sg = rkt.JwO().mo59638Sg(str);
        if (TextUtils.isEmpty(str) || iMo59638Sg == 0 || interfaceC6891Sg == null) {
            return;
        }
        boolean z3 = iMo59638Sg == 100;
        if (!z3) {
            z3 = ((int) ((Math.random() * 100.0d) + 1.0d)) <= iMo59638Sg;
        }
        if (z3) {
            C6707lG.m59193wN().YFl(interfaceC6891Sg, z2);
        }
    }

    /* JADX INFO: renamed from: tN */
    public static void m59899tN(final String str) {
        YFl("request_monitor_daily", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.15
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            @Nullable
            public InterfaceC6895tN getLogStats() throws Exception {
                return AlY.m59839Sg().YFl("request_monitor_daily").m59842Sg(str);
            }
        });
    }

    /* JADX INFO: renamed from: tN */
    private boolean m59900tN(AlY alY) {
        return alY == null;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59901Sg(final AlY alY) {
        if (m59900tN(alY)) {
            return;
        }
        alY.YFl("show_backup_endcard");
        C6707lG.m59193wN().YFl(new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.21
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                return alY;
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public void m59902Sg(final String str) {
        YFl("close_playable_test_tool", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.3
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                } catch (Throwable unused) {
                }
                return AlY.m59839Sg().YFl("close_playable_test_tool").m59842Sg(jSONObject.toString());
            }
        });
    }

    public void YFl(final long j3, final long j4) {
        final long j5 = j4 - j3;
        YFl("general_label", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.5
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                int i3 = !pDU.f66821Sg.get() ? 1 : 0;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("starttime", j3);
                    jSONObject.put("endtime", j4);
                    jSONObject.put("start_type", i3);
                } catch (Throwable unused) {
                }
                return AlY.m59839Sg().YFl("general_label").qsH(String.valueOf(j5)).m59842Sg(jSONObject.toString());
            }
        });
    }

    public void YFl(final AlY alY) {
        if (m59900tN(alY)) {
            return;
        }
        alY.YFl("express_ad_render");
        C6707lG.m59193wN().YFl(new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.20
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                return alY;
            }
        });
    }

    public void YFl(final String str) {
        YFl("click_playable_test_tool", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.2
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                } catch (Throwable unused) {
                }
                return AlY.m59839Sg().YFl("click_playable_test_tool").m59842Sg(jSONObject.toString());
            }
        });
    }

    public void YFl(final String str, final int i3, final String str2) {
        YFl("use_playable_test_tool_error", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.4
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                    jSONObject.put("error_code", i3);
                    jSONObject.put("error_message", str2);
                } catch (Throwable unused) {
                }
                return AlY.m59839Sg().YFl("use_playable_test_tool_error").m59842Sg(jSONObject.toString());
            }
        });
    }

    public void YFl(final String str, final String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        YFl(str, false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.8
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                return AlY.m59839Sg().YFl(str).m59842Sg(str2);
            }
        });
    }

    public void YFl(final String str, final JSONObject jSONObject) {
        if (str == null || jSONObject == null) {
            return;
        }
        YFl(str, false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.7
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                return AlY.m59839Sg().YFl(str).m59842Sg(jSONObject.toString());
            }
        });
    }

    public void YFl(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Object objOpt = jSONObject.opt("device_ad_mediation_platform");
        if (!(objOpt instanceof String) || TextUtils.isEmpty((String) objOpt)) {
            return;
        }
        YFl("ad_revenue", true, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.10
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                try {
                    jSONObject.put(NotificationCompat.CATEGORY_EVENT, 272);
                    jSONObject.put(CommonUrlParts.UUID, com.bytedance.sdk.openadsdk.core.YoT.m58979tN(C6707lG.YFl()));
                    String strYFl = "";
                    try {
                        if (com.bytedance.sdk.openadsdk.core.YoT.YFl(C6707lG.YFl()) != null) {
                            strYFl = com.bytedance.sdk.openadsdk.core.YoT.YFl(C6707lG.YFl());
                        }
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                    jSONObject.put("device_id", strYFl);
                    jSONObject.put(C12918ad.f95385A, "android");
                    jSONObject.put("partner", "PangleSDK");
                } catch (Throwable th2) {
                    th2.getMessage();
                }
                return AlY.m59839Sg().YFl("ad_revenue").m59842Sg(jSONObject.toString());
            }
        });
    }

    /* JADX INFO: renamed from: tN */
    public void m59903tN() {
        YFl("blind_mode_status", true, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.tN.9
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                return AlY.m59839Sg().YFl("blind_mode_status");
            }
        });
    }
}
