package com.mbridge.msdk.newreward.function.common;

import android.content.Context;
import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C16396b;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16497an;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16699d;
import com.mbridge.msdk.newreward.function.p296c.p299c.C16709n;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MBridgeGlobalCommon {
    public static String SESSION_ID = "";
    public static Map<String, InterfaceC17246h> showRewardListenerMap = new HashMap();

    public static String addQueryParameter(String str, String str2, String str3) {
        if (str != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            try {
                String strEncode = URLEncoder.encode(str2, C16907C.UTF8_NAME);
                String strEncode2 = URLEncoder.encode(str3, C16907C.UTF8_NAME);
                StringBuilder sb = new StringBuilder(str);
                if (!str.contains("?")) {
                    sb.append("?");
                } else if (!str.endsWith(C14170v8.i.f104244c) && !str.endsWith("?")) {
                    sb.append(C14170v8.i.f104244c);
                }
                sb.append(strEncode);
                sb.append(C14170v8.i.f104242b);
                sb.append(strEncode2);
                return sb.toString();
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("MBridgeGlobalCommon", "addQueryParameter", e3);
                }
            }
        }
        return "";
    }

    public static String getIsReadyNotReadyReasonType(C16686b c16686b) {
        if (c16686b == null) {
            return "8";
        }
        AbstractC16699d<?> abstractC16699dM113916w = c16686b.m113916w();
        if (abstractC16699dM113916w != null && !abstractC16699dM113916w.mo113961d()) {
            return "4";
        }
        if (!c16686b.m113852A()) {
            return "10";
        }
        List<C16685a> listM113914u = c16686b.m113914u();
        if (listM113914u == null || listM113914u.isEmpty()) {
            return "8";
        }
        for (C16685a c16685a : listM113914u) {
            if (c16685a != null) {
                C16709n c16709nM113843d = c16685a.m113843d();
                if (c16709nM113843d != null && !c16709nM113843d.mo113961d()) {
                    return "1";
                }
                AbstractC16699d<?> abstractC16699dM113841c = c16685a.m113841c();
                if (abstractC16699dM113841c != null && !abstractC16699dM113841c.mo113961d()) {
                    return "2";
                }
                AbstractC16699d<?> abstractC16699dM113845f = c16685a.m113845f();
                if (abstractC16699dM113845f != null && !abstractC16699dM113845f.mo113961d()) {
                    return "6";
                }
            }
        }
        return "0";
    }

    public static void handlerCampaigns(String str, C16686b c16686b, List<CampaignEx> list, List<C16685a> list2) {
        if (c16686b == null || list == null || list2 == null) {
            return;
        }
        for (CampaignEx campaignEx : list) {
            try {
                campaignEx.setRequestId(c16686b.m113889f());
                campaignEx.setLocalRequestId(str);
                campaignEx.setCampaignUnitId(c16686b.m113885e());
                C16685a c16685a = new C16685a(c16686b);
                c16685a.m113842c(campaignEx.getRequestIdNotice());
                c16685a.m113839b(campaignEx.getAppName());
                c16685a.m113836a(campaignEx.getId());
                c16685a.m113835a(campaignEx);
                list2.add(c16685a);
                if (!C16396b.m112487a().m112488a("new_bridge_reward_show") && !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()) && campaignEx.getAdSpaceT() != 2) {
                    String cMPTEntryUrl = campaignEx.getCMPTEntryUrl();
                    boolean zM113077i = C16494ak.m113077i(cMPTEntryUrl);
                    c16686b.m113876b(!zM113077i);
                    if (!zM113077i) {
                        cMPTEntryUrl = addQueryParameter(cMPTEntryUrl, "dyview", MBridgeCommon.DYNAMIC_VIEW_TEMPLATE_VALUE);
                    }
                    campaignEx.setCMPTEntryUrl(cMPTEntryUrl);
                }
                if (TextUtils.isEmpty(c16686b.m113853B())) {
                    c16686b.m113897h(campaignEx.getCMPTEntryUrl());
                    c16686b.m113896h(campaignEx.getMof_tplid());
                }
                long candidateCacheTime = campaignEx.getCandidateCacheTime();
                if (candidateCacheTime > 0) {
                    c16686b.m113873b((candidateCacheTime * 1000) + System.currentTimeMillis());
                }
                c16686b.m113902j(campaignEx.getVcn());
                c16686b.m113904k(campaignEx.getTokenRule());
                CampaignEx.C16376c rewardTemplateMode = campaignEx.getRewardTemplateMode();
                if (!C16396b.m112487a().m112488a("new_bridge_reward_show")) {
                    if (rewardTemplateMode != null) {
                        c16686b.m113898i(rewardTemplateMode.m112251b());
                        String strM112255e = rewardTemplateMode.m112255e();
                        if (!TextUtils.isEmpty(strM112255e) && campaignEx.getAdSpaceT() != 2) {
                            boolean zM113077i2 = C16494ak.m113077i(strM112255e);
                            c16685a.m113837a(!zM113077i2);
                            if (!zM113077i2) {
                                strM112255e = addQueryParameter(strM112255e, "dyview", MBridgeCommon.DYNAMIC_VIEW_TEMPLATE_VALUE);
                            }
                            rewardTemplateMode.m112252b(strM112255e);
                            campaignEx.setRewardTemplateMode(rewardTemplateMode);
                        }
                    }
                    String str2 = campaignEx.getendcard_url();
                    if (!TextUtils.isEmpty(str2)) {
                        boolean zM113084l = C16494ak.m113084l(str2);
                        boolean zM113077i3 = C16494ak.m113077i(str2);
                        if (!zM113084l && !zM113077i3) {
                            campaignEx.setendcard_url(addQueryParameter(str2, "isplayableec", "0"));
                        }
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("MBridgeGlobalCommon", "handlerCampaigns", e3);
                }
            }
        }
        c16686b.m113875b(list);
        c16686b.m113868a(list2);
    }

    public static void setAlertDialogText(String str, String str2, String str3, String str4, String str5) {
        Context contextM111984c = C16315c.m112030m().m111984c();
        if (!TextUtils.isEmpty(str2)) {
            C16497an.m113094b(contextM111984c, "MBridge_ConfirmTitle" + str, str2.trim());
        }
        if (!TextUtils.isEmpty(str3)) {
            C16497an.m113094b(contextM111984c, "MBridge_ConfirmContent" + str, str3.trim());
        }
        if (!TextUtils.isEmpty(str5)) {
            C16497an.m113094b(contextM111984c, "MBridge_CancelText" + str, str5.trim());
        }
        if (TextUtils.isEmpty(str4)) {
            return;
        }
        C16497an.m113094b(contextM111984c, "MBridge_ConfirmText" + str, str4.trim());
    }
}
