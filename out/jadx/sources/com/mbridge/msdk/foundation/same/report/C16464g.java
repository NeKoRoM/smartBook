package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.json.C12918ad;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16390n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16508f;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.g */
/* JADX INFO: loaded from: classes12.dex */
public final class C16464g {

    /* JADX INFO: renamed from: a */
    private static Handler f123431a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public static void m112796a(CampaignEx campaignEx, String str, String str2, String str3) {
        if (campaignEx == null || !campaignEx.isMraid()) {
            return;
        }
        C16390n c16390n = new C16390n("m_download_end", !TextUtils.isEmpty(campaignEx.getMraid()) ? 1 : 3, "0", "", campaignEx.getId(), str2, str, String.valueOf(campaignEx.getKeyIaRst()));
        c16390n.m112432e(campaignEx.getId());
        c16390n.m112434f(campaignEx.getRequestId());
        c16390n.m112460s(campaignEx.getCurrentLocalRid());
        c16390n.m112436g(campaignEx.getRequestIdNotice());
        c16390n.m112425c(campaignEx.getAdSpaceT());
        c16390n.m112429d(str3);
        c16390n.m112431e(7);
        c16390n.m112417a(C16485ab.m112914m(C16315c.m112030m().m111984c()));
        c16390n.m112428d(campaignEx.isMraid() ? C16390n.f123011a : C16390n.f123012b);
        C16457d.m112733a().m112739a(c16390n, campaignEx);
    }

    /* JADX INFO: renamed from: a */
    public static void m112797a(C16390n c16390n, Context context, String str) {
        if (c16390n != null) {
            c16390n.m112418a("2000063");
            c16390n.m112426c(str);
            c16390n.m112417a(C16485ab.m112914m(context));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, c16390n.m112416a());
                jSONObject.put(BidResponsedEx.KEY_CID, c16390n.m112430e());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, c16390n.m112424c());
                jSONObject.put("network_type", c16390n.m112443k());
                jSONObject.put("rid", c16390n.m112433f());
                jSONObject.put("rid_n", c16390n.m112435g());
                jSONObject.put("reason", c16390n.m112437h());
                C16457d.m112733a().m112748a(jSONObject);
            } catch (Throwable th) {
                C16489af.m112967b("VideoDataReport", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112798a(C16390n c16390n, String str, CampaignEx campaignEx) {
        int adType;
        if (c16390n != null) {
            c16390n.m112442j(C16508f.m113135c());
            if (campaignEx != null && ((adType = campaignEx.getAdType()) == 94 || adType == 287)) {
                C16457d.m112733a().m112739a(c16390n, campaignEx);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, c16390n.m112416a());
                jSONObject.put("result", c16390n.m112447m());
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, c16390n.m112449n());
                jSONObject.put(BidResponsedEx.KEY_CID, c16390n.m112430e());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, c16390n.m112424c());
                jSONObject.put("reason", c16390n.m112437h());
                jSONObject.put("ad_type", c16390n.m112427d());
                jSONObject.put("rid", c16390n.m112433f());
                jSONObject.put("rid_n", c16390n.m112435g());
                jSONObject.put("network_type", c16390n.m112443k());
                jSONObject.put("mraid_type", c16390n.m112411B());
                jSONObject.put("devid", c16390n.m112441j());
                jSONObject.put("type", c16390n.m112461t());
                if (c16390n.m112420b() != null) {
                    jSONObject.put("resource_type", c16390n.m112420b());
                }
                if (!TextUtils.isEmpty(c16390n.m112459s())) {
                    jSONObject.put(CampaignEx.ENDCARD_URL, c16390n.m112459s());
                }
                C16457d.m112733a().m112748a(jSONObject);
            } catch (Throwable th) {
                C16489af.m112967b("VideoDataReport", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m112799b(C16390n c16390n, Context context, String str) {
        if (c16390n != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, c16390n.m112416a());
                jSONObject.put(BidResponsedEx.KEY_CID, c16390n.m112430e());
                jSONObject.put("rid", c16390n.m112433f());
                jSONObject.put("rid_n", c16390n.m112435g());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, c16390n.m112424c());
                jSONObject.put("network_type", c16390n.m112443k());
                jSONObject.put("mraid_type", c16390n.m112411B());
                jSONObject.put(C12918ad.f95385A, "1");
                C16457d.m112733a().m112748a(jSONObject);
            } catch (Throwable th) {
                C16489af.m112967b("VideoDataReport", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m112800b(C16390n c16390n, String str, CampaignEx campaignEx) {
        if (c16390n != null) {
            c16390n.m112418a("2000059");
            c16390n.m112426c(str);
            c16390n.m112417a(C16485ab.m112914m(C16315c.m112030m().m111984c()));
            c16390n.m112442j(C16508f.m113135c());
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, c16390n.m112416a());
                jSONObject.put("result", c16390n.m112447m());
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, c16390n.m112449n());
                jSONObject.put(BidResponsedEx.KEY_CID, c16390n.m112430e());
                jSONObject.put("reason", c16390n.m112437h());
                jSONObject.put("ad_type", c16390n.m112427d());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, c16390n.m112424c());
                jSONObject.put("devid", c16390n.m112441j());
                jSONObject.put("mraid_type", c16390n.m112411B());
                jSONObject.put("network_type", c16390n.m112443k());
                jSONObject.put("rid_n", c16390n.m112435g());
                jSONObject.put("rid", c16390n.m112433f());
                if (!TextUtils.isEmpty(c16390n.m112459s())) {
                    jSONObject.put(CampaignEx.ENDCARD_URL, c16390n.m112459s());
                }
                if (!TextUtils.isEmpty(c16390n.m112461t())) {
                    jSONObject.put("type", c16390n.m112461t());
                }
                if (c16390n.m112420b() != null) {
                    jSONObject.put("resource_type", c16390n.m112420b());
                }
                C16457d.m112733a().m112748a(jSONObject);
            } catch (Throwable th) {
                C16489af.m112967b("VideoDataReport", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m112801c(C16390n c16390n, Context context, String str) {
        if (c16390n != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, c16390n.m112416a());
                jSONObject.put(BidResponsedEx.KEY_CID, c16390n.m112430e());
                jSONObject.put("rid", c16390n.m112433f());
                jSONObject.put("rid_n", c16390n.m112435g());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, c16390n.m112424c());
                jSONObject.put("reason", c16390n.m112437h());
                jSONObject.put("case", c16390n.m112412C());
                jSONObject.put("network_type", c16390n.m112443k());
                C16457d.m112733a().m112748a(jSONObject);
            } catch (Throwable th) {
                C16489af.m112967b("VideoDataReport", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m112802d(C16390n c16390n, Context context, String str) {
        if (c16390n != null) {
            c16390n.m112418a("2000060");
            c16390n.m112426c(str);
            c16390n.m112417a(C16485ab.m112914m(context));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, c16390n.m112416a());
                jSONObject.put(BidResponsedEx.KEY_CID, c16390n.m112430e());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, c16390n.m112424c());
                jSONObject.put("network_type", c16390n.m112443k());
                jSONObject.put("mraid_type", c16390n.m112411B());
                jSONObject.put("rid_n", c16390n.m112435g());
                jSONObject.put("rid", c16390n.m112433f());
                C16457d.m112733a().m112748a(jSONObject);
            } catch (Throwable th) {
                C16489af.m112967b("VideoDataReport", th.getMessage());
            }
        }
    }
}
