package com.mbridge.msdk.foundation.same.report;

import androidx.core.app.NotificationCompat;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import com.mbridge.msdk.foundation.entity.C16390n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.n */
/* JADX INFO: loaded from: classes11.dex */
public final class C16471n {
    /* JADX INFO: renamed from: a */
    public static String m112847a(C16390n c16390n) {
        if (c16390n == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, c16390n.m112416a());
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, C16494ak.m113027a(c16390n.m112465v()));
            jSONObject.put("template", C16494ak.m113027a(c16390n.m112467w()));
            jSONObject.put(TtmlNode.TAG_LAYOUT, C16494ak.m113027a(c16390n.m112468x()));
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, C16494ak.m113027a(c16390n.m112424c()));
            jSONObject.put(BidResponsedEx.KEY_CID, C16494ak.m113027a(c16390n.m112430e()));
            if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put("network_str", c16390n.m112445l());
                jSONObject.put("network_type", c16390n.m112443k());
            }
            return jSONObject.toString();
        } catch (Exception e3) {
            C16489af.m112967b("VideoDataReport", e3.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112848a(List<C16390n> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (C16390n c16390n : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                if (c16390n.m112420b() != null) {
                    jSONObject.put("resource_type", c16390n.m112420b());
                }
                if (c16390n.m112439i() != null) {
                    jSONObject.put("creative", c16390n.m112439i());
                }
                jSONObject.put(C14170v8.h.f104159W, c16390n.m112416a());
                jSONObject.put("result", c16390n.m112447m());
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, c16390n.m112449n());
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, c16390n.m112451o());
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_LENGTHL, c16390n.m112453p());
                jSONObject.put("reason", c16390n.m112437h());
                jSONObject.put(BidResponsedEx.KEY_CID, c16390n.m112430e());
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, c16390n.m112455q());
                jSONObject.put("rid", c16390n.m112433f());
                jSONObject.put("rid_n", c16390n.m112435g());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, c16390n.m112424c());
                jSONObject.put("offer_url", c16390n.m112457r());
                if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("network_type", c16390n.m112443k());
                    jSONObject.put("network_str", c16390n.m112445l());
                }
                C16457d.m112733a().m112748a(jSONObject);
            } catch (Throwable th) {
                C16489af.m112967b("VideoDataReport", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m112849b(C16390n c16390n) {
        if (c16390n != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, c16390n.m112416a());
                jSONObject.put("error", C16494ak.m113027a(c16390n.m112414E()));
                jSONObject.put("template_url", C16494ak.m113027a(c16390n.m112413D()));
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, C16494ak.m113027a(c16390n.m112424c()));
                jSONObject.put(BidResponsedEx.KEY_CID, C16494ak.m113027a(c16390n.m112430e()));
                if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("network_str", c16390n.m112445l());
                    jSONObject.put("network_type", c16390n.m112443k());
                }
                C16457d.m112733a().m112748a(jSONObject);
            } catch (Exception e3) {
                C16489af.m112967b("VideoDataReport", e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m112850b(List<C16390n> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (C16390n c16390n : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, c16390n.m112416a());
                jSONObject.put("result", c16390n.m112447m());
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, c16390n.m112449n());
                jSONObject.put(CampaignEx.ENDCARD_URL, c16390n.m112459s());
                jSONObject.put(BidResponsedEx.KEY_CID, c16390n.m112430e());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, c16390n.m112424c());
                jSONObject.put("reason", c16390n.m112437h());
                jSONObject.put("ad_type", c16390n.m112427d());
                jSONObject.put("rid", c16390n.m112433f());
                jSONObject.put("rid_n", c16390n.m112435g());
                jSONObject.put("type", c16390n.m112461t());
                jSONObject.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, c16390n.m112463u());
                C16457d.m112733a().m112748a(jSONObject);
            } catch (Throwable th) {
                C16489af.m112967b("VideoDataReport", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m112851c(List<C16390n> list) {
        if (list != null) {
            try {
                if (list.isEmpty()) {
                    return;
                }
                for (C16390n c16390n : list) {
                    if (c16390n != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(C14170v8.h.f104159W, c16390n.m112416a());
                            jSONObject.put(NotificationCompat.CATEGORY_EVENT, C16494ak.m113027a(c16390n.m112465v()));
                            jSONObject.put("template", C16494ak.m113027a(c16390n.m112467w()));
                            jSONObject.put(TtmlNode.TAG_LAYOUT, C16494ak.m113027a(c16390n.m112468x()));
                            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, C16494ak.m113027a(c16390n.m112424c()));
                            jSONObject.put(BidResponsedEx.KEY_CID, C16494ak.m113027a(c16390n.m112430e()));
                            if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                                jSONObject.put("network_str", c16390n.m112445l());
                                jSONObject.put("network_type", c16390n.m112443k());
                            }
                            C16457d.m112733a().m112748a(jSONObject);
                        } catch (Exception e3) {
                            C16489af.m112967b("VideoDataReport", e3.getMessage());
                        }
                    }
                }
            } catch (Throwable th) {
                C16489af.m112967b("VideoDataReport", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m112852d(List<C16390n> list) {
        if (list != null) {
            try {
                if (list.isEmpty()) {
                    return;
                }
                for (C16390n c16390n : list) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C14170v8.h.f104159W, c16390n.m112416a());
                    jSONObject.put(BidResponsedEx.KEY_CID, c16390n.m112430e());
                    jSONObject.put(CampaignEx.JSON_KEY_IMAGE_URL, c16390n.m112469y());
                    jSONObject.put("reason", c16390n.m112437h());
                    jSONObject.put("rid", c16390n.m112433f());
                    jSONObject.put("rid_n", c16390n.m112435g());
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, c16390n.m112424c());
                    if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                        jSONObject.put("network_type", c16390n.m112443k());
                    }
                    C16457d.m112733a().m112748a(jSONObject);
                }
            } catch (Throwable th) {
                C16489af.m112967b("VideoDataReport", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m112853e(List<C16390n> list) {
        if (list != null) {
            try {
                if (list.isEmpty()) {
                    return;
                }
                for (C16390n c16390n : list) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C14170v8.h.f104159W, c16390n.m112416a());
                    jSONObject.put("reason", c16390n.m112437h());
                    jSONObject.put(BidResponsedEx.KEY_CID, c16390n.m112430e());
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, c16390n.m112455q());
                    jSONObject.put("rid", c16390n.m112433f());
                    jSONObject.put("rid_n", c16390n.m112435g());
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, c16390n.m112424c());
                    jSONObject.put("offer_url", c16390n.m112457r());
                    if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                        jSONObject.put("network_type", c16390n.m112443k());
                        jSONObject.put("network_str", c16390n.m112445l());
                    }
                    C16457d.m112733a().m112748a(jSONObject);
                }
            } catch (Throwable th) {
                C16489af.m112967b("VideoDataReport", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m112854f(List<C16390n> list) {
        if (list == null) {
            return null;
        }
        try {
            if (list.isEmpty()) {
                return null;
            }
            for (C16390n c16390n : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, c16390n.m112416a());
                jSONObject.put(BidResponsedEx.KEY_CID, c16390n.m112430e());
                jSONObject.put("template_url", c16390n.m112413D());
                jSONObject.put("reason", c16390n.m112437h());
                jSONObject.put("rid", c16390n.m112433f());
                jSONObject.put("rid_n", c16390n.m112435g());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, c16390n.m112424c());
                jSONObject.put("result", c16390n.m112447m());
                if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("network_type", c16390n.m112443k());
                }
                C16457d.m112733a().m112748a(jSONObject);
            }
            return null;
        } catch (Throwable th) {
            C16489af.m112967b("VideoDataReport", th.getMessage());
            return null;
        }
    }
}
