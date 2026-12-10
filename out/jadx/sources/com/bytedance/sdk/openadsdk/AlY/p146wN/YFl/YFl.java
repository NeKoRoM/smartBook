package com.bytedance.sdk.openadsdk.AlY.p146wN.YFl;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.AlY.DSW;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.AlY;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6250EH;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6251GA;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6252Sg;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6254nc;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6256vc;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6257wN;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.NjR;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.pDU;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.qsH;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import com.bytedance.sdk.openadsdk.utils.C6958Ne;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class YFl {
    private static final Map<com.bykv.p040vk.openvk.YFl.YFl.YFl.p050Sg.YFl, C6250EH> YFl = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: Access modifiers changed from: private */
    public static String AlY(C5501tN c5501tN) {
        return new File(c5501tN.m55752Sg(), c5501tN.pDU()).getAbsolutePath();
    }

    public static void AlY(com.bykv.p040vk.openvk.YFl.YFl.YFl.p050Sg.YFl yFl, C6250EH.YFl yFl2) {
        C6250EH c6250eh;
        if (yFl == null || yFl2 == null || (c6250eh = YFl.get(yFl)) == null) {
            return;
        }
        C5501tN c5501tNAlY = c6250eh.AlY();
        Wwa wwaM57924wN = c6250eh.m57924wN();
        if (c5501tNAlY == null || wwaM57924wN == null) {
            return;
        }
        long jYFl = yFl2.YFl();
        long jM57931tN = yFl2.m57931tN();
        C6252Sg c6252Sg = new C6252Sg();
        c6252Sg.YFl(yFl2.m57926Sg());
        c6252Sg.m57938Sg(jM57931tN);
        c6252Sg.YFl(yFl2.AlY());
        c6252Sg.m57937Sg(yFl2.m57935wN());
        com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl yFl3 = new com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl(wwaM57924wN, Sco.YFl(wwaM57924wN), YFl(wwaM57924wN, c6250eh.m57922Sg(), c6250eh.m57923tN(), c5501tNAlY), c6252Sg);
        yFl3.YFl(yFl2.m57930nc());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, jYFl);
            jSONObject.put("percent", yFl2.m57934vc());
            YFl(yFl3, "endcard_skip", jSONObject);
        } catch (JSONException e3) {
            YoT.YFl("TTAD.VideoEventManager", "", e3);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57952Sg(com.bykv.p040vk.openvk.YFl.YFl.YFl.p050Sg.YFl yFl, C6250EH.YFl yFl2) {
        C6250EH c6250eh;
        if (yFl == null || yFl2 == null || (c6250eh = YFl.get(yFl)) == null) {
            return;
        }
        C5501tN c5501tNAlY = c6250eh.AlY();
        Wwa wwaM57924wN = c6250eh.m57924wN();
        if (c5501tNAlY == null || wwaM57924wN == null) {
            return;
        }
        long jYFl = yFl2.YFl();
        long jM57931tN = yFl2.m57931tN();
        if (jM57931tN <= 0 || jYFl <= 0) {
            return;
        }
        C6257wN c6257wN = new C6257wN();
        c6257wN.YFl(yFl2.m57926Sg());
        c6257wN.m57950Sg(jM57931tN);
        JSONObject jSONObjectYFl = YFl(wwaM57924wN, c6250eh.m57922Sg(), c6250eh.m57923tN(), c5501tNAlY);
        int i3 = c5501tNAlY.AlY;
        if (i3 > 0) {
            try {
                jSONObjectYFl.put("play_time", i3);
            } catch (JSONException e3) {
                YoT.YFl("TTAD.VideoEventManager", "", e3);
            }
        }
        com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl yFl3 = new com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl(wwaM57924wN, Sco.YFl(wwaM57924wN), jSONObjectYFl, c6257wN);
        yFl3.YFl(yFl2.m57930nc());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, jYFl);
            jSONObject.put("percent", yFl2.m57934vc());
            YFl(yFl3, "feed_continue", jSONObject);
        } catch (JSONException e4) {
            YoT.YFl("TTAD.VideoEventManager", "", e4);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57953Sg(com.bykv.p040vk.openvk.YFl.YFl.YFl.p050Sg.YFl yFl, C6250EH.YFl yFl2, DSW dsw) {
        if (yFl == null || yFl2 == null) {
            return;
        }
        m57957wN(yFl, yFl2);
        C6250EH c6250eh = YFl.get(yFl);
        if (c6250eh == null) {
            return;
        }
        C5501tN c5501tNAlY = c6250eh.AlY();
        Wwa wwaM57924wN = c6250eh.m57924wN();
        if (c5501tNAlY == null || wwaM57924wN == null) {
            return;
        }
        long jYFl = yFl2.YFl();
        long jM57931tN = yFl2.m57931tN();
        C6256vc c6256vc = new C6256vc();
        c6256vc.m57949Sg(yFl2.m57926Sg());
        c6256vc.YFl(jM57931tN);
        c6256vc.YFl(yFl2.qsH());
        JSONObject jSONObjectYFl = YFl(wwaM57924wN, c6250eh.m57922Sg(), c6250eh.m57923tN(), c5501tNAlY);
        int i3 = c5501tNAlY.AlY;
        if (i3 > 0) {
            try {
                jSONObjectYFl.put("play_time", i3);
            } catch (JSONException e3) {
                YoT.YFl("TTAD.VideoEventManager", "", e3);
            }
        }
        com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl yFl3 = new com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl(wwaM57924wN, Sco.YFl(wwaM57924wN), jSONObjectYFl, c6256vc);
        yFl3.YFl(yFl2.m57930nc());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, jYFl);
            jSONObject.put("percent", yFl2.m57934vc());
            YFl(yFl3, "feed_over", jSONObject, dsw);
        } catch (JSONException e4) {
            YoT.YFl("TTAD.VideoEventManager", "", e4);
        }
        YFl.remove(yFl);
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57954Sg(com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl<NjR> yFl) {
        C6897tN.YFl("load_video_cancel", yFl);
    }

    public static JSONObject YFl(Wwa wwa, String str, int i3, C5501tN c5501tN) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("session_id", str);
            }
            if (i3 > 0) {
                jSONObject.put("play_type", String.valueOf(i3));
            }
            if (wwa != null) {
                C5500Sg c5500SgBPI = wwa.BPI();
                if (c5500SgBPI != null) {
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, c5500SgBPI.m55728i());
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, Long.valueOf(c5500SgBPI.m55716K()));
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, c5500SgBPI.m55741v());
                    jSONObject.put("player_type", c5501tN.m55750EH());
                    jSONObject.put("video_encode_type", c5501tN.m55755eT() ? 1 : 0);
                }
                jSONObject.put("dp_creative_type", wwa.mo59257Ja());
            }
        } catch (JSONException e3) {
            YoT.YFl("TTAD.VideoEventManager", "", e3);
        }
        return jSONObject;
    }

    public static void YFl(Context context, com.bykv.p040vk.openvk.YFl.YFl.YFl.p050Sg.YFl yFl, C6250EH.YFl yFl2, DSW dsw) {
        C6250EH c6250eh;
        if (context == null || yFl == null || yFl2 == null || (c6250eh = YFl.get(yFl)) == null) {
            return;
        }
        C5501tN c5501tNAlY = c6250eh.AlY();
        Wwa wwaM57924wN = c6250eh.m57924wN();
        if (c5501tNAlY == null || wwaM57924wN == null) {
            return;
        }
        if (!yFl2.m57930nc()) {
            YFl(wwaM57924wN, c5501tNAlY, yFl2);
        }
        qsH qsh = new qsH();
        qsh.YFl(yFl2.m57929eT() ? 1 : 0);
        qsh.m57948Sg(CacheDirFactory.getICacheDir(wwaM57924wN.dBO()).mo55620Sg(c5501tNAlY));
        qsh.YFl(SystemClock.elapsedRealtime() - c6250eh.YFl());
        JSONObject jSONObjectYFl = YFl(wwaM57924wN, c6250eh.m57922Sg(), c6250eh.m57923tN(), c5501tNAlY);
        int i3 = c5501tNAlY.AlY;
        if (i3 > 0) {
            try {
                jSONObjectYFl.put("play_time", i3);
            } catch (JSONException e3) {
                YoT.YFl("TTAD.VideoEventManager", "", e3);
            }
        }
        com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl yFl3 = new com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl(wwaM57924wN, Sco.YFl(wwaM57924wN), jSONObjectYFl, qsh);
        yFl3.YFl(yFl2.m57930nc());
        YFl(yFl3, "feed_play", dsw);
    }

    public static void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.p050Sg.YFl yFl, C6250EH.YFl yFl2) {
        C6250EH c6250eh;
        if (yFl == null || yFl2 == null || (c6250eh = YFl.get(yFl)) == null) {
            return;
        }
        C5501tN c5501tNAlY = c6250eh.AlY();
        Wwa wwaM57924wN = c6250eh.m57924wN();
        if (c5501tNAlY == null || wwaM57924wN == null) {
            return;
        }
        long jYFl = yFl2.YFl();
        long jM57931tN = yFl2.m57931tN();
        if (jM57931tN <= 0 || jYFl <= 0) {
            return;
        }
        com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.DSW dsw = new com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.DSW();
        dsw.YFl(yFl2.m57926Sg());
        dsw.m57921Sg(jM57931tN);
        JSONObject jSONObjectYFl = YFl(wwaM57924wN, c6250eh.m57922Sg(), c6250eh.m57923tN(), c5501tNAlY);
        int i3 = c5501tNAlY.AlY;
        if (i3 > 0) {
            try {
                jSONObjectYFl.put("play_time", i3);
            } catch (JSONException e3) {
                YoT.YFl("TTAD.VideoEventManager", "", e3);
            }
        }
        com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl yFl3 = new com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl(wwaM57924wN, Sco.YFl(wwaM57924wN), jSONObjectYFl, dsw);
        yFl3.YFl(yFl2.m57930nc());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, jYFl);
            jSONObject.put("percent", yFl2.m57934vc());
            YFl(yFl3, "feed_pause", jSONObject);
        } catch (JSONException e4) {
            YoT.YFl("TTAD.VideoEventManager", "", e4);
        }
    }

    public static void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.p050Sg.YFl yFl, C6250EH.YFl yFl2, DSW dsw) {
        C6250EH c6250eh;
        if (yFl == null || yFl2 == null || (c6250eh = YFl.get(yFl)) == null) {
            return;
        }
        C5501tN c5501tNAlY = c6250eh.AlY();
        Wwa wwaM57924wN = c6250eh.m57924wN();
        if (c5501tNAlY == null || wwaM57924wN == null) {
            return;
        }
        long jYFl = yFl2.YFl();
        long jM57931tN = yFl2.m57931tN();
        AlY alY = new AlY();
        alY.m57920Sg(yFl2.m57926Sg());
        alY.YFl(jM57931tN);
        alY.YFl(yFl2.DSW());
        alY.m57919Sg(yFl2.qsH());
        JSONObject jSONObjectYFl = YFl(wwaM57924wN, c6250eh.m57922Sg(), c6250eh.m57923tN(), c5501tNAlY);
        int i3 = c5501tNAlY.AlY;
        if (i3 > 0) {
            try {
                jSONObjectYFl.put("play_time", i3);
            } catch (JSONException e3) {
                YoT.YFl("TTAD.VideoEventManager", "", e3);
            }
        }
        com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl yFl3 = new com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl(wwaM57924wN, Sco.YFl(wwaM57924wN), jSONObjectYFl, alY);
        yFl3.YFl(yFl2.m57930nc());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, jYFl);
            jSONObject.put("percent", yFl2.m57934vc());
            YFl(yFl3, "feed_break", jSONObject, dsw);
        } catch (JSONException e4) {
            YoT.YFl("TTAD.VideoEventManager", "", e4);
        }
    }

    public static void YFl(com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl<C6254nc> yFl) {
        C6897tN.YFl("load_video_error", yFl);
    }

    private static void YFl(com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl yFl, String str) {
        YFl(yFl, str, (JSONObject) null, (DSW) null);
    }

    private static void YFl(com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl yFl, String str, DSW dsw) {
        YFl(yFl, str, (JSONObject) null, dsw);
    }

    private static void YFl(com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl yFl, String str, JSONObject jSONObject) {
        YFl(yFl, str, jSONObject, (DSW) null);
    }

    private static void YFl(final com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl yFl, String str, final JSONObject jSONObject, final DSW dsw) {
        if (yFl == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (yFl.m57941wN() && !TextUtils.isEmpty(yFl.m57939Sg())) {
            String strM57939Sg = yFl.m57939Sg();
            strM57939Sg.hashCode();
            if (strM57939Sg.equals("stream") || strM57939Sg.equals("embeded_ad")) {
                str = "customer_".concat(String.valueOf(str));
            }
        }
        final String str2 = str;
        C6247tN.YFl(System.currentTimeMillis(), yFl.YFl(), yFl.m57939Sg(), str2, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.wN.YFl.YFl.1
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                DSW dsw2;
                try {
                    JSONObject jSONObjectM57940tN = yFl.m57940tN();
                    if (yFl.AlY() != null) {
                        yFl.AlY().YFl(jSONObjectM57940tN);
                    }
                    if (("feed_play".equals(str2) || "feed_over".equals(str2) || "feed_break".equals(str2)) && (dsw2 = dsw) != null) {
                        dsw2.YFl(jSONObjectM57940tN);
                    }
                    jSONObject.put("ad_extra_data", jSONObjectM57940tN.toString());
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void YFl(Wwa wwa, com.bykv.p040vk.openvk.YFl.YFl.YFl.p050Sg.YFl yFl, C5501tN c5501tN) {
        if (wwa == null || yFl == null || c5501tN == null) {
            return;
        }
        String strYFl = C6958Ne.YFl();
        int i3 = CacheDirFactory.getICacheDir(wwa.dBO()).YFl(c5501tN) ? 1 : 2;
        YFl.put(yFl, new C6250EH(SystemClock.elapsedRealtime(), strYFl, i3, c5501tN, wwa));
        JSONObject jSONObjectYFl = YFl(wwa, strYFl, i3, c5501tN);
        String strYFl2 = Sco.YFl(wwa);
        int i4 = c5501tN.AlY;
        if (i4 > 0) {
            try {
                jSONObjectYFl.put("play_time", i4);
            } catch (JSONException e3) {
                YoT.YFl("TTAD.VideoEventManager", "", e3);
            }
        }
        com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl yFl2 = new com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl(wwa, strYFl2, jSONObjectYFl, null);
        yFl2.YFl(c5501tN.m55750EH() == -1);
        YFl(yFl2, "play_start");
    }

    private static void YFl(final Wwa wwa, final C5501tN c5501tN, final C6250EH.YFl yFl) {
        C6897tN.YFl();
        C6897tN.YFl("pangle_video_play_state", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.AlY.wN.YFl.YFl.2
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service_duration", YFl.m57955tN(c5501tN));
                jSONObject.put("player_duration", yFl.m57931tN());
                jSONObject.put("cache_path_type", CacheDirFactory.getCacheType());
                jSONObject.put("url", c5501tN.m55751GA());
                jSONObject.put("path", YFl.AlY(c5501tN));
                jSONObject.put("player_type", c5501tN.m55750EH());
                com.bytedance.sdk.openadsdk.pDU.YFl.AlY alYYFl = com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("pangle_video_play_state");
                Wwa wwa2 = wwa;
                return alYYFl.YFl(wwa2 != null ? wwa2.mo59283Uv() : 0).m59842Sg(jSONObject.toString());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public static long m57955tN(C5501tN c5501tN) {
        if (c5501tN == null) {
            return 0L;
        }
        C5500Sg c5500SgWXo = c5501tN.m55755eT() ? c5501tN.wXo() : c5501tN.aIu();
        if (c5500SgWXo != null) {
            return Double.valueOf(c5500SgWXo.m55713H() * 1000.0d).longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: tN */
    public static void m57956tN(com.bykv.p040vk.openvk.YFl.YFl.YFl.p050Sg.YFl yFl, C6250EH.YFl yFl2) {
        C6250EH c6250eh;
        if (yFl == null || yFl2 == null || (c6250eh = YFl.get(yFl)) == null) {
            return;
        }
        C5501tN c5501tNAlY = c6250eh.AlY();
        Wwa wwaM57924wN = c6250eh.m57924wN();
        if (c5501tNAlY == null || wwaM57924wN == null) {
            return;
        }
        long jYFl = yFl2.YFl();
        long jM57931tN = yFl2.m57931tN();
        pDU pdu = new pDU(yFl2.YoT());
        pdu.YFl(yFl2.m57926Sg());
        pdu.m57947Sg(jM57931tN);
        JSONObject jSONObjectYFl = YFl(wwaM57924wN, c6250eh.m57922Sg(), c6250eh.m57923tN(), c5501tNAlY);
        int i3 = c5501tNAlY.AlY;
        if (i3 > 0) {
            try {
                jSONObjectYFl.put("play_time", i3);
            } catch (JSONException e3) {
                YoT.YFl("TTAD.VideoEventManager", "", e3);
            }
        }
        com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl yFl3 = new com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl(wwaM57924wN, Sco.YFl(wwaM57924wN), jSONObjectYFl, pdu);
        yFl3.YFl(yFl2.m57930nc());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, jYFl);
            jSONObject.put("percent", yFl2.m57934vc());
            YFl(yFl3, "play_error", jSONObject);
        } catch (JSONException e4) {
            YoT.YFl("TTAD.VideoEventManager", "", e4);
        }
        YFl.remove(yFl);
    }

    /* JADX INFO: renamed from: wN */
    public static void m57957wN(com.bykv.p040vk.openvk.YFl.YFl.YFl.p050Sg.YFl yFl, C6250EH.YFl yFl2) {
        C6250EH c6250eh;
        if (yFl == null || yFl2 == null || yFl2.NjR() <= 0 || (c6250eh = YFl.get(yFl)) == null) {
            return;
        }
        C5501tN c5501tNAlY = c6250eh.AlY();
        Wwa wwaM57924wN = c6250eh.m57924wN();
        if (c5501tNAlY == null || wwaM57924wN == null) {
            return;
        }
        long jM57931tN = yFl2.m57931tN();
        C6251GA c6251ga = new C6251GA();
        c6251ga.YFl(yFl2.m57926Sg());
        c6251ga.m57936Sg(jM57931tN);
        c6251ga.YFl(yFl2.NjR());
        JSONObject jSONObjectYFl = YFl(wwaM57924wN, c6250eh.m57922Sg(), c6250eh.m57923tN(), c5501tNAlY);
        int i3 = c5501tNAlY.AlY;
        if (i3 > 0) {
            try {
                jSONObjectYFl.put("play_time", i3);
            } catch (JSONException e3) {
                YoT.YFl("TTAD.VideoEventManager", "", e3);
            }
        }
        com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl yFl3 = new com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.YFl(wwaM57924wN, Sco.YFl(wwaM57924wN), jSONObjectYFl, c6251ga);
        yFl3.YFl(yFl2.m57930nc());
        YFl(yFl3, "play_buffer");
    }
}
