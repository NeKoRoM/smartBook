package com.mbridge.msdk.video.dynview.p328i;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16485ab;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.i.a */
/* JADX INFO: loaded from: classes.dex */
public final class C17269a {
    /* JADX INFO: renamed from: a */
    public static int m115217a(CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getRewardTemplateMode() != null) {
            int iM112256f = campaignEx.getRewardTemplateMode().m112256f();
            if (iM112256f == 302 || iM112256f == 802 || iM112256f == 902) {
                return -3;
            }
            if (iM112256f == 904) {
                return !m115220a(campaignEx.getRewardTemplateMode().m112255e()) ? -1 : -3;
            }
        }
        return 100;
    }

    /* JADX INFO: renamed from: a */
    public static String m115218a(Context context, int i3) {
        String str = i3 == 1 ? "_por" : "_land";
        String strM112929t = C16485ab.m112929t(context);
        if (strM112929t.startsWith("zh")) {
            return (strM112929t.contains("TW") || strM112929t.contains("HK")) ? "mbridge_reward_two_title_zh_trad" : "mbridge_reward_two_title_zh";
        }
        if (strM112929t.startsWith("ja")) {
            return "mbridge_reward_two_title_japan" + str;
        }
        if (strM112929t.startsWith(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR)) {
            return "mbridge_reward_two_title_germany" + str;
        }
        if (strM112929t.startsWith("ko")) {
            return "mbridge_reward_two_title_korea" + str;
        }
        if (strM112929t.startsWith("fr")) {
            return "mbridge_reward_two_title_france" + str;
        }
        if (strM112929t.startsWith("ar")) {
            return "mbridge_reward_two_title_arabia" + str;
        }
        if (strM112929t.startsWith("ru")) {
            return "mbridge_reward_two_title_russian" + str;
        }
        return "mbridge_reward_two_title_en" + str;
    }

    /* JADX INFO: renamed from: a */
    public static String m115219a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter(str2);
                if (!TextUtils.isEmpty(queryParameter)) {
                    return queryParameter;
                }
            }
            return "";
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m115220a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return false;
            }
            String queryParameter = uri.getQueryParameter("alecfc");
            return !TextUtils.isEmpty(queryParameter) && queryParameter.equals("1");
        } catch (Throwable unused) {
            return false;
        }
    }
}
