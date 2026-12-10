package com.mbridge.msdk.foundation.same;

import android.content.Context;
import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16508f;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.c */
/* JADX INFO: loaded from: classes13.dex */
public final class C16402c {

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.c$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract void mo112514a(String str, C16456c c16456c);
    }

    /* JADX INFO: renamed from: a */
    public static long m112508a(long j3, long j4) {
        return j3 >= 0 ? j3 : j4;
    }

    /* JADX INFO: renamed from: a */
    public static String m112509a(List<CampaignEx> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (CampaignEx campaignEx : list) {
            if (campaignEx != null && campaignEx.getCreativeId() != 0) {
                arrayList.add(campaignEx);
            }
        }
        if (arrayList.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            try {
                CampaignEx campaignEx2 = (CampaignEx) arrayList.get(i3);
                if (campaignEx2 != null) {
                    long creativeId = campaignEx2.getCreativeId();
                    if (i3 == arrayList.size() - 1) {
                        sb.append(creativeId);
                    } else {
                        sb.append(creativeId);
                        sb.append(StringUtils.COMMA);
                    }
                }
            } catch (Exception e3) {
                C16489af.m112968b("SameCommon", "getCreativeID", e3);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m112510a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str2 : str.split(C14170v8.i.f104244c)) {
                String[] strArrSplit = str2.split(C14170v8.i.f104242b);
                String str3 = "";
                if (strArrSplit.length == 2) {
                    String str4 = strArrSplit[0];
                    if (!TextUtils.isEmpty(str4)) {
                        String str5 = strArrSplit[1];
                        if (str5 != null) {
                            str3 = str5;
                        }
                        jSONObject.put(str4, str3);
                    }
                } else if (strArrSplit.length == 1) {
                    String str6 = strArrSplit[0];
                    if (!TextUtils.isEmpty(str6)) {
                        jSONObject.put(str6, "");
                    }
                }
            }
            return jSONObject;
        } catch (Exception e3) {
            C16489af.m112965a("SameCommon", "coverReportMessage", e3);
            return null;
        } catch (Throwable th) {
            C16489af.m112965a("SameCommon", "coverReportMessage", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112511a(CampaignEx campaignEx, Context context, C16456c c16456c, a aVar) {
        int i3;
        if (campaignEx == null || aVar == null) {
            return;
        }
        if (c16456c == null) {
            try {
                c16456c = new C16456c();
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                    return;
                }
                return;
            }
        }
        boolean zM113057c = C16494ak.m113057c(campaignEx);
        int iM113060d = C16494ak.m113060d(context, campaignEx.getPackageName());
        if (context != null) {
            try {
                i3 = C16508f.m113136c(context) ? 1 : 2;
            } catch (Exception e4) {
                C16489af.m112967b("SameCommon", e4.getMessage());
                i3 = 0;
            }
        } else {
            i3 = 0;
        }
        C16458e c16458e = new C16458e();
        c16458e.m112758a(BidResponsedEx.KEY_CID, campaignEx.getId());
        c16458e.m112758a(CampaignEx.JSON_KEY_WITHOUT_INSTALL_CHECK, Integer.valueOf(campaignEx.getWtick()));
        c16458e.m112758a(CampaignEx.JSON_KEY_RETARGET_OFFER, Integer.valueOf(campaignEx.getRetarget_offer()));
        c16458e.m112758a("ind", Integer.valueOf(iM113060d));
        c16458e.m112758a(C14170v8.h.f104194q, 1);
        c16458e.m112758a(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME, 0);
        c16458e.m112758a("per", Integer.valueOf(i3));
        if (zM113057c) {
            if (iM113060d != 1) {
                c16456c.m112686a("m_campaign_filtered", c16458e);
                aVar.mo112514a("m_campaign_filtered", c16456c);
            }
            c16456c.m112686a("m_campaign_ind_retarget", c16458e);
            aVar.mo112514a("m_campaign_ind_retarget", c16456c);
            return;
        }
        if (iM113060d == 1) {
            c16456c.m112686a("m_campaign_filtered", c16458e);
            aVar.mo112514a("m_campaign_filtered", c16456c);
        }
        c16456c.m112686a("m_campaign_ind_unretarget", c16458e);
        aVar.mo112514a("m_campaign_ind_unretarget", c16456c);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m112512a(Context context, CampaignEx campaignEx) {
        if (context != null && campaignEx != null) {
            boolean zM113056c = C16494ak.m113056c(context, campaignEx.getPackageName());
            if (C16494ak.m113057c(campaignEx) || campaignEx.getWtick() == 1 || !zM113056c) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static int m112513b(Context context, CampaignEx campaignEx) {
        if (context == null || campaignEx == null) {
            return 2;
        }
        boolean zM113056c = C16494ak.m113056c(context, campaignEx.getPackageName());
        boolean zM113057c = C16494ak.m113057c(campaignEx);
        if (campaignEx.getWtick() == 1 || ((zM113057c && zM113056c) || !(zM113057c || zM113056c))) {
            return 3;
        }
        return campaignEx.getFilterCallBackState();
    }
}
